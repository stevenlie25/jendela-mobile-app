package com.kelompok2.jendela.feature.pelatihan

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kelompok2.jendela.R

@Composable
fun JendelaHeader(
    selectedPage: String,
    onLogoClick: () -> Unit,
    onCoursesClick: () -> Unit,
    onBusinessClick: () -> Unit,
    onProfileClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(64.dp)
            .background(
                Brush.horizontalGradient(
                    listOf(Color(0xFFE7C777), Color(0xFF3A6B4C))
                )
            )
            .padding(horizontal = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Image(
            painter = painterResource(R.drawable.logo_jendela),
            contentDescription = "Buka Dashboard",
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .width(86.dp)
                .height(48.dp)
                .clickable(onClick = onLogoClick)
        )

        Spacer(modifier = Modifier.weight(1f))

        HeaderItem("Courses", selectedPage == "courses", onCoursesClick)
        HeaderItem("Business", selectedPage == "business", onBusinessClick)
        HeaderItem("Profile", selectedPage == "profile", onProfileClick)
    }
}

@Composable
private fun HeaderItem(
    title: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    Text(
        text = title,
        color = Color.White,
        fontSize = 11.sp,
        fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal,
        modifier = Modifier
            .clickable(onClick = onClick)
            .padding(vertical = 12.dp)
    )
}