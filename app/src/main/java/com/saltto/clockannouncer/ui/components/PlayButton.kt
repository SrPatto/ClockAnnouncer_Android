package com.saltto.clockannouncer.ui.components

import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun PlayButton(shouldAnnounce: Boolean, onShouldAnnounceChange: (Boolean) -> Unit) {
    Button(onClick = {
        if (!shouldAnnounce) onShouldAnnounceChange(true)
    }) {
        Text(text = "Reproducir Hora")
    }
}
