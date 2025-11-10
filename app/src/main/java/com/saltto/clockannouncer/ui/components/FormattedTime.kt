package com.saltto.clockannouncer.ui.components

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.saltto.clockannouncer.R

val Digital_play = FontFamily(
    Font(R.font.digital_play, FontWeight.Normal),
    Font(R.font.digital_play, FontWeight.Bold)
)
@Composable
fun FormattedTime(hour: Int, minute: Int){
    val Time = String.format("%02d:%02d", hour, minute)
    Text(text = Time,
        fontFamily = Digital_play,
        fontWeight = FontWeight.Normal,
        fontSize = 90.sp,
        letterSpacing = 4.sp,
        color = Color (0xFFFFEFD0)

        )
}