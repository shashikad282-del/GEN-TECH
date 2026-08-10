package com.example.ui.components

import android.app.DatePickerDialog
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AttachFile
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.CloudUpload
import androidx.compose.material.icons.filled.CurrencyExchange
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.Work
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.TechCyanPrimary
import com.example.ui.theme.TechDarkBackground
import com.example.ui.theme.TechSurface
import com.example.ui.theme.TechSurfaceVariant
import com.example.ui.theme.TechTextPrimary
import com.example.ui.theme.TechTextSecondary
import java.util.Calendar

val SERVICE_OPTIONS = listOf(
    "Social Media Post Design",
    "Page Cover Design",
    "Hand Bill Design",
    "Poster Design",
    "Logo Design",
    "Video Editing",
    "Graphic Design",
    "Custom Design"
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RequestFormSection(
    preselectedService: String = "",
    isSubmitting: Boolean,
    errorMessage: String? = null,
    onSubmitRequest: (
        fullName: String,
        mobileNumber: String,
        whatsappNumber: String,
        email: String,
        service: String,
        description: String,
        deliveryDate: String,
        budget: String,
        additionalInfo: String,
        uploadedFiles: String
    ) -> Unit
) {
    val context = LocalContext.current

    var fullName by remember { mutableStateOf("") }
    var mobileNumber by remember { mutableStateOf("") }
    var whatsappNumber by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var selectedService by remember { mutableStateOf(preselectedService) }
    var description by remember { mutableStateOf("") }
    var deliveryDate by remember { mutableStateOf("") }
    var budget by remember { mutableStateOf("") }
    var additionalInfo by remember { mutableStateOf("") }
    var uploadedFiles by remember { mutableStateOf("") }

    // Validation state errors
    var fullNameError by remember { mutableStateOf<String?>(null) }
    var mobileNumberError by remember { mutableStateOf<String?>(null) }
    var emailError by remember { mutableStateOf<String?>(null) }
    var serviceError by remember { mutableStateOf<String?>(null) }
    var descriptionError by remember { mutableStateOf<String?>(null) }
    var deliveryDateError by remember { mutableStateOf<String?>(null) }

    var serviceDropdownExpanded by remember { mutableStateOf(false) }

    // Update preselected service if changed externally
    LaunchedEffect(preselectedService) {
        if (preselectedService.isNotBlank()) {
            selectedService = preselectedService
            serviceError = null
        }
    }

    // Sri Lankan phone validation helper
    fun isValidPhone(phone: String): Boolean {
        val clean = phone.trim().replace("[^0-9+]".toRegex(), "")
        return clean.matches("^(\\+94|94|0)?[7][0-9]{8}$".toRegex())
    }

    // Email validation helper
    fun isValidEmail(emailStr: String): Boolean {
        if (emailStr.isBlank()) return true
        return android.util.Patterns.EMAIL_ADDRESS.matcher(emailStr.trim()).matches()
    }

    // Date picker launcher
    val calendar = Calendar.getInstance()
    val datePickerDialog = DatePickerDialog(
        context,
        { _, year, month, dayOfMonth ->
            deliveryDate = String.format("%02d/%02d/%d", dayOfMonth, month + 1, year)
            deliveryDateError = null
        },
        calendar.get(Calendar.YEAR),
        calendar.get(Calendar.MONTH),
        calendar.get(Calendar.DAY_OF_MONTH)
    )

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp)
            .clip(RoundedCornerShape(24.dp))
            .background(TechSurface)
            .border(1.dp, TechCyanPrimary.copy(alpha = 0.5f), RoundedCornerShape(24.dp))
            .padding(20.dp)
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            // Header
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(bottom = 6.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .clip(CircleShape)
                        .background(TechCyanPrimary)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "CLIENT REQUEST FORM",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = TechCyanPrimary,
                    letterSpacing = 1.2.sp
                )
            }

            Text(
                text = "REQUEST A SERVICE",
                fontSize = 22.sp,
                fontWeight = FontWeight.Black,
                color = TechTextPrimary
            )

            Text(
                text = "Fill in the project details below. We will analyze your request and contact you promptly.",
                fontSize = 13.sp,
                color = TechTextSecondary,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            if (errorMessage != null) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 16.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(Color(0x33EF4444))
                        .border(1.dp, Color(0xFFEF4444), RoundedCornerShape(12.dp))
                        .padding(12.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.ErrorOutline,
                            contentDescription = null,
                            tint = Color(0xFFEF4444)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = errorMessage,
                            color = Color(0xFFEF4444),
                            fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }

            // 1. Full Name Field
            OutlinedTextField(
                value = fullName,
                onValueChange = {
                    fullName = it
                    if (it.isNotBlank()) fullNameError = null
                },
                label = { Text("Full Name *") },
                placeholder = { Text("e.g. Shashika Perera") },
                leadingIcon = { Icon(Icons.Default.Person, contentDescription = null, tint = TechCyanPrimary) },
                isError = fullNameError != null,
                supportingText = fullNameError?.let { { Text(it, color = Color(0xFFEF4444)) } },
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("full_name_input"),
                shape = RoundedCornerShape(12.dp),
                colors = customTextFieldColors(),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(10.dp))

            // 2. Mobile Number Field
            OutlinedTextField(
                value = mobileNumber,
                onValueChange = {
                    mobileNumber = it
                    if (isValidPhone(it)) mobileNumberError = null
                },
                label = { Text("Mobile Number *") },
                placeholder = { Text("e.g. 0774860240") },
                leadingIcon = { Icon(Icons.Default.Phone, contentDescription = null, tint = TechCyanPrimary) },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                isError = mobileNumberError != null,
                supportingText = mobileNumberError?.let { { Text(it, color = Color(0xFFEF4444)) } },
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("mobile_number_input"),
                shape = RoundedCornerShape(12.dp),
                colors = customTextFieldColors(),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(10.dp))

            // 3. WhatsApp Number Field
            OutlinedTextField(
                value = whatsappNumber,
                onValueChange = { whatsappNumber = it },
                label = { Text("WhatsApp Number (Optional)") },
                placeholder = { Text("Defaults to mobile number if empty") },
                leadingIcon = { Icon(Icons.Default.Phone, contentDescription = null, tint = TechCyanPrimary) },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("whatsapp_number_input"),
                shape = RoundedCornerShape(12.dp),
                colors = customTextFieldColors(),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(10.dp))

            // 4. Email Address Field
            OutlinedTextField(
                value = email,
                onValueChange = {
                    email = it
                    if (isValidEmail(it)) emailError = null
                },
                label = { Text("Email Address (Optional)") },
                placeholder = { Text("e.g. client@example.com") },
                leadingIcon = { Icon(Icons.Default.Email, contentDescription = null, tint = TechCyanPrimary) },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                isError = emailError != null,
                supportingText = emailError?.let { { Text(it, color = Color(0xFFEF4444)) } },
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("email_input"),
                shape = RoundedCornerShape(12.dp),
                colors = customTextFieldColors(),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(10.dp))

            // 5. Select Service Dropdown
            ExposedDropdownMenuBox(
                expanded = serviceDropdownExpanded,
                onExpandedChange = { serviceDropdownExpanded = !serviceDropdownExpanded }
            ) {
                OutlinedTextField(
                    value = selectedService,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Select Service *") },
                    placeholder = { Text("Choose a creative service") },
                    leadingIcon = { Icon(Icons.Default.Work, contentDescription = null, tint = TechCyanPrimary) },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = serviceDropdownExpanded) },
                    isError = serviceError != null,
                    supportingText = serviceError?.let { { Text(it, color = Color(0xFFEF4444)) } },
                    modifier = Modifier
                        .fillMaxWidth()
                        .menuAnchor()
                        .testTag("service_dropdown"),
                    shape = RoundedCornerShape(12.dp),
                    colors = customTextFieldColors()
                )

                ExposedDropdownMenu(
                    expanded = serviceDropdownExpanded,
                    onDismissRequest = { serviceDropdownExpanded = false },
                    modifier = Modifier.background(TechSurfaceVariant)
                ) {
                    SERVICE_OPTIONS.forEach { serviceName ->
                        DropdownMenuItem(
                            text = { Text(serviceName, color = TechTextPrimary) },
                            onClick = {
                                selectedService = serviceName
                                serviceError = null
                                serviceDropdownExpanded = false
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // 6. Project Description Field
            OutlinedTextField(
                value = description,
                onValueChange = {
                    description = it
                    if (it.isNotBlank()) descriptionError = null
                },
                label = { Text("Project Description *") },
                placeholder = { Text("Describe your design concept, text requirements, colors, style...") },
                isError = descriptionError != null,
                supportingText = descriptionError?.let { { Text(it, color = Color(0xFFEF4444)) } },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(110.dp)
                    .testTag("project_description_input"),
                shape = RoundedCornerShape(12.dp),
                colors = customTextFieldColors(),
                maxLines = 4
            )

            Spacer(modifier = Modifier.height(10.dp))

            // 7. Preferred Delivery Date Field
            OutlinedTextField(
                value = deliveryDate,
                onValueChange = {},
                readOnly = true,
                label = { Text("Preferred Delivery Date *") },
                placeholder = { Text("Select date") },
                leadingIcon = { Icon(Icons.Default.CalendarToday, contentDescription = null, tint = TechCyanPrimary) },
                trailingIcon = {
                    IconButton(onClick = { datePickerDialog.show() }) {
                        Icon(Icons.Default.CalendarToday, contentDescription = "Pick Date", tint = TechCyanPrimary)
                    }
                },
                isError = deliveryDateError != null,
                supportingText = deliveryDateError?.let { { Text(it, color = Color(0xFFEF4444)) } },
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { datePickerDialog.show() }
                    .testTag("delivery_date_input"),
                shape = RoundedCornerShape(12.dp),
                colors = customTextFieldColors()
            )

            Spacer(modifier = Modifier.height(10.dp))

            // 8. Budget Field
            OutlinedTextField(
                value = budget,
                onValueChange = { budget = it },
                label = { Text("Budget (e.g. Rs. 5,000 / Negotiable)") },
                placeholder = { Text("e.g. Rs. 3,500") },
                leadingIcon = { Icon(Icons.Default.CurrencyExchange, contentDescription = null, tint = TechCyanPrimary) },
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("budget_input"),
                shape = RoundedCornerShape(12.dp),
                colors = customTextFieldColors(),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(10.dp))

            // 9. Additional Information
            OutlinedTextField(
                value = additionalInfo,
                onValueChange = { additionalInfo = it },
                label = { Text("Additional Information (Optional)") },
                placeholder = { Text("Any specific guidelines or preferences...") },
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("additional_info_input"),
                shape = RoundedCornerShape(12.dp),
                colors = customTextFieldColors(),
                maxLines = 2
            )

            Spacer(modifier = Modifier.height(14.dp))

            // 10. Reference Image / File Attachment Simulator
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(TechDarkBackground)
                    .border(1.dp, TechSurfaceVariant, RoundedCornerShape(12.dp))
                    .clickable {
                        // File picker simulator
                        uploadedFiles = if (uploadedFiles.isBlank()) "sample_reference_design.jpg" else ""
                    }
                    .padding(14.dp)
                    .testTag("file_upload_button")
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = if (uploadedFiles.isNotBlank()) Icons.Default.CheckCircle else Icons.Default.CloudUpload,
                            contentDescription = null,
                            tint = if (uploadedFiles.isNotBlank()) TechCyanPrimary else TechTextSecondary,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text(
                                text = if (uploadedFiles.isNotBlank()) "Attached Reference: $uploadedFiles" else "Upload Reference Image / Files (Optional)",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = if (uploadedFiles.isNotBlank()) TechCyanPrimary else TechTextPrimary
                            )
                            Text(
                                text = if (uploadedFiles.isNotBlank()) "Tap to remove attachment" else "Tap to attach logo samples or reference photos",
                                fontSize = 11.sp,
                                color = TechTextSecondary
                            )
                        }
                    }
                    if (uploadedFiles.isNotBlank()) {
                        Icon(Icons.Default.Close, contentDescription = "Remove", tint = Color(0xFFEF4444), modifier = Modifier.size(18.dp))
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Submit Button
            Button(
                onClick = {
                    // Form Validations
                    var isValid = true

                    if (fullName.isBlank()) {
                        fullNameError = "Please enter your name."
                        isValid = false
                    } else fullNameError = null

                    if (mobileNumber.isBlank()) {
                        mobileNumberError = "Please enter your mobile number."
                        isValid = false
                    } else if (!isValidPhone(mobileNumber)) {
                        mobileNumberError = "Please enter a valid mobile number."
                        isValid = false
                    } else mobileNumberError = null

                    if (!isValidEmail(email)) {
                        emailError = "Please enter a valid email address."
                        isValid = false
                    } else emailError = null

                    if (selectedService.isBlank()) {
                        serviceError = "Please select a service."
                        isValid = false
                    } else serviceError = null

                    if (description.isBlank()) {
                        descriptionError = "Please enter project description."
                        isValid = false
                    } else descriptionError = null

                    if (deliveryDate.isBlank()) {
                        deliveryDateError = "Please select a preferred delivery date."
                        isValid = false
                    } else deliveryDateError = null

                    if (isValid) {
                        onSubmitRequest(
                            fullName.trim(),
                            mobileNumber.trim(),
                            whatsappNumber.ifBlank { mobileNumber }.trim(),
                            email.trim(),
                            selectedService.trim(),
                            description.trim(),
                            deliveryDate.trim(),
                            budget.ifBlank { "Negotiable" }.trim(),
                            additionalInfo.trim(),
                            uploadedFiles.trim()
                        )
                    }
                },
                enabled = !isSubmitting,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
                    .testTag("submit_request_button"),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = TechCyanPrimary,
                    contentColor = TechDarkBackground
                )
            ) {
                if (isSubmitting) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(22.dp),
                        color = TechDarkBackground,
                        strokeWidth = 2.dp
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Text("SUBMITTING REQUEST...", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                } else {
                    Icon(
                        imageVector = Icons.Default.Send,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "SUBMIT REQUEST",
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 15.sp,
                        letterSpacing = 0.5.sp
                    )
                }
            }
        }
    }
}

@Composable
private fun customTextFieldColors() = OutlinedTextFieldDefaults.colors(
    focusedBorderColor = TechCyanPrimary,
    unfocusedBorderColor = TechSurfaceVariant,
    focusedLabelColor = TechCyanPrimary,
    unfocusedLabelColor = TechTextSecondary,
    focusedTextColor = TechTextPrimary,
    unfocusedTextColor = TechTextPrimary,
    cursorColor = TechCyanPrimary,
    errorBorderColor = Color(0xFFEF4444)
)
