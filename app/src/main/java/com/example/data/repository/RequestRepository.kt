package com.example.data.repository

import com.example.data.local.RequestDao
import com.example.data.model.ClientRequest
import com.example.data.notification.NotificationResult
import com.example.data.notification.NotificationService
import kotlinx.coroutines.flow.Flow
import java.util.Random

class RequestRepository(
    private val requestDao: RequestDao,
    private val notificationService: NotificationService
) {
    val allRequests: Flow<List<ClientRequest>> = requestDao.getAllRequests()

    fun searchRequests(query: String): Flow<List<ClientRequest>> {
        return if (query.isBlank()) {
            requestDao.getAllRequests()
        } else {
            requestDao.searchRequests(query.trim())
        }
    }

    suspend fun getRequestByRequestId(requestId: String): ClientRequest? {
        return requestDao.getRequestByRequestId(requestId.trim().uppercase())
    }

    suspend fun createClientRequest(
        fullName: String,
        mobileNumber: String,
        whatsappNumber: String,
        email: String,
        service: String,
        description: String,
        deliveryDate: String,
        budget: String,
        additionalInformation: String,
        uploadedFiles: String
    ): Pair<ClientRequest, NotificationResult> {
        val uniqueRequestId = generateUniqueRequestId()

        val initialRequest = ClientRequest(
            requestId = uniqueRequestId,
            fullName = fullName.trim(),
            mobileNumber = mobileNumber.trim(),
            whatsappNumber = whatsappNumber.ifBlank { mobileNumber }.trim(),
            email = email.trim(),
            service = service.trim(),
            description = description.trim(),
            deliveryDate = deliveryDate.trim(),
            budget = budget.trim(),
            additionalInformation = additionalInformation.trim(),
            uploadedFiles = uploadedFiles.trim(),
            status = ClientRequest.STATUS_PENDING,
            notificationSent = false,
            notificationStatusMessage = "Pending Notification Dispatch"
        )

        // Save first to Room
        val insertedId = requestDao.insertRequest(initialRequest)

        // Trigger Admin Notification
        val notificationResult = notificationService.notifyAdmin(initialRequest)

        // Update request with notification outcome
        val updatedRequest = initialRequest.copy(
            id = insertedId,
            notificationSent = notificationResult.success,
            notificationStatusMessage = notificationResult.message,
            updatedAt = System.currentTimeMillis()
        )

        requestDao.updateRequest(updatedRequest)

        return Pair(updatedRequest, notificationResult)
    }

    suspend fun updateRequestStatus(id: Long, newStatus: String) {
        requestDao.updateStatus(id, newStatus)
    }

    suspend fun deleteRequest(id: Long) {
        requestDao.deleteRequestById(id)
    }

    private fun generateUniqueRequestId(): String {
        val randomNum = 10000 + Random().nextInt(90000)
        return "GT-$randomNum"
    }
}
