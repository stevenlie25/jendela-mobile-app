package com.kelompok2.jendela.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.RoundedCornerShape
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
    title: String,
    score: Int?,
    modifier: Modifier = Modifier,
    onScoreChange: ((Int) -> Unit)? = null
) {
    require(score == null || score in 1..5)

    val cardShape = RoundedCornerShape(10.dp)

    Column(
        modifier = modifier
            .fillMaxWidth()
            .shadow(4.dp, cardShape)
            .background(JendelaColors.White, cardShape)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = title,
                modifier = Modifier.weight(1f),
                style = MaterialTheme.typography.titleMedium,
                color = JendelaColors.Heading
            )

            Text(
                text = score?.let { "$it/5" } ?: "Belum dinilai",
                style = MaterialTheme.typography.labelMedium,
                color = if (score == null) {
                    JendelaColors.Muted
                } else {
                    JendelaColors.Forest
                }
            )
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .then(
                    if (onScoreChange != null) Modifier.selectableGroup()
                    else Modifier
                ),
            verticalAlignment = Alignment.CenterVertically
        ) {
            for (value in 1..5) {
                val filled = score != null && value <= score
                val target = Modifier
                    .weight(1f)
                    .height(48.dp)

                val scoreModifier = if (onScoreChange != null) {
                    target
                        .selectable(
                            selected = score == value,
                            role = Role.RadioButton,
                            onClick = { onScoreChange(value) }
                        )
                        .semantics {
                            contentDescription = "$title, $value dari 5"
                        }
                } else {
                    target
                }

                Box(
                    modifier = scoreModifier,
                    contentAlignment = Alignment.Center
                ) {
                    Box(
                        modifier = Modifier
                            .size(28.dp)
                            .background(
                                color = if (filled) {
                                    JendelaColors.Gold
                                } else {
                                    JendelaColors.Inactive
                                },
                                shape = JendelaShape.Capsule
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = value.toString(),
                            style = MaterialTheme.typography.labelMedium,
                            color = JendelaColors.Forest
                        )
                    }
                }
            }
        }
    }
}