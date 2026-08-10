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
import androidx.compose.material.icons.filled.Brush
import androidx.compose.material.icons.filled.Campaign
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.DesignServices
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Feed
import androidx.compose.material.icons.filled.Movie
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.PostAdd
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush as ComposeBrush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.TechCyanPrimary
import com.example.ui.theme.TechDarkBackground
import com.example.ui.theme.TechSurface
import com.example.ui.theme.TechSurfaceVariant
import com.example.ui.theme.TechTextPrimary
import com.example.ui.theme.TechTextSecondary

data class ServiceItem(
    val id: String,
    val name: String,
    val icon: ImageVector,
    val description: String,
    val category: String
)

val GEN_TECH_SERVICES = listOf(
    ServiceItem(
        id = "Post Design",
        name = "Social Media Post Design",
        icon = Icons.Default.PostAdd,
        description = "High-converting Facebook, Instagram & LinkedIn post creatives designed for maximum engagement.",
        category = "Social Media"
    ),
    ServiceItem(
        id = "Page Cover Design",
        name = "Page Cover Design",
        icon = Icons.Default.Image,
        description = "Professional Facebook page covers, YouTube channel banners & LinkedIn hero headers.",
        category = "Branding"
    ),
    ServiceItem(
        id = "Hand Bill Design",
        name = "Hand Bill Design",
        icon = Icons.Default.Feed,
        description = "Print-ready marketing handbills, promotional flyers & leaflets for local businesses.",
        category = "Marketing"
    ),
    ServiceItem(
        id = "Poster Design",
        name = "Poster Design",
        icon = Icons.Default.Campaign,
        description = "Eye-catching event posters, promotional banners & announcement graphics.",
        category = "Print & Media"
    ),
    ServiceItem(
        id = "Logo Design",
        name = "Logo Design",
        icon = Icons.Default.Palette,
        description = "Memorable vector logos, brand identity marks & typography branding packages.",
        category = "Branding"
    ),
    ServiceItem(
        id = "Video Editing",
        name = "Video Editing",
        icon = Icons.Default.Movie,
        description = "Sleek Reels, TikTok, YouTube video editing with captions, cuts & visual effects.",
        category = "Video"
    ),
    ServiceItem(
        id = "Graphic Design",
        name = "Graphic Design",
        icon = Icons.Default.Brush,
        description = "Custom vector graphics, digital illustrations, infographics & promo assets.",
        category = "Digital Art"
    ),
    ServiceItem(
        id = "Other Creative Services",
        name = "Custom Design",
        icon = Icons.Default.DesignServices,
        description = "Tailored digital solutions, educational materials, certificates & custom requests.",
        category = "Custom"
    )
)

@Composable
fun ServicesSection(
    onRequestServiceClick: (String) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        // Section Header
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
                text = "OUR SERVICES",
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = TechCyanPrimary,
                letterSpacing = 1.2.sp
            )
        }

        Text(
            text = "Creative Digital Solutions",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = TechTextPrimary
        )

        Text(
            text = "Select any service below to request a custom quote or start your project.",
            fontSize = 13.sp,
            color = TechTextSecondary,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        // Services Grid Cards
        GEN_TECH_SERVICES.forEach { service ->
            ServiceCard(
                service = service,
                onRequestClick = { onRequestServiceClick(service.name) }
            )
            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

@Composable
fun ServiceCard(
    service: ServiceItem,
    onRequestClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .background(TechSurface)
            .border(1.dp, TechSurfaceVariant, RoundedCornerShape(18.dp))
            .padding(16.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(TechCyanPrimary.copy(alpha = 0.15f))
                            .border(1.dp, TechCyanPrimary.copy(alpha = 0.5f), RoundedCornerShape(12.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = service.icon,
                            contentDescription = service.name,
                            tint = TechCyanPrimary,
                            modifier = Modifier.size(24.dp)
                        )
                    }

                    Spacer(modifier = Modifier.width(12.dp))

                    Column {
                        Text(
                            text = service.name,
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp,
                            color = TechTextPrimary
                        )
                        Box(
                            modifier = Modifier
                                .padding(top = 2.dp)
                                .clip(RoundedCornerShape(6.dp))
                                .background(TechSurfaceVariant)
                                .padding(horizontal = 6.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = service.category,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Medium,
                                color = TechCyanPrimary
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = service.description,
                fontSize = 13.sp,
                color = TechTextSecondary,
                lineHeight = 18.sp
            )

            Spacer(modifier = Modifier.height(14.dp))

            Button(
                onClick = onRequestClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(42.dp)
                    .testTag("request_${service.id.lowercase().replace(" ", "_")}_button"),
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = TechCyanPrimary.copy(alpha = 0.15f),
                    contentColor = TechCyanPrimary
                )
            ) {
                Icon(
                    imageVector = Icons.Default.Send,
                    contentDescription = null,
                    modifier = Modifier.size(14.dp),
                    tint = TechCyanPrimary
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "Request Service",
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp,
                    color = TechCyanPrimary
                )
            }
        }
    }
}
