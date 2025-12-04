package com.candar.akbankgiris.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.ScrollableState
import androidx.compose.foundation.gestures.rememberScrollableState
import androidx.compose.foundation.gestures.scrollable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.AccountBalance
import androidx.compose.material.icons.outlined.CurrencyExchange
import androidx.compose.material.icons.outlined.CurrencyLira
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.outlined.QrCode2
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Devices.PIXEL_9
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.candar.akbankgiris.ui.components.Avatar
import com.candar.akbankgiris.ui.components.BottomSection
import com.candar.akbankgiris.ui.components.CustomRowAppBar
import com.candar.akbankgiris.ui.components.SectionItem
import com.candar.akbankgiris.ui.theme.LocalAppColors

@Composable
fun EntryScreen(modifier: Modifier = Modifier) {
    var selectedIndex by remember { mutableIntStateOf(0) }
    val initial = "CT"
    val tabs = listOf("Biraysel", "Kurumsal")

    val bottomSectionItems = listOf(
        SectionItem(
            label = "FAST\nİşlemleri",
            icon = Icons.Outlined.CurrencyLira,
        ), SectionItem(
            label = "QR\nİşlemleri",
            icon = Icons.Outlined.QrCode2,
            secondaryIcon = Icons.Filled.Star,
        ), SectionItem(
            label = "Fiyat ve\nOranlar",
            icon = Icons.Outlined.CurrencyExchange,
        ), SectionItem(
            label = "En yakın\nAkbank",
            icon = Icons.Outlined.AccountBalance,
        )
    )

    Scaffold(
        modifier = modifier, topBar = {
            CustomRowAppBar(
                tabs = tabs, selectedIndex = selectedIndex, onSelect = { selectedIndex = it })
        }) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(LocalAppColors.white)
                .padding(top = paddingValues.calculateTopPadding())
        ) {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Spacer(modifier = Modifier.height(32.dp))

                Avatar(initial = initial)

                Spacer(modifier = Modifier.height(32.dp))

                Text(
                    text = "İyi günler\nCandar",
                    style = TextStyle.Default.copy(
                        textAlign = TextAlign.Center,
                        color = LocalAppColors.black,
                        fontSize = 48.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                )

                Spacer(modifier = Modifier.height(32.dp))

                TextButton(onClick = {}) {
                    Text(
                        text = "Yoksa Candar değil misin?",
                        style = TextStyle.Default.copy(
                            color = LocalAppColors.red,
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 16.sp
                        )
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = {},
                    modifier = Modifier
                        .padding(horizontal = 64.dp)
                        .fillMaxWidth()
                        .height(64.dp),
                    colors = ButtonDefaults.buttonColors().copy(
                        containerColor = LocalAppColors.red, contentColor = LocalAppColors.white
                    )
                ) { Text(text = "Giriş") }

                Spacer(modifier = Modifier.height(32.dp))

                Icon(
                    imageVector = Icons.Outlined.Notifications,
                    tint = LocalAppColors.red,
                    contentDescription = null,
                    modifier = Modifier
                        .size(64.dp)
                        .border(width = 1.dp, color = LocalAppColors.gray, shape = CircleShape)
                        .padding(16.dp)
                        .clip(shape = CircleShape)
                )

                Spacer(modifier = Modifier.height(32.dp))
            }

            BottomSection(items = bottomSectionItems, label = "1 USD = 42.8082 TL")
        }
    }
}

@Preview(device = PIXEL_9)
@Composable
fun EntryScreenPreview() {
    EntryScreen()
}