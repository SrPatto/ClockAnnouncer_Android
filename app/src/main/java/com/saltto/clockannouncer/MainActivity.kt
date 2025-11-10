package com.saltto.clockannouncer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import com.saltto.clockannouncer.ui.components.Announcer
import com.saltto.clockannouncer.ui.components.FormattedTime
import com.saltto.clockannouncer.ui.components.PlayButton
import com.saltto.clockannouncer.ui.theme.ClockAnnouncerTheme
import java.time.LocalDateTime
import kotlinx.coroutines.delay
import java.nio.file.WatchEvent

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ClockAnnouncerTheme {
                MainUI()
            }
        }
    }
}

@Composable
fun MainUI() {
    val context = LocalContext.current
    var localTime by rememberSaveable { mutableStateOf(LocalDateTime.now()) }
    var shouldAnnounce by rememberSaveable { mutableStateOf(true) }

    LaunchedEffect(Unit) {
        while (true) {
            val previousMinute = localTime.minute
            delay(1000)
            localTime = LocalDateTime.now()
            if (localTime.minute != previousMinute) {
                shouldAnnounce = true
            }
        }
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Box(modifier = Modifier.weight(7f),
            contentAlignment = Alignment.Center) {
            FormattedTime(localTime.hour, localTime.minute)
        }
        Box(modifier = Modifier.weight(3f),
            contentAlignment = Alignment.Center) {
            PlayButton(shouldAnnounce = shouldAnnounce, onShouldAnnounceChange = {newValue ->
                shouldAnnounce = newValue
            })
        }

    }

    Announcer(
        hour = localTime.hour,
        minute = localTime.minute,
        context = context,
        play = shouldAnnounce,
        on_playChange = { shouldAnnounce = it }
    )
}

@Preview(showBackground = true)
@Composable
fun Preview() {
    MainUI()
}
