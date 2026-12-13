package com.androidharness.app.ui.theme

import android.graphics.BitmapFactory
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import com.androidharness.app.data.HarnessCanvasSettings
import com.androidharness.app.data.HarnessCanvasStore
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import com.kyant.backdrop.backdrops.layerBackdrop
import com.kyant.backdrop.backdrops.rememberLayerBackdrop
import com.kyant.backdrop.backdrops.rememberCombinedBackdrop

internal val LocalHarnessCanvasVisible = staticCompositionLocalOf { false }

@Composable
internal fun HarnessCanvasBackdrop(
    settings: HarnessCanvasSettings,
    isChat: Boolean,
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit,
) {
    Box(modifier) { content() }
}

/** Last canvas settings and decoded image, shared by every chat screen in this process. */
internal object HarnessCanvasMemory {
    @Volatile var settings: HarnessCanvasSettings? = null
    private var key: String? = null
    private var image: ImageBitmap? = null
    fun bitmapFor(cacheKey: String?): ImageBitmap? = synchronized(this) { image.takeIf { cacheKey != null && key == cacheKey } }
    fun remember(cacheKey: String?, bitmap: ImageBitmap) = synchronized(this) { key = cacheKey; image = bitmap }
}
