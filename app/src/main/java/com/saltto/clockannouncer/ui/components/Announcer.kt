package com.saltto.clockannouncer.ui.components

import android.content.Context
import android.media.MediaPlayer
import androidx.compose.ui.platform.LocalContext
import androidx.media3.exoplayer.ExoPlayer

fun Announcer(hour: Int, minute: Int, context: Context){
    var linked_audios = get_linked_audios(hour, minute)

    val player = ExoPlayer.Builder(context).build()

    
}

fun get_linked_audios(hour: Int, minute: Int): MutableList<Int> {
    var linked_audios = mutableListOf<Int>()

    val number_audios = listOf<Int>(

    )
    // Son las <hora> <tiempo del dia> con <minuto> minutos.
    val its_audio = 0 // Son las...
    val morning_audio = 0 // ...de la mañana...
    val noon_audio = 0 // ...de la tarde...
    val night_audio = 0 // ...de la noche...
    val with_audio = 0 // ...con...
    val minutes_audio = 0 // ...minutos
    // Special cases
    // Es la una <tiempo del dia> con un minuto
    val one_its_audio = 0 // Es la...
    val one_minute_audio = 0 // ...minuto


    // First Audio (Son las... | Es la...)
    if (hour == 1) linked_audios.add(one_its_audio)
    else linked_audios.add(its_audio)
    // Second Audio (<Hora>)
    linked_audios.add(number_audios[hour])
    // Third Audio (<tiempo del dia>)
    if (hour in 0..5 ) linked_audios.add(morning_audio)
    if (hour in 6..11) linked_audios.add(morning_audio)
    if (hour in 12..17) linked_audios.add(noon_audio)
    if (hour in 18..23) linked_audios.add(night_audio)
    // Fourth Audio (...con...)
    linked_audios.add(with_audio)
    // Fifth Audio (<Minutos>)
    linked_audios.add(number_audios[minute])
    // Sixth Audio (...minutos | ...minuto)
    if (minute == 1) linked_audios.add(one_minute_audio)
    else linked_audios.add(minutes_audio)

    return linked_audios
}
