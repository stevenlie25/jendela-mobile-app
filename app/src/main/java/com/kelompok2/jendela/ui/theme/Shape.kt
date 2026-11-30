package com.kelompok2.jendela.ui.theme

import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

object JendelaShape {
    val Card = RoundedCornerShape(10.dp)
    val Field = RoundedCornerShape(12.dp)
    val Capsule = CircleShape
    val CardElevation = 4.dp
    val ActionElevation = 2.dp
    val FabElevation = 5.dp
    val Material = Shapes(Field, Field, Card, Card, Card)
}
