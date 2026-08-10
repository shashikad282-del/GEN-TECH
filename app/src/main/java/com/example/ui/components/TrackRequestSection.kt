package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.CurrencyExchange
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.HourglassTop
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.TrackChanges
import androidx.compose.material.icons.filled.Work
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.ClientRequest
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

@Composable
fun TrackRequestSection(
    trackedRequest: ClientRequest?,
    errorMessage: String?,
    onSearchClick: (String) -> Unit,
    onDirectWhatsAppAdmin: (ClientRequest) -> Unit
) {
    var queryId by remember { mutableStateOf("") }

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
                    text = "LIVE STATUS LOOKUP",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = TechCyanPrimary,
                    letterSpacing = 1.2.sp
                )
            }

            Text(
                text = "TRACK YOUR REQUEST",
                fontSize = 22.sp,
                fontWeight = FontWeight.Black,
                color = TechTextPrimary
            )

            Text(
                text = "Enter your unique Request ID (e.g. GT-89421) to check real-time progress.",
                fontSize = 13.sp,
                color = TechTextSecondary,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = queryId,
                    onValueChange = { queryId = it },
                    placeholder = { Text("e.g. GT-89421") },
                    leadingIcon = { Icon(Icons.Default.TrackChanges, contentDescription = null, tint = TechCyanPrimary) },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("track_request_id_input"),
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

                Spacer(modifier = Modifier.width(8.dp))

                Button(
                    onClick = { onSearchClick(queryId) },
                    modifier = Modifier
                        .height(54.dp)
                        .testTag("track_search_button"),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = TechCyanPrimary,
                        contentColor = TechDarkBackground
                    )
                ) {
                    Icon(Icons.Default.Search, contentDescription = "Search", modifier = Modifier.size(20.dp))
                }
            }

            if (errorMessage != null) {
                Spacer(modifier = Modifier.height(14.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(Color(0x33EF4444))
                        .border(1.dp, Color(0xFFEF4444), RoundedCornerShape(12.dp))
                        .padding(12.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.ErrorOutline, contentDescription = null, tint = Color(0xFFEF4444))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(errorMessage, color = Color(0xFFEF4444), fontSize = 13.sp)
                    }
                }
            }

            if (trackedRequest != null) {
                Spacer(modifier = Modifier.height(18.dp))
                TrackedRequestDetailCard(
                    request = trackedRequest,
                    onDirectWhatsAppAdmin = { onDirectWhatsAppAdmin(trackedRequest) }
                )
            }
        }
    }
}

@Composable
fun TrackedRequestDetailCard(
    request: ClientRequest,
    onDirectWhatsAppAdmin: () -> Unit
) {
    val statusColor = when (request.status) {
        ClientRequest.STATUS_PENDING -> StatusPending
        ClientRequest.STATUS_CONTACTED -> StatusContacted
        ClientRequest.STATUS_IN_PROGRESS -> StatusInProgress
        ClientRequest.STATUS_COMPLETED -> StatusCompleted
        ClientRequest.STATUS_CANCELLED -> StatusCancelled
        else -> StatusPending
    }

    val formattedCreated = SimpleDateFormat("dd/MM/yyyy hh:mm a", Locale.getDefault()).format(Date(request.createdAt))

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .background(TechDarkBackground)
            .border(1.dp, statusColor, RoundedCornerShape(18.dp))
            .padding(16.dp)
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(text = "REQUEST ID", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = TechTextSecondary)
                    Text(text = request.requestId, fontSize = 18.sp, fontWeight = FontWeight.Black, color = TechCyanPrimary)
                }

                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(10.dp))
                        .background(statusColor.copy(alpha = 0.2f))
                        .border(1.dp, statusColor, RoundedCornerShape(10.dp))
                        .padding(horizontal = 10.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = request.status.uppercase(),
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = statusColor
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Progress Lifecycle Bar
            StatusProgressBar(currentStatus = request.status)

            Spacer(modifier = Modifier.height(14.dp))

            // Details Grid
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                DetailItem("Client Name", request.fullName)
                DetailItem("Service", request.service)
            }

            Spacer(modifier = Modifier.height(8.dp))

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                DetailItem("Delivery Date", request.deliveryDate)
                DetailItem("Budget", request.budget)
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(text = "Project Description", fontSize = 11.sp, color = TechTextSecondary, fontWeight = FontWeight.Bold)
            Text(text = request.description, fontSize = 13.sp, color = TechTextPrimary, modifier = Modifier.padding(top = 2.dp))

            Spacer(modifier = Modifier.height(8.dp))
            Text(text = "Submitted On: $formattedCreated", fontSize = 11.sp, color = TechTextSecondary)

            Spacer(modifier = Modifier.height(14.dp))

            Button(
                onClick = onDirectWhatsAppAdmin,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(42.dp)
                    .testTag("track_whatsapp_admin_button"),
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF25D366),
                    contentColor = Color.White
                )
            ) {
                Icon(Icons.Default.Chat, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text("Chat with GEN TECH Admin regarding this request", fontWeight = FontWeight.Bold, fontSize = 12.sp)
            }
        }
    }
}

@Composable
private fun DetailItem(label: String, value: String) {
    Column {
        Text(text = label, fontSize = 11.sp, color = TechTextSecondary)
        Text(text = value, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = TechTextPrimary)
    }
}

@Composable
fun StatusProgressBar(currentStatus: String) {
    val stages = listOf("Pending", "Contacted", "In Progress", "Completed")
    val currentIndex = when (currentStatus) {
        ClientRequest.STATUS_PENDING -> 0
        ClientRequest.STATUS_CONTACTED -> 1
        ClientRequest.STATUS_IN_PROGRESS -> 2
        ClientRequest.STATUS_COMPLETED -> 3
        else -> 0
    }

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        stages.forEachIndexed { index, stageName ->
            val isActive = index <= currentIndex
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.weight(1f)
            ) {
                Box(
                    modifier = Modifier
                        .size(20.dp)
                        .clip(CircleShape)
                        .background(if (isActive) TechCyanPrimary else TechSurfaceVariant)
                        .border(1.dp, if (isActive) TechCyanPrimary else TechTextSecondary, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    if (isActive) {
                        Icon(Icons.Default.CheckCircle, contentDescription = null, tint = TechDarkBackground, modifier = Modifier.size(14.dp))
                    }
                }
                Text(
                    text = stageName,
                    fontSize = 9.sp,
                    fontWeight = if (isActive) FontWeight.Bold else FontWeight.Normal,
                    color = if (isActive) TechCyanPrimary else TechTextSecondary,
                    modifier = Modifier.padding(top = 2.dp)
                )
            }
        }
    }
}
