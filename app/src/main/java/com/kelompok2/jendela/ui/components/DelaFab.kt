package com.kelompok2.jendela.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.kelompok2.jendela.ui.theme.JendelaColors
import com.kelompok2.jendela.ui.theme.JendelaShape

@Composable
fun BoxScope.DelaFab(mascot: Painter, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Box(Modifier.align(Alignment.BottomEnd).then(modifier).size(56.dp)
        .shadow(JendelaShape.FabElevation, JendelaShape.Capsule).clip(JendelaShape.Capsule)
        .background(JendelaColors.Gold).clickable(role = Role.Button, onClick = onClick),
        contentAlignment = Alignment.Center) {
        Image(mascot, "Buka Dela AI", Modifier.size(40.dp), contentScale = ContentScale.Fit)
    }
}

@Composable
fun JendelaActionButton(label: String, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Box(modifier.heightIn(min = 48.dp).shadow(JendelaShape.ActionElevation, JendelaShape.Capsule)
        .clip(JendelaShape.Capsule).background(JendelaColors.Primary)
        .clickable(role = Role.Button, onClick = onClick).padding(horizontal = 20.dp, vertical = 10.dp),
        contentAlignment = Alignment.Center) {
        Text(label, color = JendelaColors.White, style = MaterialTheme.typography.labelLarge)
    }
}
