package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "client_requests")
data class ClientRequest(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val requestId: String, // e.g. GT-89421
    val fullName: String,
    val mobileNumber: String,
    val whatsappNumber: String,
    val email: String,
    val service: String,
    val description: String,
    val deliveryDate: String,
    val budget: String,
    val additionalInformation: String,
    val uploadedFiles: String, // Comma-separated or description of attached reference files
    val status: String = STATUS_PENDING, // Pending, Contacted, In Progress, Completed, Cancelled
    val notificationSent: Boolean = false,
    val notificationStatusMessage: String = "",
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
) {
    companion object {
        const val STATUS_PENDING = "Pending"
        const val STATUS_CONTACTED = "Contacted"
        const val STATUS_IN_PROGRESS = "In Progress"
        const val STATUS_COMPLETED = "Completed"
        const val STATUS_CANCELLED = "Cancelled"
    }
}
