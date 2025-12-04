package com.candar.akbankgiris.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import com.candar.akbankgiris.ui.theme.LocalAppColors

@Composable
fun Avatar(
    modifier: Modifier = Modifier, initial: String = "", size: Dp = 128.dp
) {
    val iconSize = size * 0.35f
    val fontSize = size * 0.35f

    Box(
        modifier = modifier.size(size)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .clip(shape = CircleShape)
                .background(LocalAppColors.gray), contentAlignment = Alignment.Center
        ) {
            if (initial.isNotEmpty()) {
                Text(
                    text = initial, style = TextStyle.Default.copy(
                        color = LocalAppColors.red,
                        fontWeight = FontWeight.Bold,
                        fontSize = fontSize.toSp(),
                    )
                )
            }
        }

        Icon(
            imageVector = Icons.Outlined.Person,
            tint = LocalAppColors.white,
            contentDescription = null,
            modifier = Modifier
                .align(alignment = Alignment.BottomEnd)
                .clip(shape = CircleShape)
                .background(LocalAppColors.red)
                .size(iconSize)
                .padding(4.dp)
        )
    }
}

@Composable
private fun Dp.toSp(): TextUnit {
    return with(LocalDensity.current) { this@toSp.toSp() }
}
