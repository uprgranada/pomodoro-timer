package com.certistep.core.ui.components

import android.graphics.BitmapFactory
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.produceState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext

/**
 * Muestra una imagen guardada en `assets/` (p.ej. `images/speaking/...`), no en `res/drawable`.
 * Se usa para contenido de ejercicios (imágenes de Speaking Part 2/3), a diferencia de los
 * recursos de marca (logo, insignias) que sí viven en `core:ui/res/drawable-nodpi`.
 */
@Composable
fun AssetImage(assetPath: String, contentDescription: String?, modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val bitmap by produceState<android.graphics.Bitmap?>(initialValue = null, assetPath) {
        value = runCatching {
            context.assets.open(assetPath).use { BitmapFactory.decodeStream(it) }
        }.getOrNull()
    }

    val loaded = bitmap
    if (loaded != null) {
        Image(
            bitmap = loaded.asImageBitmap(),
            contentDescription = contentDescription,
            modifier = modifier.fillMaxWidth()
        )
    } else {
        Text(text = contentDescription ?: "")
    }
}
