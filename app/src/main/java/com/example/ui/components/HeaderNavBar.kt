package com.example.ui.components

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
import androidx.compose.material.icons.filled.AdminPanelSettings
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MedicalServices
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.TrackChanges
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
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

enum class NavTab(val title: String, val icon: ImageVector) {
    HOME("Home", Icons.Default.Home),
    SERVICES("Services", Icons.Default.MedicalServices),
    REQUEST("Request", Icons.Default.Send),
    TRACK("Track", Icons.Default.TrackChanges),
    ADMIN("Admin", Icons.Default.AdminPanelSettings)
}

@Composable
fun HeaderNavBar(
    selectedTab: NavTab,
    onTabSelected: (NavTab) -> Unit,
    isAdminLoggedIn: Boolean
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(TechDarkBackground)
            .padding(top = 12.dp, bottom = 8.dp, start = 16.dp, end = 16.dp)
    ) {
        // Top Header Logo & Brand Title Bar
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.clickable { onTabSelected(NavTab.HOME) }
            ) {
                Box(
                    modifier = Modifier
                        .size(42.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(
                            Brush.linearGradient(
                                colors = listOf(TechCyanPrimary.copy(alpha = 0.3f), TechSurfaceVariant)
                            )
                        )
                        .border(1.dp, TechCyanPrimary.copy(alpha = 0.6f), RoundedCornerShape(12.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.img_gentech_logo),
                        contentDescription = "GEN TECH Logo",
                        modifier = Modifier.size(34.dp).clip(RoundedCornerShape(8.dp))
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "GEN",
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 20.sp,
                            color = TechCyanPrimary,
                            letterSpacing = 1.sp
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "TECH",
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 20.sp,
                            color = TechTextPrimary,
                            letterSpacing = 1.sp
                        )
                    }
                    Text(
                        text = "CREATIVE DIGITAL SERVICES",
                        fontSize = 9.sp,
                        fontWeight = FontWeight.Bold,
                        color = TechTextSecondary,
                        letterSpacing = 1.2.sp
                    )
                }
            }

            // Quick Admin Toggle Button
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(20.dp))
                    .background(if (isAdminLoggedIn) TechCyanPrimary.copy(alpha = 0.2f) else TechSurface)
                    .border(
                        1.dp,
                        if (isAdminLoggedIn) TechCyanPrimary else TechSurfaceVariant,
                        RoundedCornerShape(20.dp)
                    )
                    .clickable { onTabSelected(NavTab.ADMIN) }
                    .padding(horizontal = 12.dp, vertical = 6.dp)
                    .testTag("admin_nav_button"),
                contentAlignment = Alignment.Center
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.AdminPanelSettings,
                        contentDescription = "Admin Dashboard",
                        tint = if (isAdminLoggedIn) TechCyanPrimary else TechTextSecondary,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = if (isAdminLoggedIn) "ADMIN ACTIVE" else "ADMIN",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (isAdminLoggedIn) TechCyanPrimary else TechTextSecondary
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Navigation Tabs Bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp))
                .background(TechSurface)
                .border(1.dp, TechSurfaceVariant, RoundedCornerShape(16.dp))
                .padding(4.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            NavTab.entries.forEach { tab ->
                val isSelected = selectedTab == tab
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(12.dp))
                        .then(
                            if (isSelected) {
                                Modifier.background(
                                    Brush.linearGradient(
                                        colors = listOf(TechCyanPrimary.copy(alpha = 0.25f), TechSurfaceVariant)
                                    )
                                )
                            } else {
                                Modifier.background(Color.Transparent)
                            }
                        )
                        .border(
                            1.dp,
                            if (isSelected) TechCyanPrimary.copy(alpha = 0.8f) else Color.Transparent,
                            RoundedCornerShape(12.dp)
                        )
                        .clickable { onTabSelected(tab) }
                        .padding(vertical = 8.dp)
                        .testTag("nav_tab_${tab.name.lowercase()}"),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Icon(
                            imageVector = tab.icon,
                            contentDescription = tab.title,
                            tint = if (isSelected) TechCyanPrimary else TechTextSecondary,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = tab.title,
                            fontSize = 11.sp,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                            color = if (isSelected) TechTextPrimary else TechTextSecondary
                        )
                    }
                }
            }
        }
    }
}
