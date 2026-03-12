package com.example.revestproductbrowser.core.ui

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.StarHalf
import androidx.compose.material.icons.filled.StarOutline
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import kotlin.math.floor

import androidx.compose.ui.tooling.preview.Preview

@Composable
fun RatingBar(
    rating: Double,
    modifier: Modifier = Modifier,
    starSize: Dp = 16.dp,
    starColor: Color = Color(0xFFFFB300),
    maxStars: Int = 5
) {
    Row(modifier = modifier) {
        val filledStars = floor(rating).toInt()
        val hasHalfStar = rating - filledStars >= 0.5
        
        for (i in 1..maxStars) {
            val icon = when {
                i <= filledStars -> Icons.Default.Star
                i == filledStars + 1 && hasHalfStar -> Icons.Default.StarHalf
                else -> Icons.Default.StarOutline
            }
            
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = starColor,
                modifier = Modifier.size(starSize)
            )
            
            if (i < maxStars) {
                Spacer(modifier = Modifier.width(2.dp))
            }
        }
    }
}

@Preview
@Composable
fun RatingBarPreview() {
    Row {
        RatingBar(rating = 4.5)
        Spacer(modifier = Modifier.width(16.dp))
        RatingBar(rating = 3.2, starSize = 24.dp)
        Spacer(modifier = Modifier.width(16.dp))
        RatingBar(rating = 1.8, starColor = Color.Red)
    }
}
