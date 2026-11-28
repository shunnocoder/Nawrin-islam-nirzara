package com.example.ui

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.rememberTransformableState
import androidx.compose.foundation.gestures.transformable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.LocalShipping
import androidx.compose.material.icons.outlined.Payments
import androidx.compose.material.icons.outlined.ShoppingBag
import androidx.compose.material.icons.outlined.Verified
import androidx.compose.material.icons.outlined.ZoomIn
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.WatchProduct
import com.example.data.WatchSwatch
import com.example.data.formatBdt
import com.example.ui.components.ChronovaImage
import com.example.ui.theme.ChampagneGold
import com.example.ui.theme.IvoryWhite
import com.example.ui.theme.MatteBlack
import com.example.ui.theme.MonoMediumStyle

@Composable
fun WatchDetailScreen(
  watch: WatchProduct,
  viewModel: ChronovaViewModel,
) {
  val uiState by viewModel.uiState.collectAsStateWithLifecycle()
  val selectedSwatch = uiState.selectedSwatches[watch.id] ?: watch.swatches.first()
  val isWishlisted = uiState.wishlistIds.contains(watch.id)
  var showFullResLightbox by remember { mutableStateOf(false) }
  val snackbarHostState = remember { SnackbarHostState() }

  LaunchedEffect(uiState.snackbarMessage) {
    val msg = uiState.snackbarMessage
    if (msg != null) {
      snackbarHostState.showSnackbar(msg)
      viewModel.consumeSnackbar()
    }
  }

  BackHandler {
    if (showFullResLightbox) {
      showFullResLightbox = false
    } else {
      viewModel.clearSelectedWatch()
    }
  }

  Scaffold(
    containerColor = MaterialTheme.colorScheme.surface,
    contentWindowInsets = WindowInsets(0, 0, 0, 0),
    snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
    topBar = {
      DetailTopBar(
        watchName = watch.name,
        isWishlisted = isWishlisted,
        cartCount = uiState.cartCount,
        onBackClick = viewModel::clearSelectedWatch,
        onToggleWishlist = { viewModel.toggleWishlist(watch.id) },
        onOpenBag = viewModel::openCart,
      )
    },
    bottomBar = {
      DetailBottomActionBar(
        priceBdt = watch.priceBdt,
        onAddToBag = { viewModel.addToBag(watch, openBagAfter = true) },
        onBuyNow = { viewModel.buyNow(watch) },
      )
    },
  ) { innerPadding ->
    BoxWithConstraints(
      modifier = Modifier
        .fillMaxSize()
        .padding(innerPadding)
    ) {
      val wideLayout = maxWidth >= 780.dp
      if (wideLayout) {
        Row(
          modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 24.dp),
          horizontalArrangement = Arrangement.spacedBy(32.dp),
          verticalAlignment = Alignment.Top,
        ) {
          DetailHighResGallery(
            watch = watch,
            selectedSwatch = selectedSwatch,
            onOpenLightbox = { showFullResLightbox = true },
            modifier = Modifier
              .weight(1f)
              .widthIn(max = 560.dp),
          )
          DetailContentColumn(
            watch = watch,
            selectedSwatch = selectedSwatch,
            onSelectSwatch = { viewModel.selectSwatch(watch.id, it) },
            modifier = Modifier
              .weight(1f)
              .widthIn(max = 560.dp),
          )
        }
      } else {
        Column(
          modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        ) {
          DetailHighResGallery(
            watch = watch,
            selectedSwatch = selectedSwatch,
            onOpenLightbox = { showFullResLightbox = true },
            modifier = Modifier.fillMaxWidth(),
          )
          DetailContentColumn(
            watch = watch,
            selectedSwatch = selectedSwatch,
            onSelectSwatch = { viewModel.selectSwatch(watch.id, it) },
            modifier = Modifier
              .fillMaxWidth()
              .padding(horizontal = 20.dp, vertical = 20.dp),
          )
        }
      }
    }
  }

  if (showFullResLightbox) {
    HighResImageLightbox(
      imageUrl = watch.imageUrl,
      imageResId = watch.imageResId,
      fallbackResId = watch.fallbackResId,
      title = watch.name,
      subtitle = "${watch.caseSpec} • ${selectedSwatch.label}",
      onDismiss = { showFullResLightbox = false },
    )
  }
}

@Composable
private fun DetailTopBar(
  watchName: String,
  isWishlisted: Boolean,
  cartCount: Int,
  onBackClick: () -> Unit,
  onToggleWishlist: () -> Unit,
  onOpenBag: () -> Unit,
) {
  Surface(
    color = MaterialTheme.colorScheme.surfaceContainerLowest,
    modifier = Modifier.fillMaxWidth(),
  ) {
    Column(modifier = Modifier.statusBarsPadding()) {
      Row(
        modifier = Modifier
          .fillMaxWidth()
          .padding(horizontal = 8.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
      ) {
        IconButton(
          onClick = onBackClick,
          modifier = Modifier
            .minimumInteractiveComponentSize()
            .testTag("detail_back_button"),
        ) {
          Icon(
            imageVector = Icons.AutoMirrored.Outlined.ArrowBack,
            contentDescription = "Back to catalog",
            tint = MaterialTheme.colorScheme.onSurface,
          )
        }

        Column(
          modifier = Modifier.weight(1f),
          horizontalAlignment = Alignment.CenterHorizontally,
        ) {
          Text(
            text = "CHRONOVA ATELIER",
            style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 2.0.sp),
            color = MaterialTheme.colorScheme.secondary,
          )
          Text(
            text = watchName,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
          )
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
          IconButton(
            onClick = onToggleWishlist,
            modifier = Modifier
              .minimumInteractiveComponentSize()
              .testTag("detail_wishlist_button"),
          ) {
            Icon(
              imageVector =
                if (isWishlisted) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
              contentDescription = "Toggle wishlist for $watchName",
              tint =
                if (isWishlisted) MaterialTheme.colorScheme.secondary
                else MaterialTheme.colorScheme.onSurface,
            )
          }

          Box(contentAlignment = Alignment.Center) {
            IconButton(
              onClick = onOpenBag,
              modifier = Modifier
                .minimumInteractiveComponentSize()
                .testTag("detail_cart_button"),
            ) {
              Icon(
                imageVector = Icons.Outlined.ShoppingBag,
                contentDescription = "Shopping bag",
                tint = MaterialTheme.colorScheme.onSurface,
              )
            }
            if (cartCount > 0) {
              Box(
                modifier = Modifier
                  .align(Alignment.TopEnd)
                  .offset(x = (-4).dp, y = 4.dp)
                  .size(18.dp)
                  .clip(CircleShape)
                  .background(MaterialTheme.colorScheme.primary),
                contentAlignment = Alignment.Center,
              ) {
                Text(
                  text = cartCount.toString(),
                  style = MaterialTheme.typography.labelSmall.copy(
                    fontSize = 10.sp,
                    lineHeight = 12.sp,
                    fontFeatureSettings = "tnum",
                  ),
                  color = MaterialTheme.colorScheme.onPrimary,
                )
              }
            }
          }
        }
      }
      HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
    }
  }
}

@Composable
private fun DetailHighResGallery(
  watch: WatchProduct,
  selectedSwatch: WatchSwatch,
  onOpenLightbox: () -> Unit,
  modifier: Modifier = Modifier,
) {
  Box(
    modifier = modifier
      .background(MatteBlack)
      .aspectRatio(4f / 4.2f)
      .clickable(onClick = onOpenLightbox)
      .testTag("detail_high_res_image"),
  ) {
    ChronovaImage(
      imageUrl = watch.imageUrl,
      imageResId = watch.imageResId,
      fallbackResId = watch.fallbackResId,
      contentDescription = "${watch.name} high resolution timepiece view",
      contentScale = ContentScale.Crop,
      highResolution = true,
      modifier = Modifier.fillMaxSize(),
    )

    // Subtle bottom editorial vignette for crisp legibility of overlays
    Box(
      modifier = Modifier
        .fillMaxWidth()
        .height(110.dp)
        .align(Alignment.BottomCenter)
        .background(
          Brush.verticalGradient(
            colors = listOf(
              MatteBlack.copy(alpha = 0f),
              MatteBlack.copy(alpha = 0.72f),
            )
          )
        )
    )

    // Rating Pill
    Surface(
      shape = RoundedCornerShape(2.dp),
      color = MatteBlack.copy(alpha = 0.84f),
      border = BorderStroke(1.dp, ChampagneGold.copy(alpha = 0.75f)),
      modifier = Modifier
        .align(Alignment.BottomStart)
        .padding(16.dp),
    ) {
      Row(
        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(5.dp),
      ) {
        Icon(
          imageVector = Icons.Filled.Star,
          contentDescription = null,
          tint = ChampagneGold,
          modifier = Modifier.size(14.dp),
        )
        Text(
          text = "${watch.rating} (${watch.reviewsCount} Reviews) • ${selectedSwatch.label}",
          style = MaterialTheme.typography.labelSmall.copy(fontFeatureSettings = "tnum"),
          color = IvoryWhite,
        )
      }
    }

    // Zoom Lightbox Trigger
    Surface(
      onClick = onOpenLightbox,
      shape = CircleShape,
      color = MatteBlack.copy(alpha = 0.84f),
      border = BorderStroke(1.dp, ChampagneGold),
      modifier = Modifier
        .align(Alignment.BottomEnd)
        .padding(16.dp)
        .size(48.dp)
        .testTag("detail_zoom_button"),
    ) {
      Box(contentAlignment = Alignment.Center) {
        Icon(
          imageVector = Icons.Outlined.ZoomIn,
          contentDescription = "Inspect high-resolution watch image",
          tint = ChampagneGold,
          modifier = Modifier.size(20.dp),
        )
      }
    }
  }
}

@Composable
private fun DetailContentColumn(
  watch: WatchProduct,
  selectedSwatch: WatchSwatch,
  onSelectSwatch: (WatchSwatch) -> Unit,
  modifier: Modifier = Modifier,
) {
  val savings = (watch.oldPriceBdt - watch.priceBdt).coerceAtLeast(0)

  Column(
    modifier = modifier,
    verticalArrangement = Arrangement.spacedBy(16.dp),
  ) {
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
      Text(
        text = "${watch.gender.label}'s Collection • ${watch.category.label}".uppercase(),
        style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 1.8.sp),
        color = MaterialTheme.colorScheme.secondary,
      )
      Text(
        text = watch.name,
        style = MaterialTheme.typography.displayLarge.copy(fontSize = 32.sp, lineHeight = 38.sp),
        color = MaterialTheme.colorScheme.onSurface,
        modifier = Modifier.testTag("detail_watch_title"),
      )
      Text(
        text = watch.brand,
        style = MaterialTheme.typography.labelLarge.copy(letterSpacing = 1.0.sp),
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = Modifier.testTag("detail_watch_brand"),
      )
    }

    Row(
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
      Text(
        text = formatBdt(watch.priceBdt),
        style = MaterialTheme.typography.headlineMedium.copy(
          fontFamily = MaterialTheme.typography.titleMedium.fontFamily,
          fontWeight = FontWeight.SemiBold,
          fontFeatureSettings = "tnum",
        ),
        color = MaterialTheme.colorScheme.onSurface,
        modifier = Modifier.testTag("detail_watch_price"),
      )
      Text(
        text = formatBdt(watch.oldPriceBdt),
        style = MaterialTheme.typography.bodyLarge.copy(
          textDecoration = TextDecoration.LineThrough,
          fontFeatureSettings = "tnum",
        ),
        color = MaterialTheme.colorScheme.onSurfaceVariant,
      )
      if (savings > 0) {
        Surface(
          shape = RoundedCornerShape(2.dp),
          color = MaterialTheme.colorScheme.secondaryContainer,
        ) {
          Text(
            text = "SAVE ${formatBdt(savings)}",
            style = MaterialTheme.typography.labelSmall.copy(fontFeatureSettings = "tnum"),
            color = MaterialTheme.colorScheme.onSecondaryContainer,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
          )
        }
      }
    }

    Text(
      text = watch.description,
      style = MaterialTheme.typography.bodyLarge,
      color = MaterialTheme.colorScheme.onSurfaceVariant,
    )

    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

    // Interactive Finish / Swatch Selection
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
      Text(
        text = "CASE & DIAL FINISH: ${selectedSwatch.label.uppercase()}",
        style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 1.4.sp),
        color = MaterialTheme.colorScheme.onSurface,
      )
      Row(
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically,
      ) {
        watch.swatches.forEach { swatch ->
          val selected = swatch == selectedSwatch
          Surface(
            onClick = { onSelectSwatch(swatch) },
            shape = RoundedCornerShape(2.dp),
            color =
              if (selected) MaterialTheme.colorScheme.secondaryContainer
              else MaterialTheme.colorScheme.surfaceContainerLow,
            border = BorderStroke(
              1.dp,
              if (selected) ChampagneGold else MaterialTheme.colorScheme.outlineVariant,
            ),
            modifier = Modifier
              .minimumInteractiveComponentSize()
              .testTag("detail_swatch_${swatch.name.lowercase()}"),
          ) {
            Row(
              modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
              Box(
                modifier = Modifier
                  .size(16.dp)
                  .clip(CircleShape)
                  .background(swatch.color)
                  .border(1.dp, MaterialTheme.colorScheme.outlineVariant, CircleShape),
              )
              Text(
                text = swatch.label,
                style = MaterialTheme.typography.labelSmall,
                color =
                  if (selected) MaterialTheme.colorScheme.onSecondaryContainer
                  else MaterialTheme.colorScheme.onSurface,
              )
            }
          }
        }
      }
    }

    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

    // Horological Specifications
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
      Text(
        text = "HOROLOGICAL SPECIFICATIONS",
        style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 1.6.sp),
        color = MaterialTheme.colorScheme.secondary,
      )
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
      ) {
        DetailSpecTile(
          label = "MOVEMENT",
          value = watch.movement,
          modifier = Modifier.weight(1f),
        )
        DetailSpecTile(
          label = "CASE",
          value = watch.caseSpec,
          modifier = Modifier.weight(1f),
        )
      }
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
      ) {
        DetailSpecTile(
          label = "STRAP",
          value = watch.strap,
          modifier = Modifier.weight(1f),
        )
        DetailSpecTile(
          label = "WATER RESISTANCE",
          value = watch.waterResistance,
          modifier = Modifier.weight(1f),
        )
      }
    }

    // Maison Assurances
    Surface(
      shape = RoundedCornerShape(4.dp),
      color = MaterialTheme.colorScheme.surfaceContainerLow,
      border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
      modifier = Modifier.fillMaxWidth(),
    ) {
      Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
      ) {
        AssuranceRow(
          icon = Icons.Outlined.LocalShipping,
          title = "Complimentary 24H Express Delivery in Dhaka",
          subtitle = "3–5 days insured courier nationwide across Bangladesh",
        )
        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
        AssuranceRow(
          icon = Icons.Outlined.Verified,
          title = "2-Year Official Warranty & 72-Hour Precision Test",
          subtitle = "Serialized certificate of origin in signature presentation box",
        )
        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
        AssuranceRow(
          icon = Icons.Outlined.Payments,
          title = "bKash, Nagad, Cards & Cash on Delivery",
          subtitle = "Backed by 7-day hassle-free returns and exchanges",
        )
      }
    }

    Spacer(modifier = Modifier.height(8.dp))
  }
}

@Composable
private fun DetailSpecTile(
  label: String,
  value: String,
  modifier: Modifier = Modifier,
) {
  Surface(
    modifier = modifier,
    shape = RoundedCornerShape(2.dp),
    color = MaterialTheme.colorScheme.surfaceContainerLow,
    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
  ) {
    Column(
      modifier = Modifier.padding(14.dp),
      verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
      Text(
        text = label,
        style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 1.2.sp),
        color = MaterialTheme.colorScheme.onSurfaceVariant,
      )
      Text(
        text = value,
        style = MonoMediumStyle,
        color = MaterialTheme.colorScheme.onSurface,
      )
    }
  }
}

@Composable
private fun AssuranceRow(
  icon: ImageVector,
  title: String,
  subtitle: String,
) {
  Row(
    verticalAlignment = Alignment.Top,
    horizontalArrangement = Arrangement.spacedBy(12.dp),
  ) {
    Icon(
      imageVector = icon,
      contentDescription = null,
      tint = MaterialTheme.colorScheme.secondary,
      modifier = Modifier
        .padding(top = 2.dp)
        .size(20.dp),
    )
    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
      Text(
        text = title,
        style = MaterialTheme.typography.titleMedium,
        color = MaterialTheme.colorScheme.onSurface,
      )
      Text(
        text = subtitle,
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
      )
    }
  }
}

@Composable
private fun DetailBottomActionBar(
  priceBdt: Int,
  onAddToBag: () -> Unit,
  onBuyNow: () -> Unit,
) {
  Surface(
    color = MaterialTheme.colorScheme.surfaceContainerLowest,
    shadowElevation = 8.dp,
    modifier = Modifier.fillMaxWidth(),
  ) {
    Column(modifier = Modifier.navigationBarsPadding()) {
      HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
      Row(
        modifier = Modifier
          .fillMaxWidth()
          .padding(horizontal = 16.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically,
      ) {
        OutlinedButton(
          onClick = onAddToBag,
          shape = RoundedCornerShape(2.dp),
          border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary),
          contentPadding = PaddingValues(vertical = 15.dp),
          modifier = Modifier
            .weight(1f)
            .minimumInteractiveComponentSize()
            .testTag("detail_add_to_bag_button"),
        ) {
          Text(
            text = "ADD TO BAG",
            style = MaterialTheme.typography.labelLarge.copy(letterSpacing = 1.4.sp),
            color = MaterialTheme.colorScheme.primary,
          )
        }

        Button(
          onClick = onBuyNow,
          shape = RoundedCornerShape(2.dp),
          colors = ButtonDefaults.buttonColors(
            containerColor = ChampagneGold,
            contentColor = MatteBlack,
          ),
          contentPadding = PaddingValues(vertical = 15.dp),
          modifier = Modifier
            .weight(1.15f)
            .minimumInteractiveComponentSize()
            .testTag("detail_buy_now_button"),
        ) {
          Text(
            text = "BUY NOW • ${formatBdt(priceBdt)}",
            style = MaterialTheme.typography.labelLarge.copy(
              letterSpacing = 1.2.sp,
              fontWeight = FontWeight.SemiBold,
            ),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
          )
        }
      }
    }
  }
}

@Composable
private fun HighResImageLightbox(
  imageUrl: String,
  imageResId: Int?,
  fallbackResId: Int?,
  title: String,
  subtitle: String,
  onDismiss: () -> Unit,
) {
  var scale by remember { mutableFloatStateOf(1f) }
  var offset by remember { mutableStateOf(Offset.Zero) }
  val transformState = rememberTransformableState { zoomChange, panChange, _ ->
    val newScale = (scale * zoomChange).coerceIn(1f, 3.5f)
    scale = newScale
    offset = if (newScale > 1f) offset + panChange else Offset.Zero
  }

  Dialog(
    onDismissRequest = onDismiss,
    properties = DialogProperties(usePlatformDefaultWidth = false),
  ) {
    Surface(
      color = MatteBlack,
      modifier = Modifier.fillMaxSize(),
    ) {
      Box(modifier = Modifier.fillMaxSize()) {
        ChronovaImage(
          imageUrl = imageUrl,
          imageResId = imageResId,
          fallbackResId = fallbackResId,
          contentDescription = "$title high resolution zoom view",
          contentScale = ContentScale.Fit,
          highResolution = true,
          modifier = Modifier
            .fillMaxSize()
            .transformable(state = transformState)
            .graphicsLayer(
              scaleX = scale,
              scaleY = scale,
              translationX = offset.x,
              translationY = offset.y,
            ),
        )

        Row(
          modifier = Modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .padding(16.dp),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Column(modifier = Modifier.weight(1f)) {
            Text(
              text = title,
              style = MaterialTheme.typography.titleLarge,
              color = IvoryWhite,
            )
            Text(
              text = "$subtitle • Pinch to zoom",
              style = MaterialTheme.typography.labelSmall,
              color = ChampagneGold,
            )
          }
          Surface(
            onClick = onDismiss,
            shape = CircleShape,
            color = MatteBlack.copy(alpha = 0.85f),
            border = BorderStroke(1.dp, ChampagneGold),
            modifier = Modifier
              .size(48.dp)
              .testTag("lightbox_close_button"),
          ) {
            Box(contentAlignment = Alignment.Center) {
              Icon(
                imageVector = Icons.Outlined.Close,
                contentDescription = "Close high-resolution view",
                tint = IvoryWhite,
              )
            }
          }
        }
      }
    }
  }
}
