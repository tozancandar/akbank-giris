package com.candar.akbankgiris.ui.components

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.candar.akbankgiris.ui.theme.LocalAppColors

@Composable
fun CustomRowAppBar(tabs: List<String>, selectedIndex: Int, onSelect: (Int) -> Unit) {
    TabRow(
        modifier = Modifier.statusBarsPadding(),
        selectedTabIndex = selectedIndex,
        indicator = { tabPosition ->
            TabRowDefaults.PrimaryIndicator(
                modifier = Modifier.tabIndicatorOffset(tabPosition[selectedIndex]),
                color = LocalAppColors.red,
                width = 50.dp
            )
        },
        divider = {},
        containerColor = LocalAppColors.white,
        contentColor = Color.Transparent
    ) {
        tabs.forEachIndexed { index, tab ->
            Tab(
                selected = selectedIndex == index,
                onClick = { onSelect(index) },
            ) {
                Text(
                    text = tab,
                    color = LocalAppColors.black,
                    modifier = Modifier.padding(vertical = 16.dp)
                )
            }
        }
    }
}