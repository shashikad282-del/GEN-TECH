package com.example.ui.screens

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AdminPanelSettings
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Logout
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Work
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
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
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.data.model.ClientRequest
import com.example.ui.components.SERVICE_OPTIONS
import com.example.ui.theme.StatusCancelled
import com.example.ui.theme.StatusCompleted
import com.example.ui.theme.StatusContacted
import com.example.ui.theme.StatusInProgress
import com.example.ui.theme.StatusPending
import com.example.ui.theme.TechCyanPrimary
import com.example.ui.theme.TechDarkBackground
import com.example.ui.theme.TechSurface
import com.example.ui.theme.TechSurfaceVariant
import com.example.ui.theme.TechTextPrimary
import com.example.ui.theme.TechTextSecondary
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminDashboardScreen(
    isAuthenticated: Boolean,
    pinError: String?,
    onAuthenticatePin: (String) -> Boolean,
    onLogout: () -> Unit,
    allRequests: List<ClientRequest>,
    filteredRequests: List<ClientRequest>,
    searchQuery: String,
    onSearchQueryChange: (String) -> Unit,
    statusFilter: String,
    onStatusFilterChange: (String) -> Unit,
    serviceFilter: String,
    onServiceFilterChange: (String) -> Unit,
    onUpdateStatus: (Long, String) -> Unit,
    onDeleteRequest: (Long) -> Unit,
    onDirectWhatsAppAdmin: (ClientRequest) -> Unit
) {
    var selectedDetailRequest by remember { mutableStateOf<ClientRequest?>(null) }
    var requestToDelete by remember { mutableStateOf<ClientRequest?>(null) }

    if (!isAuthenticated) {
        AdminPinLoginView(
            pinError = pinError,
            onAuthenticatePin = onAuthenticatePin
        )
    } else {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(TechDarkBackground)
                .padding(16.dp)
        ) {
            // Admin Dashboard Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(CircleShape)
                            .background(TechCyanPrimary.copy(alpha = 0.2f))
                            .border(1.dp, TechCyanPrimary, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Default.AdminPanelSettings, contentDescription = null, tint = TechCyanPrimary, modifier = Modifier.size(20.dp))
                    }
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Text("GEN TECH ADMIN", fontSize = 16.sp, fontWeight = FontWeight.Black, color = TechCyanPrimary)
                        Text("Client Requests & Management", fontSize = 11.sp, color = TechTextSecondary)
                    }
                }

                IconButton(
                    onClick = onLogout,
                    modifier = Modifier.testTag("admin_logout_button")
                ) {
                    Icon(Icons.Default.Logout, contentDescription = "Logout", tint = Color(0xFFEF4444))
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Dashboard Stats Overview Row
            StatsOverviewCards(allRequests = allRequests)

            Spacer(modifier = Modifier.height(16.dp))

            // Search Bar & Filter Controls
            OutlinedTextField(
                value = searchQuery,
                onValueChange = onSearchQueryChange,
                placeholder = { Text("Search by ID, Name, Phone, Service...") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = TechCyanPrimary) },
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("admin_search_input"),
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = TechCyanPrimary,
                    unfocusedBorderColor = TechSurfaceVariant,
                    focusedTextColor = TechTextPrimary,
                    unfocusedTextColor = TechTextPrimary,
                    cursorColor = TechCyanPrimary
                ),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Status Filter Chips
            val statusOptions = listOf("All", "Pending", "Contacted", "In Progress", "Completed", "Cancelled")
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(statusOptions) { status ->
                    val isSelected = statusFilter.equals(status, ignoreCase = true)
                    FilterChip(
                        selected = isSelected,
                        onClick = { onStatusFilterChange(status) },
                        label = { Text(status, fontSize = 11.sp, fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = TechCyanPrimary,
                            selectedLabelColor = TechDarkBackground,
                            containerColor = TechSurface,
                            labelColor = TechTextSecondary
                        ),
                        modifier = Modifier.testTag("filter_chip_$status")
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Requests List Header Count
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "CLIENT REQUESTS (${filteredRequests.size})",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = TechCyanPrimary,
                    letterSpacing = 1.sp
                )
                Text(
                    text = "Tap request for details",
                    fontSize = 11.sp,
                    color = TechTextSecondary
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Requests List
            if (filteredRequests.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(TechSurface)
                        .padding(20.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(Icons.Default.Info, contentDescription = null, tint = TechTextSecondary, modifier = Modifier.size(36.dp))
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("No client requests match your search or filter.", fontSize = 13.sp, color = TechTextSecondary)
                    }
                }
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    items(filteredRequests) { request ->
                        AdminRequestCard(
                            request = request,
                            onCardClick = { selectedDetailRequest = request },
                            onStatusChange = { newStatus -> onUpdateStatus(request.id, newStatus) },
                            onDeleteClick = { requestToDelete = request }
                        )
                    }
                }
            }
        }

        // Detailed View Dialog Modal
        selectedDetailRequest?.let { req ->
            ClientRequestDetailsDialog(
                request = req,
                onDismiss = { selectedDetailRequest = null },
                onUpdateStatus = { newStatus ->
                    onUpdateStatus(req.id, newStatus)
                    selectedDetailRequest = req.copy(status = newStatus)
                },
                onDeleteRequest = {
                    onDeleteRequest(req.id)
                    selectedDetailRequest = null
                },
                onDirectWhatsAppAdmin = { onDirectWhatsAppAdmin(req) }
            )
        }

        // Delete Confirmation Dialog
        requestToDelete?.let { req ->
            AlertDialog(
                onDismissRequest = { requestToDelete = null },
                title = { Text("Delete Request", color = TechTextPrimary, fontWeight = FontWeight.Bold) },
                text = { Text("Are you sure you want to delete client request ${req.requestId} (${req.fullName})?", color = TechTextSecondary) },
                confirmButton = {
                    Button(
                        onClick = {
                            onDeleteRequest(req.id)
                            requestToDelete = null
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFEF4444))
                    ) {
                        Text("Delete", fontWeight = FontWeight.Bold)
                    }
                },
                dismissButton = {
                    TextButton(onClick = { requestToDelete = null }) {
                        Text("Cancel", color = TechTextSecondary)
                    }
                },
                containerColor = TechSurface
            )
        }
    }
}

@Composable
fun AdminPinLoginView(
    pinError: String?,
    onAuthenticatePin: (String) -> Boolean
) {
    var pin by remember { mutableStateOf("") }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(TechDarkBackground)
            .padding(20.dp),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(24.dp))
                .background(TechSurface)
                .border(1.dp, TechCyanPrimary.copy(alpha = 0.5f), RoundedCornerShape(24.dp))
                .padding(24.dp)
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.fillMaxWidth()
            ) {
                Box(
                    modifier = Modifier
                        .size(56.dp)
                        .clip(CircleShape)
                        .background(TechCyanPrimary.copy(alpha = 0.15f))
                        .border(1.dp, TechCyanPrimary, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.Lock, contentDescription = "Admin Security", tint = TechCyanPrimary, modifier = Modifier.size(28.dp))
                }

                Spacer(modifier = Modifier.height(14.dp))

                Text("ADMIN AUTHENTICATION", fontSize = 18.sp, fontWeight = FontWeight.Black, color = TechCyanPrimary, letterSpacing = 1.sp)
                Text("Enter security PIN to access client requests dashboard.", fontSize = 12.sp, color = TechTextSecondary)

                Spacer(modifier = Modifier.height(18.dp))

                OutlinedTextField(
                    value = pin,
                    onValueChange = { pin = it },
                    label = { Text("Admin PIN (e.g. 7748)") },
                    placeholder = { Text("7748") },
                    visualTransformation = PasswordVisualTransformation(),
                    isError = pinError != null,
                    supportingText = pinError?.let { { Text(it, color = Color(0xFFEF4444)) } },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("admin_pin_input"),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = TechCyanPrimary,
                        unfocusedBorderColor = TechSurfaceVariant,
                        focusedTextColor = TechTextPrimary,
                        unfocusedTextColor = TechTextPrimary,
                        cursorColor = TechCyanPrimary
                    ),
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(18.dp))

                Button(
                    onClick = { onAuthenticatePin(pin) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("admin_unlock_button"),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = TechCyanPrimary,
                        contentColor = TechDarkBackground
                    )
                ) {
                    Text("UNLOCK DASHBOARD", fontWeight = FontWeight.ExtraBold, fontSize = 14.sp)
                }
            }
        }
    }
}

@Composable
fun StatsOverviewCards(allRequests: List<ClientRequest>) {
    val total = allRequests.size
    val pending = allRequests.count { it.status.equals(ClientRequest.STATUS_PENDING, ignoreCase = true) }
    val inProgress = allRequests.count {
        it.status.equals(ClientRequest.STATUS_IN_PROGRESS, ignoreCase = true) || it.status.equals(ClientRequest.STATUS_CONTACTED, ignoreCase = true)
    }
    val completed = allRequests.count { it.status.equals(ClientRequest.STATUS_COMPLETED, ignoreCase = true) }
    val cancelled = allRequests.count { it.status.equals(ClientRequest.STATUS_CANCELLED, ignoreCase = true) }

    LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        item { StatCard("Total", total.toString(), TechCyanPrimary) }
        item { StatCard("Pending", pending.toString(), StatusPending) }
        item { StatCard("In Progress", inProgress.toString(), StatusInProgress) }
        item { StatCard("Completed", completed.toString(), StatusCompleted) }
        item { StatCard("Cancelled", cancelled.toString(), StatusCancelled) }
    }
}

@Composable
fun StatCard(label: String, count: String, accentColor: Color) {
    Box(
        modifier = Modifier
            .width(100.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(TechSurface)
            .border(1.dp, accentColor.copy(alpha = 0.5f), RoundedCornerShape(14.dp))
            .padding(12.dp)
    ) {
        Column {
            Text(label, fontSize = 11.sp, color = TechTextSecondary)
            Text(count, fontSize = 20.sp, fontWeight = FontWeight.Black, color = accentColor)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminRequestCard(
    request: ClientRequest,
    onCardClick: () -> Unit,
    onStatusChange: (String) -> Unit,
    onDeleteClick: () -> Unit
) {
    val statusColor = when (request.status) {
        ClientRequest.STATUS_PENDING -> StatusPending
        ClientRequest.STATUS_CONTACTED -> StatusContacted
        ClientRequest.STATUS_IN_PROGRESS -> StatusInProgress
        ClientRequest.STATUS_COMPLETED -> StatusCompleted
        ClientRequest.STATUS_CANCELLED -> StatusCancelled
        else -> StatusPending
    }

    val formattedDate = SimpleDateFormat("dd/MM/yyyy hh:mm a", Locale.getDefault()).format(Date(request.createdAt))

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(TechSurface)
            .border(1.dp, TechSurfaceVariant, RoundedCornerShape(16.dp))
            .clickable { onCardClick() }
            .padding(14.dp)
            .testTag("admin_request_card_${request.requestId}")
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(request.requestId, fontSize = 15.sp, fontWeight = FontWeight.Black, color = TechCyanPrimary)
                    Spacer(modifier = Modifier.width(8.dp))
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(6.dp))
                            .background(statusColor.copy(alpha = 0.2f))
                            .border(1.dp, statusColor, RoundedCornerShape(6.dp))
                            .padding(horizontal = 6.dp, vertical = 2.dp)
                    ) {
                        Text(request.status, fontSize = 10.sp, fontWeight = FontWeight.Bold, color = statusColor)
                    }
                }

                IconButton(onClick = onDeleteClick, modifier = Modifier.size(24.dp)) {
                    Icon(Icons.Default.Delete, contentDescription = "Delete", tint = Color(0xFFEF4444), modifier = Modifier.size(18.dp))
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            Text(request.fullName, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = TechTextPrimary)
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Phone, contentDescription = null, tint = TechTextSecondary, modifier = Modifier.size(12.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text(request.mobileNumber, fontSize = 12.sp, color = TechTextSecondary)
                Spacer(modifier = Modifier.width(10.dp))
                Icon(Icons.Default.Work, contentDescription = null, tint = TechCyanPrimary, modifier = Modifier.size(12.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text(request.service, fontSize = 12.sp, color = TechCyanPrimary, fontWeight = FontWeight.SemiBold)
            }

            Spacer(modifier = Modifier.height(6.dp))
            Text("Submitted: $formattedDate", fontSize = 10.sp, color = TechTextSecondary)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ClientRequestDetailsDialog(
    request: ClientRequest,
    onDismiss: () -> Unit,
    onUpdateStatus: (String) -> Unit,
    onDeleteRequest: () -> Unit,
    onDirectWhatsAppAdmin: () -> Unit
) {
    val context = LocalContext.current
    var statusDropdownExpanded by remember { mutableStateOf(false) }
    val formattedDate = SimpleDateFormat("dd/MM/yyyy hh:mm a", Locale.getDefault()).format(Date(request.createdAt))

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
                .border(1.dp, TechCyanPrimary, RoundedCornerShape(20.dp)),
            color = TechDarkBackground
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp)
            ) {
                item {
                    // Title Header
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text("CLIENT REQUEST DETAILS", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = TechCyanPrimary, letterSpacing = 1.sp)
                            Text(request.requestId, fontSize = 20.sp, fontWeight = FontWeight.Black, color = TechTextPrimary)
                        }
                        IconButton(onClick = onDismiss) {
                            Text("✕", fontSize = 18.sp, color = TechTextSecondary, fontWeight = FontWeight.Bold)
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    // Client Information Block
                    DetailBlockHeader("CLIENT INFORMATION")
                    DetailRow("Name", request.fullName)
                    DetailRow("Mobile", request.mobileNumber)
                    DetailRow("WhatsApp", request.whatsappNumber)
                    DetailRow("Email", request.email.ifEmpty { "N/A" })

                    Spacer(modifier = Modifier.height(14.dp))

                    // Project Information Block
                    DetailBlockHeader("PROJECT INFORMATION")
                    DetailRow("Service", request.service)
                    DetailRow("Description", request.description)
                    DetailRow("Delivery Date", request.deliveryDate)
                    DetailRow("Budget", request.budget)
                    DetailRow("Additional Info", request.additionalInformation.ifEmpty { "None" })
                    DetailRow("Attached Files", request.uploadedFiles.ifEmpty { "No files attached" })

                    Spacer(modifier = Modifier.height(14.dp))

                    // Request Info Block
                    DetailBlockHeader("REQUEST METADATA")
                    DetailRow("Submitted At", formattedDate)
                    DetailRow("Current Status", request.status)
                    DetailRow("Notification Log", request.notificationStatusMessage)

                    Spacer(modifier = Modifier.height(18.dp))

                    // Update Status Selector
                    Text("UPDATE STATUS", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = TechCyanPrimary)
                    Spacer(modifier = Modifier.height(6.dp))

                    val statusOptions = listOf("Pending", "Contacted", "In Progress", "Completed", "Cancelled")
                    ExposedDropdownMenuBox(
                        expanded = statusDropdownExpanded,
                        onExpandedChange = { statusDropdownExpanded = !statusDropdownExpanded }
                    ) {
                        OutlinedTextField(
                            value = request.status,
                            onValueChange = {},
                            readOnly = true,
                            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = statusDropdownExpanded) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .menuAnchor(),
                            shape = RoundedCornerShape(10.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = TechCyanPrimary,
                                unfocusedBorderColor = TechSurfaceVariant,
                                focusedTextColor = TechTextPrimary,
                                unfocusedTextColor = TechTextPrimary
                            )
                        )

                        ExposedDropdownMenu(
                            expanded = statusDropdownExpanded,
                            onDismissRequest = { statusDropdownExpanded = false },
                            modifier = Modifier.background(TechSurfaceVariant)
                        ) {
                            statusOptions.forEach { statusOption ->
                                DropdownMenuItem(
                                    text = { Text(statusOption, color = TechTextPrimary) },
                                    onClick = {
                                        onUpdateStatus(statusOption)
                                        statusDropdownExpanded = false
                                    }
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(18.dp))

                    // Quick Action Buttons
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Button(
                            onClick = { openClientWhatsApp(context, request.whatsappNumber, request) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(44.dp)
                                .testTag("contact_client_whatsapp_button"),
                            shape = RoundedCornerShape(10.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF25D366))
                        ) {
                            Icon(Icons.Default.Chat, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Contact Client via WhatsApp", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                        }

                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            OutlinedButton(
                                onClick = { openClientDialer(context, request.mobileNumber) },
                                modifier = Modifier
                                    .weight(1f)
                                    .height(44.dp),
                                shape = RoundedCornerShape(10.dp),
                                border = androidx.compose.foundation.BorderStroke(1.dp, TechCyanPrimary)
                            ) {
                                Icon(Icons.Default.Call, contentDescription = null, tint = TechCyanPrimary, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Call Client", color = TechCyanPrimary, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                            }

                            Button(
                                onClick = onDeleteRequest,
                                modifier = Modifier
                                    .weight(1f)
                                    .height(44.dp),
                                shape = RoundedCornerShape(10.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFEF4444))
                            ) {
                                Icon(Icons.Default.Delete, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Delete", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun DetailBlockHeader(title: String) {
    Text(title, fontSize = 11.sp, fontWeight = FontWeight.Bold, color = TechCyanPrimary, letterSpacing = 1.sp)
    Spacer(modifier = Modifier.height(4.dp))
}

@Composable
private fun DetailRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 3.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, fontSize = 12.sp, color = TechTextSecondary)
        Text(value, fontSize = 12.sp, fontWeight = FontWeight.Bold, color = TechTextPrimary)
    }
}

private fun openClientWhatsApp(context: Context, phone: String, request: ClientRequest) {
    val clean = phone.replace("[^0-9]".toRegex(), "")
    val formatted = if (clean.startsWith("0")) "94${clean.substring(1)}" else clean
    val message = "Hello ${request.fullName}, this is GEN TECH regarding your request ${request.requestId} for ${request.service}."
    val uri = Uri.parse("https://api.whatsapp.com/send?phone=$formatted&text=${Uri.encode(message)}")
    val intent = Intent(Intent.ACTION_VIEW, uri)
    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    try { context.startActivity(intent) } catch (e: Exception) {}
}

private fun openClientDialer(context: Context, phone: String) {
    val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$phone"))
    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    try { context.startActivity(intent) } catch (e: Exception) {}
}
