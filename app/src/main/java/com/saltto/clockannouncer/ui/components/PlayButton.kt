package com.saltto.clockannouncer.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun PlayButton(shouldAnnounce: Boolean, onShouldAnnounceChange: (Boolean) -> Unit) {
    Button(onClick = {
        if (!shouldAnnounce) onShouldAnnounceChange(true)
    }, colors = ButtonDefaults.buttonColors(
            containerColor = Color(0xFFEBB35E),
        contentColor = Color(0xFFBD5441)  ),
        border = BorderStroke(2.dp, Color(0xFFFFEFD0))
    )   {
        Text(text = "Reproducir Hora",
            fontFamily = Digital_play,
            fontWeight = FontWeight.Normal,
            fontSize = 20.sp,
            letterSpacing = 1.sp
        )
    }
}
