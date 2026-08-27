package com.certistep.feature.listening

import android.content.Context
import android.media.MediaPlayer
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

/**
 * Reproduce audio empaquetado en `assets/` (regla 32: los audios deben estar disponibles sin
 * conexión). Pequeña clase deliberadamente duplicada de los reproductores de otros módulos
 * feature-* — no dependen entre sí (ver ANALYSIS.md §11).
 */
class ListeningAudioPlayer @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private var player: MediaPlayer? = null

    fun play(assetPath: String, onCompletion: () -> Unit) {
        stop()
        val afd = context.assets.openFd(assetPath)
        player = MediaPlayer().apply {
            setDataSource(afd.fileDescriptor, afd.startOffset, afd.length)
            afd.close()
            setOnCompletionListener { onCompletion() }
            prepare()
            start()
        }
    }

    fun pause() {
        runCatching { player?.pause() }
    }

    fun isPlaying(): Boolean = player?.isPlaying == true

    fun stop() {
        runCatching { player?.stop() }
        runCatching { player?.release() }
        player = null
    }
}
