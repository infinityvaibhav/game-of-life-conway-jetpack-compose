package com.example.gameoflifeconway.presentation

import android.R
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.gameoflifeconway.data.DesignType

@Composable
fun DesignButton(
    designType: DesignType,
    color: Color,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    val scale by animateFloatAsState(
        targetValue = if (isSelected) 1.2f else 1.0f
    )
    Box(
        modifier = Modifier
            .scale(scale)
            .clip(RoundedCornerShape(15.dp))
            .background(
                color.copy(alpha = if (isSelected) 1f else 0.8f)
            )
            .border(
                width = if (isSelected) 2.dp else 0.dp,
                color = Color.Black,
                shape = RoundedCornerShape(15.dp)
            )
            .clickable { onClick() }
            .padding(vertical = 15.dp, horizontal = 10.dp)
    ) {
        Text(
            text = designType.name.replaceFirstChar { it.uppercaseChar() },
            color = Color.White,
            fontSize = 12.sp,
            fontWeight = FontWeight.Medium
        )
    }
}

@Preview
@Composable
private fun DesignButtonPreview() {
    val colors: List<Color> = listOf(Color.Red, Color.Blue, Color.Magenta)
    Column {
        for (color in colors) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                DesignButton(
                    designType = DesignType.TUB,
                    color = color,
                    isSelected = false
                ) { }

                DesignButton(
                    designType = DesignType.TUB,
                    color = color,
                    isSelected = true,
                ) { }
            }
        }
    }
}