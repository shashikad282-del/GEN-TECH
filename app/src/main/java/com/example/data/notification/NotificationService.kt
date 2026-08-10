package com.example.data.notification

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.util.Log
import com.example.BuildConfig
import com.example.data.model.ClientRequest
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.concurrent.TimeUnit

data class NotificationResult(
    val success: Boolean,
    val provider: String,
    val message: String,
    val formattedMessageText: String
)

class NotificationService(private val context: Context) {

    private val httpClient = OkHttpClient.Builder()
        .connectTimeout(10, TimeUnit.SECONDS)
        .readTimeout(10, TimeUnit.SECONDS)
        .build()

    suspend fun notifyAdmin(request: ClientRequest): NotificationResult = withContext(Dispatchers.IO) {
        val adminPhone = getAdminPhoneNumber()
        val formattedTime = SimpleDateFormat("dd/MM/yyyy hh:mm a", Locale.getDefault()).format(Date(request.createdAt))

        val notificationText = """
            NEW GEN TECH CLIENT REQUEST
            
            Client Name: ${request.fullName}
            Mobile: ${request.mobileNumber}
            WhatsApp: ${request.whatsappNumber.ifEmpty { request.mobileNumber }}
            Email: ${request.email.ifEmpty { "N/A" }}
            Service: ${request.service}
            Description: ${request.description}
            Delivery Date: ${request.deliveryDate}
            Budget: ${request.budget.ifEmpty { "Negotiable" }}
            Request ID: ${request.requestId}
            Submitted At: $formattedTime
        """.trimIndent()

        Log.d("GEN_TECH_NOTIFY", "Formatted Admin Notification:\n$notificationText")

        // Check if external SMS API is configured
        val smsApiUrl = getSmsApiUrl()
        val smsApiKey = getSmsApiKey()

        if (smsApiUrl.isNotBlank() && smsApiKey.isNotBlank()) {
            return@withContext sendViaSmsApi(smsApiUrl, smsApiKey, adminPhone, notificationText)
        }

        // Check if WhatsApp API is configured
        val waToken = getWhatsAppApiToken()
        val waPhoneId = getWhatsAppPhoneId()

        if (waToken.isNotBlank() && waPhoneId.isNotBlank()) {
            return@withContext sendViaWhatsAppApi(waToken, waPhoneId, adminPhone, notificationText)
        }

        // Default behavior when no external SMS/WhatsApp HTTP endpoint is configured
        val fallbackMsg = "Request recorded in Admin Dashboard. External SMS/WhatsApp API key not configured in .env (Target Admin: $adminPhone)."
        Log.i("GEN_TECH_NOTIFY", fallbackMsg)

        NotificationResult(
            success = true,
            provider = "Internal Admin Dashboard Dispatcher",
            message = fallbackMsg,
            formattedMessageText = notificationText
        )
    }

    private fun sendViaSmsApi(apiUrl: String, apiKey: String, phone: String, messageText: String): NotificationResult {
        return try {
            val jsonBody = """
                {
                    "api_key": "$apiKey",
                    "to": "$phone",
                    "message": "${messageText.replace("\n", "\\n").replace("\"", "\\\"")}"
                }
            """.trimIndent()

            val request = Request.Builder()
                .url(apiUrl)
                .post(jsonBody.toRequestBody("application/json".toMediaTypeOrNull()))
                .build()

            val response = httpClient.newCall(request).execute()
            if (response.isSuccessful) {
                NotificationResult(true, "SMS API Gateway", "SMS successfully dispatched to $phone", messageText)
            } else {
                NotificationResult(false, "SMS API Gateway", "SMS provider returned status ${response.code}", messageText)
            }
        } catch (e: Exception) {
            Log.e("GEN_TECH_NOTIFY", "Error sending SMS via API", e)
            NotificationResult(false, "SMS API Gateway", "Failed to connect to SMS API: ${e.localizedMessage}", messageText)
        }
    }

    private fun sendViaWhatsAppApi(token: String, phoneId: String, phone: String, messageText: String): NotificationResult {
        return try {
            val url = "https://graph.facebook.com/v18.0/$phoneId/messages"
            val jsonBody = """
                {
                    "messaging_product": "whatsapp",
                    "to": "$phone",
                    "type": "text",
                    "text": { "body": "${messageText.replace("\n", "\\n").replace("\"", "\\\"")}" }
                }
            """.trimIndent()

            val request = Request.Builder()
                .url(url)
                .addHeader("Authorization", "Bearer $token")
                .post(jsonBody.toRequestBody("application/json".toMediaTypeOrNull()))
                .build()

            val response = httpClient.newCall(request).execute()
            if (response.isSuccessful) {
                NotificationResult(true, "WhatsApp Business API", "WhatsApp notification dispatched to $phone", messageText)
            } else {
                NotificationResult(false, "WhatsApp Business API", "WhatsApp Cloud API returned status ${response.code}", messageText)
            }
        } catch (e: Exception) {
            Log.e("GEN_TECH_NOTIFY", "Error sending WhatsApp via API", e)
            NotificationResult(false, "WhatsApp Business API", "Failed to send WhatsApp message: ${e.localizedMessage}", messageText)
        }
    }

    fun openDirectWhatsAppAdmin(clientRequest: ClientRequest) {
        val phone = getAdminPhoneNumber()
        val text = "NEW GEN TECH CLIENT REQUEST\nClient Name: ${clientRequest.fullName}\nService: ${clientRequest.service}\nRequest ID: ${clientRequest.requestId}"
        val uri = Uri.parse("https://api.whatsapp.com/send?phone=$phone&text=${Uri.encode(text)}")
        val intent = Intent(Intent.ACTION_VIEW, uri)
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        try {
            context.startActivity(intent)
        } catch (e: Exception) {
            Log.e("GEN_TECH_NOTIFY", "Could not launch WhatsApp", e)
        }
    }

    private fun getAdminPhoneNumber(): String {
        return try {
            val field = BuildConfig::class.java.getField("ADMIN_PHONE_NUMBER")
            (field.get(null) as? String)?.takeIf { it.isNotBlank() } ?: "774860240"
        } catch (e: Exception) {
            "774860240"
        }
    }

    private fun getSmsApiUrl(): String {
        return try {
            val field = BuildConfig::class.java.getField("SMS_API_URL")
            (field.get(null) as? String) ?: ""
        } catch (e: Exception) { "" }
    }

    private fun getSmsApiKey(): String {
        return try {
            val field = BuildConfig::class.java.getField("SMS_API_KEY")
            (field.get(null) as? String) ?: ""
        } catch (e: Exception) { "" }
    }

    private fun getWhatsAppApiToken(): String {
        return try {
            val field = BuildConfig::class.java.getField("WHATSAPP_API_TOKEN")
            (field.get(null) as? String) ?: ""
        } catch (e: Exception) { "" }
    }

    private fun getWhatsAppPhoneId(): String {
        return try {
            val field = BuildConfig::class.java.getField("WHATSAPP_PHONE_NUMBER_ID")
            (field.get(null) as? String) ?: ""
        } catch (e: Exception) { "" }
    }
}
