package com.candar.akbankgiris.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.candar.akbankgiris.ui.theme.LocalAppColors

@Composable
fun BottomSectionItem(
    modifier: Modifier = Modifier,
    label: String,
    icon: ImageVector,
    secondaryIcon: ImageVector? = null,
    onClick: () -> Unit
) {
    Column(
        modifier = modifier.clickable(
            interactionSource = remember { MutableInteractionSource() },
            indication = null,
            onClick = onClick
        ), horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(64.dp)
        ) {
            Box(
                modifier = Modifier
                    .clip(shape = CircleShape)
                    .background(LocalAppColors.white)
            ) {
                Icon(
                    imageVector = icon,
                    tint = LocalAppColors.red,
                    contentDescription = null,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp)
                )
            }

            if (secondaryIcon != null) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(20.dp)
                        .clip(shape = CircleShape)
                        .background(LocalAppColors.orange)
                        .border(2.dp, color = LocalAppColors.red, shape = CircleShape)
                        .align(Alignment.BottomEnd)
                ) {
                    Icon(
                        imageVector = secondaryIcon,
                        tint = LocalAppColors.white,
                        contentDescription = null,
                        modifier = Modifier.padding(2.dp)

                    )
                }
            }
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = label,
            color = LocalAppColors.white,
            style = TextStyle.Default.copy(
                textAlign = TextAlign.Center, fontSize = 12.sp,
            ),
        )
    }
}