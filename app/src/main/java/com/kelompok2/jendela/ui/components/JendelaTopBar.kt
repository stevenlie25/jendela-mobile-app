package com.kelompok2.jendela.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.kelompok2.jendela.ui.theme.JendelaColors

data class JendelaNavItem(val id: String, val label: String)

@Composable
fun JendelaTopBar(
    logo: Painter?, items: List<JendelaNavItem>, activeId: String?,
    onNavigate: (String) -> Unit, modifier: Modifier = Modifier, enableNavigation: Boolean = true
) {
    Row(
        modifier.fillMaxWidth().background(JendelaColors.Header).statusBarsPadding()
            .padding(horizontal = 12.dp).heightIn(min = 56.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (logo != null) {
            Image(
                painter = logo,
                contentDescription = "Jendela",
                modifier = Modifier.height(32.dp).widthIn(max = 96.dp),
                contentScale = ContentScale.Fit
            )
        } else {
            Text(
                text = "Jendela",
                color = JendelaColors.Forest,
                fontWeight = FontWeight.Bold,
                style = MaterialTheme.typography.titleMedium
            )
        }
        Spacer(Modifier.width(12.dp))
        Row(Modifier.weight(1f).horizontalScroll(rememberScrollState()).selectableGroup(),
            horizontalArrangement = Arrangement.End) {
            items.forEach { item ->
                val active = item.id == activeId
                val itemModifier = if (enableNavigation) {
                    Modifier.selectable(
                        selected = active,
                        role = Role.Tab,
                        onClick = { onNavigate(item.id) }
                    )
                } else {
                    Modifier
                }

            }
        }
    }
}
