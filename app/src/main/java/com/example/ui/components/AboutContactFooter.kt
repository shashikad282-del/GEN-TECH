package com.example.ui.components

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.Image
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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.theme.TechCyanPrimary
import com.example.ui.theme.TechDarkBackground
import com.example.ui.theme.TechSurface
import com.example.ui.theme.TechSurfaceVariant
import com.example.ui.theme.TechTextPrimary
import com.example.ui.theme.TechTextSecondary

@Composable
fun AboutSection() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp)
            .clip(RoundedCornerShape(20.dp))
            .background(TechSurface)
            .border(1.dp, TechSurfaceVariant, RoundedCornerShape(20.dp))
            .padding(18.dp)
    ) {
        Column {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.Info,
                    contentDescription = "About GEN TECH",
                    tint = TechCyanPrimary,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "ABOUT GEN TECH",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = TechCyanPrimary,
                    letterSpacing = 1.sp
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "GEN TECH is a creative digital service studio focused on professional, modern and affordable digital designs. We help businesses, teachers, creators and individuals turn their ideas into attractive visual content.",
                fontSize = 13.sp,
                color = TechTextPrimary,
                lineHeight = 20.sp
            )
        }
    }
}

@Composable
fun ContactSection(
    onSendRequestClick: () -> Unit
) {
    val context = LocalContext.current
    val adminPhone = "0774860240"

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp)
            .clip(RoundedCornerShape(20.dp))
            .background(TechSurface)
            .border(1.dp, TechCyanPrimary.copy(alpha = 0.5f), RoundedCornerShape(20.dp))
            .padding(18.dp)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "GEN TECH",
                fontSize = 22.sp,
                fontWeight = FontWeight.Black,
                color = TechCyanPrimary,
                letterSpacing = 1.sp
            )

            Text(
                text = "Professional Creative Digital Services",
                fontSize = 13.sp,
                color = TechTextSecondary,
                fontWeight = FontWeight.Medium
            )

            Spacer(modifier = Modifier.height(14.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .clip(RoundedCornerShape(12.dp))
                    .background(TechDarkBackground)
                    .padding(horizontal = 16.dp, vertical = 8.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Phone,
                    contentDescription = "Phone Number",
                    tint = TechCyanPrimary,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Contact: $adminPhone",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = TechTextPrimary
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Contact Action Buttons: WhatsApp, Call, Send Request
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(
                    onClick = { openWhatsApp(context, adminPhone) },
                    modifier = Modifier
                        .weight(1f)
                        .height(42.dp)
                        .testTag("whatsapp_contact_button"),
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF25D366),
                        contentColor = Color.White
                    )
                ) {
                    Icon(
                        imageVector = Icons.Default.Chat,
                        contentDescription = "WhatsApp",
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(text = "WhatsApp", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                }

                Button(
                    onClick = { openPhoneDialer(context, adminPhone) },
                    modifier = Modifier
                        .weight(1f)
                        .height(42.dp)
                        .testTag("call_contact_button"),
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = TechSurfaceVariant,
                        contentColor = TechTextPrimary
                    )
                ) {
                    Icon(
                        imageVector = Icons.Default.Call,
                        contentDescription = "Call",
                        modifier = Modifier.size(14.dp),
                        tint = TechCyanPrimary
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(text = "Call", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                }

                Button(
                    onClick = onSendRequestClick,
                    modifier = Modifier
                        .weight(1f)
                        .height(42.dp)
                        .testTag("send_request_nav_button"),
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = TechCyanPrimary,
                        contentColor = TechDarkBackground
                    )
                ) {
                    Icon(
                        imageVector = Icons.Default.Send,
                        contentDescription = "Send Request",
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(text = "Request", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
fun FooterSection() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(TechDarkBackground)
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        HorizontalDivider(color = TechSurfaceVariant, thickness = 1.dp)

        Spacer(modifier = Modifier.height(20.dp))

        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = "GEN TECH",
                fontWeight = FontWeight.ExtraBold,
                fontSize = 18.sp,
                color = TechCyanPrimary
            )
        }

        Text(
            text = "Professional Creative Digital Services",
            fontSize = 12.sp,
            color = TechTextSecondary,
            modifier = Modifier.padding(top = 4.dp, bottom = 12.dp)
        )

        // Services List Footer
        Text(
            text = "Services",
            fontWeight = FontWeight.Bold,
            fontSize = 13.sp,
            color = TechTextPrimary
        )

        val serviceNames = listOf(
            "Post Design", "Cover Design", "Hand Bill Design",
            "Poster Design", "Logo Design", "Video Editing", "Graphic Design"
        )

        Text(
            text = serviceNames.joinToString(" • "),
            fontSize = 11.sp,
            color = TechTextSecondary,
            modifier = Modifier.padding(top = 4.dp, bottom = 12.dp),
            lineHeight = 16.sp
        )

        Text(
            text = "Contact: 0774860240",
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            color = TechCyanPrimary
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "© 2026 GEN TECH. All Rights Reserved.",
            fontSize = 11.sp,
            color = TechTextSecondary
        )
    }
}

private fun openWhatsApp(context: Context, phoneNumber: String) {
    val cleanPhone = phoneNumber.replace("[^0-9]".toRegex(), "")
    val formatted = if (cleanPhone.startsWith("0")) "94${cleanPhone.substring(1)}" else cleanPhone
    val uri = Uri.parse("https://api.whatsapp.com/send?phone=$formatted")
    val intent = Intent(Intent.ACTION_VIEW, uri)
    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    try {
        context.startActivity(intent)
    } catch (e: Exception) {
        // Fallback
    }
}

private fun openPhoneDialer(context: Context, phoneNumber: String) {
    val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$phoneNumber"))
    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    try {
        context.startActivity(intent)
    } catch (e: Exception) {
        // Fallback
    }
}
