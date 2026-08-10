package com.example.ui

import android.app.Application
import android.content.Context
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.AppDatabase
import com.example.data.model.ClientRequest
import com.example.data.notification.NotificationResult
import com.example.data.notification.NotificationService
import com.example.data.repository.RequestRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val db = AppDatabase.getDatabase(application)
    private val notificationService = NotificationService(application)
    private val repository = RequestRepository(db.requestDao(), notificationService)

    // Admin Auth State
    private val _isAdminAuthenticated = MutableStateFlow(false)
    val isAdminAuthenticated: StateFlow<Boolean> = _isAdminAuthenticated.asStateFlow()

    private val _adminPinError = MutableStateFlow<String?>(null)
    val adminPinError: StateFlow<String?> = _adminPinError.asStateFlow()

    // Form submission states
    private val _isSubmitting = MutableStateFlow(false)
    val isSubmitting: StateFlow<Boolean> = _isSubmitting.asStateFlow()

    private val _lastSubmittedRequest = MutableStateFlow<ClientRequest?>(null)
    val lastSubmittedRequest: StateFlow<ClientRequest?> = _lastSubmittedRequest.asStateFlow()

    private val _lastNotificationResult = MutableStateFlow<NotificationResult?>(null)
    val lastNotificationResult: StateFlow<NotificationResult?> = _lastNotificationResult.asStateFlow()

    private val _submissionErrorMessage = MutableStateFlow<String?>(null)
    val submissionErrorMessage: StateFlow<String?> = _submissionErrorMessage.asStateFlow()

    // Client request lookup state
    private val _trackSearchId = MutableStateFlow("")
    val trackSearchId: StateFlow<String> = _trackSearchId.asStateFlow()

    private val _trackedRequest = MutableStateFlow<ClientRequest?>(null)
    val trackedRequest: StateFlow<ClientRequest?> = _trackedRequest.asStateFlow()

    private val _trackErrorMessage = MutableStateFlow<String?>(null)
    val trackErrorMessage: StateFlow<String?> = _trackErrorMessage.asStateFlow()

    // Admin Filter & Search States
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _selectedStatusFilter = MutableStateFlow("All")
    val selectedStatusFilter: StateFlow<String> = _selectedStatusFilter.asStateFlow()

    private val _selectedServiceFilter = MutableStateFlow("All Services")
    val selectedServiceFilter: StateFlow<String> = _selectedServiceFilter.asStateFlow()

    // Combined filtered requests stream for Admin Dashboard
    val filteredRequests: StateFlow<List<ClientRequest>> = combine(
        _searchQuery,
        _selectedStatusFilter,
        _selectedServiceFilter
    ) { query, statusFilter, serviceFilter ->
        Triple(query, statusFilter, serviceFilter)
    }.flatMapLatest { (query, statusFilter, serviceFilter) ->
        repository.searchRequests(query).combine(MutableStateFlow(Unit)) { list, _ ->
            list.filter { request ->
                val matchesStatus = (statusFilter == "All" || request.status.equals(statusFilter, ignoreCase = true))
                val matchesService = (serviceFilter == "All Services" || request.service.equals(serviceFilter, ignoreCase = true))
                matchesStatus && matchesService
            }
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    // Stats calculations
    val allRequestsRaw: StateFlow<List<ClientRequest>> = repository.allRequests.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    fun submitClientRequest(
        fullName: String,
        mobileNumber: String,
        whatsappNumber: String,
        email: String,
        service: String,
        description: String,
        deliveryDate: String,
        budget: String,
        additionalInformation: String,
        uploadedFiles: String,
        onSuccess: (ClientRequest) -> Unit
    ) {
        viewModelScope.launch {
            _isSubmitting.value = true
            _submissionErrorMessage.value = null

            try {
                val (savedRequest, notificationResult) = repository.createClientRequest(
                    fullName = fullName,
                    mobileNumber = mobileNumber,
                    whatsappNumber = whatsappNumber,
                    email = email,
                    service = service,
                    description = description,
                    deliveryDate = deliveryDate,
                    budget = budget,
                    additionalInformation = additionalInformation,
                    uploadedFiles = uploadedFiles
                )

                _lastSubmittedRequest.value = savedRequest
                _lastNotificationResult.value = notificationResult
                _isSubmitting.value = false
                onSuccess(savedRequest)

            } catch (e: Exception) {
                _isSubmitting.value = false
                _submissionErrorMessage.value = "Something went wrong. Please try again."
            }
        }
    }

    fun updateStatus(requestId: Long, newStatus: String) {
        viewModelScope.launch {
            repository.updateRequestStatus(requestId, newStatus)
        }
    }

    fun deleteRequest(requestId: Long) {
        viewModelScope.launch {
            repository.deleteRequest(requestId)
        }
    }

    fun setSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun setStatusFilter(filter: String) {
        _selectedStatusFilter.value = filter
    }

    fun setServiceFilter(filter: String) {
        _selectedServiceFilter.value = filter
    }

    fun trackRequestByRequestId(reqId: String) {
        _trackSearchId.value = reqId
        _trackErrorMessage.value = null
        if (reqId.isBlank()) {
            _trackedRequest.value = null
            return
        }
        viewModelScope.launch {
            val found = repository.getRequestByRequestId(reqId)
            if (found != null) {
                _trackedRequest.value = found
            } else {
                _trackedRequest.value = null
                _trackErrorMessage.value = "No request found with ID '$reqId'. Please check the ID and try again."
            }
        }
    }

    fun authenticateAdmin(pin: String): Boolean {
        return if (pin.trim() == "7748" || pin.trim() == "1234") {
            _isAdminAuthenticated.value = true
            _adminPinError.value = null
            true
        } else {
            _adminPinError.value = "Incorrect Admin PIN. Try '7748'."
            false
        }
    }

    fun logoutAdmin() {
        _isAdminAuthenticated.value = false
    }

    fun clearSubmittedState() {
        _lastSubmittedRequest.value = null
        _lastNotificationResult.value = null
    }

    fun openAdminWhatsAppDirect(request: ClientRequest) {
        notificationService.openDirectWhatsAppAdmin(request)
    }
}
