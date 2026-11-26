package com.kelompok2.jendela.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.kelompok2.jendela.ui.theme.JendelaColors
import com.kelompok2.jendela.ui.theme.JendelaShape

@Composable
fun RatingCard(
    title: String, score: Int?, modifier: Modifier = Modifier,
    onScoreChange: ((Int) -> Unit)? = null
) {
    require(score == null || score in 1..5)
    Column(modifier.fillMaxWidth().shadow(JendelaShape.CardElevation, JendelaShape.Card)
        .background(JendelaColors.Surface, JendelaShape.Card).padding(16.dp)) {
        Text(title, color = JendelaColors.Ink, style = MaterialTheme.typography.titleMedium)
        Text(score?.let { "$it/5" } ?: "Belum dinilai", color = JendelaColors.Forest,
            style = MaterialTheme.typography.bodyMedium)
        Row(if (onScoreChange != null) Modifier.selectableGroup() else Modifier) {
            for (value in 1..5) {
                val target = if (onScoreChange == null) Modifier.size(20.dp) else
                    Modifier.weight(1f, fill = false).widthIn(max = 48.dp).fillMaxWidth().height(48.dp)
                        .selectable(score == value, role = Role.RadioButton) { onScoreChange(value) }
                        .semantics { contentDescription = "$title, $value dari 5" }
                Box(target, contentAlignment = Alignment.Center) {
                    Spacer(Modifier.size(12.dp).background(
                        if (value <= (score ?: 0)) JendelaColors.Gold else JendelaColors.Inactive,
                        JendelaShape.Capsule
                    ))
                }
            }
        }
    }
}
