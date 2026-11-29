package com.officeworks.ui.components

import android.graphics.BitmapFactory
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.officeworks.BuildConfig
import com.officeworks.core.constants.ApiRoutes
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.net.URL
import java.util.concurrent.ConcurrentHashMap

private val imageCache = ConcurrentHashMap<String, ImageBitmap>()

@Composable
fun RemoteProductImage(productId: Int, modifier: Modifier = Modifier) {
    val imageRoute = ApiRoutes.PRODUCT_IMAGE.replace("{id}", productId.toString())
    val url = "${BuildConfig.CATALOGUE_API_BASE_URL.trimEnd('/')}/$imageRoute"
    var bitmap by remember(url) { mutableStateOf<ImageBitmap?>(null) }
    LaunchedEffect(url) {
        bitmap = imageCache[url] ?: withContext(Dispatchers.IO) {
            runCatching {
                (URL(url).openConnection() as java.net.HttpURLConnection).run {
                    connectTimeout = 5_000
                    readTimeout = 8_000
                    inputStream.use(BitmapFactory::decodeStream).asImageBitmap()
                }
            }.getOrNull()
        }?.also { imageCache[url] = it }
    }
    Box(modifier.background(Color(0xFFF0F1ED)), contentAlignment = Alignment.Center) {
        val loadedBitmap = bitmap
        if (loadedBitmap != null) {
            Image(
                loadedBitmap,
                contentDescription = "Product image",
                modifier = Modifier.fillMaxSize().padding(10.dp),
                contentScale = ContentScale.Fit
            )
        } else {
            androidx.compose.material3.Text("✦", color = Color(0xFF9BA69E), fontSize = 26.sp)
        }
    }
}
