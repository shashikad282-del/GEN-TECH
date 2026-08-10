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
import androidx.compose.material.icons.filled.AttachMoney
import androidx.compose.material.icons.filled.Brush
import androidx.compose.material.icons.filled.HeadsetMic
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.TechCyanPrimary
import com.example.ui.theme.TechSurface
import com.example.ui.theme.TechSurfaceVariant
import com.example.ui.theme.TechTextPrimary
import com.example.ui.theme.TechTextSecondary

data class BenefitItem(
    val title: String,
    val description: String,
    val icon: ImageVector
)

val BENEFITS_LIST = listOf(
    BenefitItem(
        title = "Professional Design",
        description = "Creative and modern designs tailored specifically to your brand.",
        icon = Icons.Default.Brush
    ),
    BenefitItem(
        title = "Affordable Price",
        description = "Professional digital services at reasonable, budget-friendly prices.",
        icon = Icons.Default.AttachMoney
    ),
    BenefitItem(
        title = "Fast Delivery",
        description = "Complete projects promptly within the agreed timeline.",
        icon = Icons.Default.Speed
    ),
    BenefitItem(
        title = "Customer Support",
        description = "Easy, friendly & responsive communication with clients.",
        icon = Icons.Default.HeadsetMic
    ),
    BenefitItem(
        title = "Creative Ideas",
        description = "We turn your initial concepts into professional, high-impact visuals.",
        icon = Icons.Default.Lightbulb
    )
)

@Composable
fun WhyChooseSection() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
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
                text = "WHY CHOOSE GEN TECH",
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = TechCyanPrimary,
                letterSpacing = 1.2.sp
            )
        }

        Text(
            text = "Excellence in Every Pixel",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = TechTextPrimary,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        BENEFITS_LIST.forEach { item ->
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 10.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(TechSurface)
                    .border(1.dp, TechSurfaceVariant, RoundedCornerShape(16.dp))
                    .padding(14.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(TechCyanPrimary.copy(alpha = 0.15f))
                            .border(1.dp, TechCyanPrimary.copy(alpha = 0.4f), CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = item.icon,
                            contentDescription = item.title,
                            tint = TechCyanPrimary,
                            modifier = Modifier.size(20.dp)
                        )
                    }

                    Spacer(modifier = Modifier.width(12.dp))

                    Column {
                        Text(
                            text = item.title,
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp,
                            color = TechTextPrimary
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = item.description,
                            fontSize = 12.sp,
                            color = TechTextSecondary,
                            lineHeight = 16.sp
                        )
                    }
                }
            }
        }
    }
}
