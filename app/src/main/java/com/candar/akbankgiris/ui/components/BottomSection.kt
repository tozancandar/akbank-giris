package com.candar.akbankgiris.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.candar.akbankgiris.ui.theme.LocalAppColors

data class SectionItem(
    val label: String,
    val icon: ImageVector,
    val secondaryIcon: ImageVector? = null,
    val onClick: () -> Unit = {}
)

@Composable
fun BottomSection(modifier: Modifier = Modifier, items: List<SectionItem>, label: String) {
    Column(
        modifier = modifier
            .background(LocalAppColors.red)
            .fillMaxWidth()
            .padding(top = 32.dp, start = 32.dp, end = 32.dp)
            .navigationBarsPadding()
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween
        ) {
            items.map { item ->
                BottomSectionItem(
                    label = item.label,
                    icon = item.icon,
                    secondaryIcon = item.secondaryIcon,
                    onClick = item.onClick
                )
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        Text(
            text = label,
            color = LocalAppColors.white,
            style = TextStyle.Default.copy(textAlign = TextAlign.Center, fontSize = 12.sp),
            modifier = Modifier.fillMaxWidth()
        )
    }
}