package com.example.shared.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil3.compose.rememberAsyncImagePainter
import mycookbook.shared.generated.resources.Res
import mycookbook.shared.generated.resources.no_img
import org.jetbrains.compose.resources.painterResource

@Composable
fun AsyncImageWithFallback(
    imageUrl: String?,
    contentDescription: String?,
    modifier: Modifier = Modifier,
    contentScale: ContentScale = ContentScale.Crop,
    cornerRadius: Int = 16,
    errorImage: Painter = painterResource(Res.drawable.no_img)
) {
    var imageLoadingResult by remember { mutableStateOf<Result<Painter>?>(null) }

    val painter = rememberAsyncImagePainter(
        model = imageUrl,
        onSuccess = { imageLoadingResult = Result.success(it.painter) },
        onError = {
            it.result.throwable.printStackTrace()
            imageLoadingResult = Result.failure(it.result.throwable)
        }
    )

    Box(
        modifier = modifier.clip(RoundedCornerShape(cornerRadius.dp)),
        contentAlignment = Alignment.Center
    ) {
        when (val result = imageLoadingResult) {
            null -> CircularProgressIndicator()
            else -> Image(
                painter = if (result.isSuccess) painter else errorImage,
                contentDescription = contentDescription,
                modifier = Modifier.fillMaxSize(),
                contentScale = contentScale
            )
        }
    }
}
