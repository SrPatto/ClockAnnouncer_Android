package com.saltto.clockannouncer.ui.components

import android.content.Context
import android.media.MediaPlayer
import android.net.Uri
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import com.saltto.clockannouncer.R

@Composable
fun Announcer(
    hour: Int,
    minute: Int,
    context: Context,
    play: Boolean,
    on_playChange: (Boolean) -> Unit
) {
    val mediaPlayer = remember(context) { MediaPlayer() }

    DisposableEffect(mediaPlayer) {
        onDispose {
            mediaPlayer.release()
        }
    }

    LaunchedEffect(play, hour, minute) {
        if (play) {
            val linkedAudios = get_linked_audios(hour, minute)
            val audioQueue = ArrayDeque(linkedAudios)

            fun playNext() {
                if (audioQueue.isEmpty()) {
                    on_playChange(false)
                    return
                }

                val nextAudioResId = audioQueue.removeFirst()
                val uri = Uri.parse("android.resource://${context.packageName}/$nextAudioResId")

                try {
                    mediaPlayer.reset()
                    mediaPlayer.setDataSource(context, uri)
                    mediaPlayer.setOnCompletionListener {
                        playNext()
                    }
                    mediaPlayer.prepare()
                    mediaPlayer.start()
                } catch (e: Exception) {
                    e.printStackTrace()
                    on_playChange(false) // Stop on error
                }
            }

            playNext() // Start the sequence
        }
    }
}

fun get_linked_audios(hour: Int, minute: Int): MutableList<Int> {
    val linked_audios = mutableListOf<Int>()

    val numeros_audios = listOf<Int>(
        R.raw.n_0,
        R.raw.un,
        R.raw.n_2,
        R.raw.n_3,
        R.raw.n_4,
        R.raw.n_5,
        R.raw.n_6,
        R.raw.n_7,
        R.raw.n_8,
        R.raw.n_9,
        R.raw.n_10,
        R.raw.n_11,
        R.raw.n_12,
        R.raw.n_13,
        R.raw.n_14,
        R.raw.n_15,
        R.raw.n_16,
        R.raw.n_17,
        R.raw.n_18,
        R.raw.n_19,
        R.raw.n_20,
        R.raw.n_21,
        R.raw.n_22,
        R.raw.n_23,
        R.raw.n_24,
        R.raw.n_25,
        R.raw.n_26,
        R.raw.n_27,
        R.raw.n_28,
        R.raw.n_29,
        R.raw.n_30,
        R.raw.n_31,
        R.raw.n_32,
        R.raw.n_33,
        R.raw.n_34,
        R.raw.n_35,
        R.raw.n_36,
        R.raw.n_37,
        R.raw.n_38,
        R.raw.n_39,
        R.raw.n_40,
        R.raw.n_41,
        R.raw.n_42,
        R.raw.n_43,
        R.raw.n_44,
        R.raw.n_45,
        R.raw.n_46,
        R.raw.n_47,
        R.raw.n_48,
        R.raw.n_49,
        R.raw.n_50,
        R.raw.n_51,
        R.raw.n_52,
        R.raw.n_53,
        R.raw.n_54,
        R.raw.n_55,
        R.raw.n_56,
        R.raw.n_57,
        R.raw.n_58,
        R.raw.n_59
    )

    // Son las <hora> con <minuto> minutos.
    val son_las_audio = R.raw.son_las// Son las...
    val con_audio = R.raw.con // ...con...
    val minutos_audio = R.raw.minutos // ...minutos
    // Special cases
    // Es la una con un minuto
    val es_la_audio = R.raw.es_la // Es la...
    val una_audio = R.raw.una // ...una...
    val minuto_audio = R.raw.minuto // ...minuto
    val minutos_31_audio = R.raw.minutos_31 // ...minutos (cancion)
    // (Son las <Hora> / Es la una) en punto
    val en_punto_audio = R.raw.en_punto // ...en punto

    val hourToAnnounce = if (hour == 0) 12 else hour

    if (hour == 1){
        linked_audios.add(es_la_audio) // First Audio (Es la...)
        linked_audios.add(una_audio)  // Second Audio (...una...)
    }
    else {
        linked_audios.add(son_las_audio) // First Audio (Son las...)
        linked_audios.add(numeros_audios[hourToAnnounce]) // Second Audio (<Hora>)
    }

    if (minute == 0){
        linked_audios.add(en_punto_audio)  // Third Audio (...en punto)
    }
    else{
        linked_audios.add(con_audio) // Third Audio (...con...)
        linked_audios.add(numeros_audios[minute]) // Fourth Audio (<Minutos>)
        if (minute == 1) linked_audios.add(minuto_audio) // Fifth Audio (...minuto)
        else {
            // Fifth Audio (...minutos)
            if (minute == 31) linked_audios.add(minutos_31_audio)
            else linked_audios.add(minutos_audio)

        }
    }

    return linked_audios
}
