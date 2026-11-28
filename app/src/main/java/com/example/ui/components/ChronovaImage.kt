package com.example.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Watch
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import coil.compose.SubcomposeAsyncImage
import coil.request.ImageRequest
import coil.size.Size
import com.example.ui.theme.ChampagneGold

@Composable
fun ChronovaImage(
  imageUrl: String,
  contentDescription: String?,
  modifier: Modifier = Modifier,
  contentScale: ContentScale = ContentScale.Crop,
  highResolution: Boolean = false,
  @DrawableRes imageResId: Int? = null,
  @DrawableRes fallbackResId: Int? = null,
) {
  if (imageResId != null) {
    Image(
      painter = painterResource(id = imageResId),
      contentDescription = contentDescription,
      modifier = modifier,
      contentScale = contentScale,
    )
    return
  }

  val context = LocalContext.current
  SubcomposeAsyncImage(
    model = ImageRequest.Builder(context)
      .data(imageUrl)
      .apply {
        if (highResolution) {
          size(Size.ORIGINAL)
        }
      }
      .crossfade(300)
      .build(),
    contentDescription = contentDescription,
    modifier = modifier,
    contentScale = contentScale,
    loading = {
      LuxuryImagePlaceholder(modifier = Modifier.fillMaxSize())
    },
    error = {
      if (fallbackResId != null) {
        Image(
          painter = painterResource(id = fallbackResId),
          contentDescription = contentDescription,
          modifier = Modifier.fillMaxSize(),
          contentScale = contentScale,
        )
      } else {
        Box(
          modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.surfaceContainerLow),
          contentAlignment = Alignment.Center,
        ) {
          Icon(
            imageVector = Icons.Outlined.Watch,
            contentDescription = null,
            tint = ChampagneGold.copy(alpha = 0.7f),
            modifier = Modifier.size(40.dp),
          )
        }
      }
    },
  )
}

@Composable
private fun LuxuryImagePlaceholder(modifier: Modifier = Modifier) {
  val transition = rememberInfiniteTransition(label = "shimmer")
  val alpha by transition.animateFloat(
    initialValue = 0.35f,
    targetValue = 0.75f,
    animationSpec = infiniteRepeatable(
      animation = tween(durationMillis = 900),
      repeatMode = RepeatMode.Reverse,
    ),
    label = "shimmer_alpha",
  )
  val base = MaterialTheme.colorScheme.surfaceContainerLow
  val highlight = MaterialTheme.colorScheme.surfaceContainerHighest.copy(alpha = alpha)
  Box(
    modifier = modifier.background(
      brush = Brush.linearGradient(colors = listOf(base, highlight, base))
    ),
    contentAlignment = Alignment.Center,
  ) {
    Icon(
      imageVector = Icons.Outlined.Watch,
      contentDescription = null,
      tint = ChampagneGold.copy(alpha = 0.35f),
      modifier = Modifier.size(32.dp),
    )
  }
}
