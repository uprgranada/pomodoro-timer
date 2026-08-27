package com.certistep.feature.speaking

import android.content.Context
import android.media.MediaRecorder
import android.os.Build
import dagger.hilt.android.qualifiers.ApplicationContext
import java.io.File
import javax.inject.Inject

/**
 * Graba audio a un fichero interno de la app (regla 45: nunca se sube a un servidor). No se ha
 * podido probar en un dispositivo real en este entorno (sin emulador disponible) — compila y
 * sigue la API estándar de MediaRecorder, pero su comportamiento en tiempo de ejecución no está
 * verificado más allá de eso.
 */
class AudioRecorderManager @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private var recorder: MediaRecorder? = null

    fun start(fileNamePrefix: String): File {
        val dir = File(context.filesDir, "speaking_recordings").apply { mkdirs() }
        val file = File(dir, "$fileNamePrefix-${System.currentTimeMillis()}.m4a")

        val newRecorder = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            MediaRecorder(context)
        } else {
            @Suppress("DEPRECATION")
            MediaRecorder()
        }
        newRecorder.apply {
            setAudioSource(MediaRecorder.AudioSource.MIC)
            setOutputFormat(MediaRecorder.OutputFormat.MPEG_4)
            setAudioEncoder(MediaRecorder.AudioEncoder.AAC)
            setOutputFile(file.absolutePath)
            prepare()
            start()
        }
        recorder = newRecorder
        return file
    }

    fun stop() {
        runCatching { recorder?.stop() }
        runCatching { recorder?.release() }
        recorder = null
    }
}
