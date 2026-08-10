package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.ui.MainViewModel
import com.example.ui.components.AboutSection
import com.example.ui.components.ContactSection
import com.example.ui.components.FooterSection
import com.example.ui.components.HeaderNavBar
import com.example.ui.components.HeroSection
import com.example.ui.components.NavTab
import com.example.ui.components.RequestFormSection
import com.example.ui.components.ServicesSection
import com.example.ui.components.SubmissionSuccessDialog
import com.example.ui.components.TrackRequestSection
import com.example.ui.components.WhyChooseSection
import com.example.ui.screens.AdminDashboardScreen
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.theme.TechDarkBackground

class MainActivity : ComponentActivity() {

    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            MyApplicationTheme {
                MainAppScreen(viewModel = viewModel)
            }
        }
    }
}

@Composable
fun MainAppScreen(viewModel: MainViewModel) {
    var selectedTab by remember { mutableStateOf(NavTab.HOME) }
    var preselectedService by remember { mutableStateOf("") }

    val isAdminAuthenticated by viewModel.isAdminAuthenticated.collectAsStateWithLifecycle()
    val adminPinError by viewModel.adminPinError.collectAsStateWithLifecycle()
    val isSubmitting by viewModel.isSubmitting.collectAsStateWithLifecycle()
    val lastSubmittedRequest by viewModel.lastSubmittedRequest.collectAsStateWithLifecycle()
    val lastNotificationResult by viewModel.lastNotificationResult.collectAsStateWithLifecycle()
    val submissionErrorMessage by viewModel.submissionErrorMessage.collectAsStateWithLifecycle()

    val trackedRequest by viewModel.trackedRequest.collectAsStateWithLifecycle()
    val trackErrorMessage by viewModel.trackErrorMessage.collectAsStateWithLifecycle()

    val allRequests by viewModel.allRequestsRaw.collectAsStateWithLifecycle()
    val filteredRequests by viewModel.filteredRequests.collectAsStateWithLifecycle()
    val searchQuery by viewModel.searchQuery.collectAsStateWithLifecycle()
    val statusFilter by viewModel.selectedStatusFilter.collectAsStateWithLifecycle()
    val serviceFilter by viewModel.selectedServiceFilter.collectAsStateWithLifecycle()

    val mainScrollState = rememberScrollState()

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = TechDarkBackground,
        topBar = {
            HeaderNavBar(
                selectedTab = selectedTab,
                onTabSelected = { tab -> selectedTab = tab },
                isAdminLoggedIn = isAdminAuthenticated
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(TechDarkBackground)
        ) {
            when (selectedTab) {
                NavTab.HOME -> {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(mainScrollState)
                    ) {
                        HeroSection(
                            onGetStartedClick = {
                                preselectedService = ""
                                selectedTab = NavTab.REQUEST
                            },
                            onOurServicesClick = {
                                selectedTab = NavTab.SERVICES
                            }
                        )

                        ServicesSection(
                            onRequestServiceClick = { serviceName ->
                                preselectedService = serviceName
                                selectedTab = NavTab.REQUEST
                            }
                        )

                        WhyChooseSection()

                        AboutSection()

                        ContactSection(
                            onSendRequestClick = {
                                preselectedService = ""
                                selectedTab = NavTab.REQUEST
                            }
                        )

                        FooterSection()
                    }
                }

                NavTab.SERVICES -> {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(mainScrollState)
                    ) {
                        ServicesSection(
                            onRequestServiceClick = { serviceName ->
                                preselectedService = serviceName
                                selectedTab = NavTab.REQUEST
                            }
                        )

                        ContactSection(
                            onSendRequestClick = {
                                selectedTab = NavTab.REQUEST
                            }
                        )

                        FooterSection()
                    }
                }

                NavTab.REQUEST -> {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(mainScrollState)
                    ) {
                        RequestFormSection(
                            preselectedService = preselectedService,
                            isSubmitting = isSubmitting,
                            errorMessage = submissionErrorMessage,
                            onSubmitRequest = { fullName, mobile, whatsapp, email, service, desc, date, budget, info, files ->
                                viewModel.submitClientRequest(
                                    fullName = fullName,
                                    mobileNumber = mobile,
                                    whatsappNumber = whatsapp,
                                    email = email,
                                    service = service,
                                    description = desc,
                                    deliveryDate = date,
                                    budget = budget,
                                    additionalInformation = info,
                                    uploadedFiles = files,
                                    onSuccess = { req ->
                                        // Request successfully created
                                    }
                                )
                            }
                        )

                        ContactSection(
                            onSendRequestClick = {
                                // Already on request tab
                            }
                        )

                        FooterSection()
                    }
                }

                NavTab.TRACK -> {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(mainScrollState)
                    ) {
                        TrackRequestSection(
                            trackedRequest = trackedRequest,
                            errorMessage = trackErrorMessage,
                            onSearchClick = { reqId ->
                                viewModel.trackRequestByRequestId(reqId)
                            },
                            onDirectWhatsAppAdmin = { req ->
                                viewModel.openAdminWhatsAppDirect(req)
                            }
                        )

                        ContactSection(
                            onSendRequestClick = {
                                preselectedService = ""
                                selectedTab = NavTab.REQUEST
                            }
                        )

                        FooterSection()
                    }
                }

                NavTab.ADMIN -> {
                    AdminDashboardScreen(
                        isAuthenticated = isAdminAuthenticated,
                        pinError = adminPinError,
                        onAuthenticatePin = { pin -> viewModel.authenticateAdmin(pin) },
                        onLogout = { viewModel.logoutAdmin() },
                        allRequests = allRequests,
                        filteredRequests = filteredRequests,
                        searchQuery = searchQuery,
                        onSearchQueryChange = { q -> viewModel.setSearchQuery(q) },
                        statusFilter = statusFilter,
                        onStatusFilterChange = { sf -> viewModel.setStatusFilter(sf) },
                        serviceFilter = serviceFilter,
                        onServiceFilterChange = { srv -> viewModel.setServiceFilter(srv) },
                        onUpdateStatus = { id, status -> viewModel.updateStatus(id, status) },
                        onDeleteRequest = { id -> viewModel.deleteRequest(id) },
                        onDirectWhatsAppAdmin = { req -> viewModel.openAdminWhatsAppDirect(req) }
                    )
                }
            }

            // Submission Success Modal Dialog Overlay
            lastSubmittedRequest?.let { req ->
                SubmissionSuccessDialog(
                    request = req,
                    notificationResult = lastNotificationResult,
                    onDismiss = {
                        viewModel.clearSubmittedState()
                    },
                    onTrackRequest = { reqId ->
                        viewModel.trackRequestByRequestId(reqId)
                        selectedTab = NavTab.TRACK
                    },
                    onDirectWhatsAppAdmin = {
                        viewModel.openAdminWhatsAppDirect(req)
                    }
                )
            }
        }
    }
}
