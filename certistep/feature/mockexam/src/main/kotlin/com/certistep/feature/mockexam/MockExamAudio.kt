package com.certistep.feature.mockexam

import android.content.Context
import android.media.MediaRecorder
import android.os.Build
import dagger.hilt.android.qualifiers.ApplicationContext
import java.io.File
import javax.inject.Inject

/**
 * Copia deliberadamente pequeña de `feature:speaking`'s AudioRecorderManager: los módulos
 * feature-* no dependen entre sí (regla de arquitectura, ANALYSIS.md §11), así que este
 * envoltorio se duplica aquí en vez de romper esa frontera. Sin reproducción durante el examen
 * a propósito — un examen real tampoco deja repasar la grabación a mitad de la prueba. No
 * verificado en un dispositivo real en este entorno (sin emulador disponible).
 */
class MockExamAudioRecorder @Inject constructor(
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
