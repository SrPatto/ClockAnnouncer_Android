package com.saltto.clockannouncer.ui.components

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun FormattedTime(hour: Int, minute: Int){
    val Time = String.format("%02d:%02d", hour, minute)
    Text(text = Time)
}