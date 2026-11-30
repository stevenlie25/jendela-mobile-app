package com.kelompok2.jendela.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kelompok2.jendela.ui.theme.JendelaColors

data class JendelaNavItem(val id: String, val label: String)

@Composable
fun JendelaTopBar(
    logo: Painter?,
    items: List<JendelaNavItem>,
    activeId: String?,
    onNavigate: (String) -> Unit,
    modifier: Modifier = Modifier,
    enableNavigation: Boolean = true
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(JendelaColors.Header)
            .statusBarsPadding()
            .height(64.dp)
            .padding(horizontal = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Box(
            modifier = Modifier
                .size(width = 86.dp, height = 48.dp)
                .clickable(
                    enabled = enableNavigation,
                    role = Role.Button,
                    onClickLabel = "Buka Dashboard",
                    onClick = { onNavigate("dashboard") }
                ),
            contentAlignment = Alignment.Center
        ) {
            if (logo != null) {
                Image(
                    painter = logo,
                    contentDescription = "Jendela",
                    contentScale = ContentScale.Fit,
                    modifier = Modifier.size(width = 86.dp, height = 48.dp)
                )
            } else {
                Text(
                    text = "Jendela",
                    color = JendelaColors.Forest,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Box(
            modifier = Modifier.weight(1f),
            contentAlignment = Alignment.CenterEnd
        ) {
            Row(
                modifier = Modifier.horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                items.forEach { item ->
                    Box(
                        modifier = Modifier
                            .height(48.dp)
                            .clickable(
                                enabled = enableNavigation,
                                role = Role.Button,
                                onClick = { onNavigate(item.id) }
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = item.label,
                            color = JendelaColors.White,
                            fontSize = 11.sp,
                            fontWeight = if (item.id == activeId) {
                                FontWeight.Bold
                            } else {
                                FontWeight.Normal
                            },
                            maxLines = 1
                        )
                    }
                }
            }
        }
    }
}
