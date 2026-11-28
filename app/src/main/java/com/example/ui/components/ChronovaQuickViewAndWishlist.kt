package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.LocalShipping
import androidx.compose.material.icons.outlined.Shield
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.OrderRecord
import com.example.data.WatchProduct
import com.example.data.WatchSwatch
import com.example.data.formatBdt
import com.example.ui.ConciergeTopic
import com.example.ui.theme.ChampagneGold
import com.example.ui.theme.MonoMediumStyle

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuickViewModalSheet(
  watch: WatchProduct,
  selectedSwatch: WatchSwatch,
  onSelectSwatch: (WatchSwatch) -> Unit,
  onViewFullDetails: () -> Unit,
  onBuyNow: () -> Unit,
  onAddToBag: () -> Unit,
  onDismiss: () -> Unit,
) {
  val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

  ModalBottomSheet(
    onDismissRequest = onDismiss,
    sheetState = sheetState,
    containerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
    contentColor = MaterialTheme.colorScheme.onSurface,
    shape = RoundedCornerShape(topStart = 8.dp, topEnd = 8.dp),
  ) {
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .verticalScroll(rememberScrollState())
        .navigationBarsPadding()
        .padding(bottom = 24.dp),
    ) {
      Box(
        modifier = Modifier
          .fillMaxWidth()
          .padding(horizontal = 20.dp),
      ) {
        Surface(
          shape = RoundedCornerShape(4.dp),
          color = MaterialTheme.colorScheme.surfaceContainerLow,
          border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
          modifier = Modifier.fillMaxWidth(),
        ) {
          ChronovaImage(
            imageUrl = watch.imageUrl,
            imageResId = watch.imageResId,
            fallbackResId = watch.fallbackResId,
            contentDescription = watch.name,
            contentScale = ContentScale.Crop,
            modifier = Modifier
              .fillMaxWidth()
              .aspectRatio(4f / 3f),
          )
        }

        Surface(
          onClick = onDismiss,
          shape = CircleShape,
          color = MaterialTheme.colorScheme.surfaceContainerLowest.copy(alpha = 0.92f),
          border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
          modifier = Modifier
            .align(Alignment.TopEnd)
            .padding(10.dp)
            .size(48.dp)
            .testTag("qv_close_button"),
        ) {
          Box(contentAlignment = Alignment.Center) {
            Icon(
              imageVector = Icons.Outlined.Close,
              contentDescription = "Close quick view",
              tint = MaterialTheme.colorScheme.onSurface,
            )
          }
        }
      }

      Column(
        modifier = Modifier
          .fillMaxWidth()
          .padding(horizontal = 20.dp, vertical = 18.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
      ) {
        Text(
          text = "${watch.gender.label}'s • ${watch.category.label}".uppercase(),
          style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 1.6.sp),
          color = MaterialTheme.colorScheme.secondary,
        )
        Text(
          text = watch.name,
          style = MaterialTheme.typography.headlineMedium,
          color = MaterialTheme.colorScheme.onSurface,
        )
        Text(
          text = watch.brand,
          style = MaterialTheme.typography.labelLarge,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Row(
          verticalAlignment = Alignment.Bottom,
          horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
          Text(
            text = formatBdt(watch.priceBdt),
            style = MaterialTheme.typography.titleMedium.copy(fontFeatureSettings = "tnum"),
            color = MaterialTheme.colorScheme.onSurface,
          )
          Text(
            text = formatBdt(watch.oldPriceBdt),
            style = MaterialTheme.typography.bodyMedium.copy(
              textDecoration = TextDecoration.LineThrough,
              fontFeatureSettings = "tnum",
            ),
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
        }

        Text(
          text = watch.description,
          style = MaterialTheme.typography.bodyMedium,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
        )

        // Swatches
        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(12.dp),
          modifier = Modifier.padding(vertical = 4.dp),
        ) {
          watch.swatches.forEach { swatch ->
            val selected = swatch == selectedSwatch
            Box(
              modifier = Modifier
                .size(32.dp)
                .clip(CircleShape)
                .clickable { onSelectSwatch(swatch) }
                .padding(3.dp)
                .then(
                  if (selected) Modifier.border(1.5.dp, ChampagneGold, CircleShape)
                  else Modifier
                )
                .padding(2.dp)
                .clip(CircleShape)
                .background(swatch.color)
                .border(0.8.dp, MaterialTheme.colorScheme.outlineVariant, CircleShape),
            )
          }
          Text(
            text = selectedSwatch.label,
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
        }

        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

        // 2x2 Specifications Grid matching HTML Quick View
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
          ) {
            SpecDetailCell(
              label = "Movement",
              value = watch.movement,
              modifier = Modifier.weight(1f),
            )
            SpecDetailCell(
              label = "Case",
              value = watch.caseSpec,
              modifier = Modifier.weight(1f),
            )
          }
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
          ) {
            SpecDetailCell(
              label = "Strap",
              value = watch.strap,
              modifier = Modifier.weight(1f),
            )
            SpecDetailCell(
              label = "Water Resistance",
              value = watch.waterResistance,
              modifier = Modifier.weight(1f),
            )
          }
        }

        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
          OutlinedButton(
            onClick = onViewFullDetails,
            shape = RoundedCornerShape(2.dp),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary),
            contentPadding = PaddingValues(vertical = 14.dp),
            modifier = Modifier
              .weight(1f)
              .minimumInteractiveComponentSize()
              .testTag("qv_view_details_button"),
          ) {
            Text(
              text = "FULL DETAILS",
              style = MaterialTheme.typography.labelLarge.copy(letterSpacing = 1.2.sp),
              color = MaterialTheme.colorScheme.primary,
            )
          }

          Button(
            onClick = onBuyNow,
            shape = RoundedCornerShape(2.dp),
            colors = ButtonDefaults.buttonColors(
              containerColor = ChampagneGold,
              contentColor = MaterialTheme.colorScheme.onPrimary,
            ),
            contentPadding = PaddingValues(vertical = 14.dp),
            modifier = Modifier
              .weight(1f)
              .minimumInteractiveComponentSize()
              .testTag("qv_buy_now_button"),
          ) {
            Text(
              text = "BUY NOW",
              style = MaterialTheme.typography.labelLarge.copy(letterSpacing = 1.2.sp),
            )
          }
        }

        Button(
          onClick = onAddToBag,
          shape = RoundedCornerShape(2.dp),
          colors = ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.primary,
            contentColor = MaterialTheme.colorScheme.onPrimary,
          ),
          contentPadding = PaddingValues(vertical = 15.dp),
          modifier = Modifier
            .fillMaxWidth()
            .minimumInteractiveComponentSize()
            .testTag("qv_add_to_bag_button"),
        ) {
          Text(
            text = "ADD TO BAG",
            style = MaterialTheme.typography.labelLarge.copy(letterSpacing = 1.6.sp),
          )
        }

        Text(
          text = "2-Year Official Warranty • Free Dhaka Delivery",
          style = MaterialTheme.typography.labelSmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
          textAlign = TextAlign.Center,
          modifier = Modifier.fillMaxWidth(),
        )
      }
    }
  }
}

@Composable
private fun SpecDetailCell(
  label: String,
  value: String,
  modifier: Modifier = Modifier,
) {
  Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(2.dp)) {
    Text(
      text = label,
      style = MaterialTheme.typography.labelSmall,
      color = MaterialTheme.colorScheme.onSurfaceVariant,
    )
    Text(
      text = value,
      style = MaterialTheme.typography.bodyMedium,
      color = MaterialTheme.colorScheme.onSurface,
    )
  }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WishlistSheet(
  wishlistWatches: List<WatchProduct>,
  onInspectWatch: (WatchProduct) -> Unit,
  onAddToBag: (WatchProduct) -> Unit,
  onRemoveFromWishlist: (Int) -> Unit,
  onClearAll: () -> Unit,
  onDismiss: () -> Unit,
) {
  val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

  ModalBottomSheet(
    onDismissRequest = onDismiss,
    sheetState = sheetState,
    containerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
    contentColor = MaterialTheme.colorScheme.onSurface,
    shape = RoundedCornerShape(topStart = 8.dp, topEnd = 8.dp),
  ) {
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .navigationBarsPadding()
        .padding(bottom = 24.dp),
    ) {
      Row(
        modifier = Modifier
          .fillMaxWidth()
          .padding(horizontal = 20.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
      ) {
        Text(
          text = "Saved Timepieces (${wishlistWatches.size})",
          style = MaterialTheme.typography.titleLarge,
          color = MaterialTheme.colorScheme.onSurface,
        )
        Row(verticalAlignment = Alignment.CenterVertically) {
          if (wishlistWatches.isNotEmpty()) {
            androidx.compose.material3.TextButton(
              onClick = onClearAll,
              modifier = Modifier
                .minimumInteractiveComponentSize()
                .testTag("wishlist_clear_all_button"),
            ) {
              Text(
                text = "CLEAR ALL",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.error,
              )
            }
          }
          IconButton(
            onClick = onDismiss,
            modifier = Modifier.minimumInteractiveComponentSize(),
          ) {
            Icon(
              imageVector = Icons.Outlined.Close,
              contentDescription = "Close wishlist",
            )
          }
        }
      }
      HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

      if (wishlistWatches.isEmpty()) {
        Column(
          modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp, vertical = 48.dp),
          horizontalAlignment = Alignment.CenterHorizontally,
          verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
          Icon(
            imageVector = Icons.Outlined.FavoriteBorder,
            contentDescription = null,
            tint = ChampagneGold,
            modifier = Modifier.size(36.dp),
          )
          Text(
            text = "Your Wishlist is Empty",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface,
          )
          Text(
            text = "Tap the heart icon on any timepiece to curate your personal edit.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
          )
        }
      } else {
        LazyColumn(
          contentPadding = PaddingValues(20.dp),
          verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
          items(wishlistWatches, key = { it.id }) { watch ->
            Surface(
              shape = RoundedCornerShape(4.dp),
              color = MaterialTheme.colorScheme.surfaceContainerLow,
              border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
              modifier = Modifier
                .fillMaxWidth()
                .clickable {
                  onDismiss()
                  onInspectWatch(watch)
                },
            ) {
              Row(
                modifier = Modifier.padding(12.dp),
                horizontalArrangement = Arrangement.spacedBy(14.dp),
                verticalAlignment = Alignment.CenterVertically,
              ) {
                ChronovaImage(
                  imageUrl = watch.imageUrl,
                  imageResId = watch.imageResId,
                  fallbackResId = watch.fallbackResId,
                  contentDescription = watch.name,
                  modifier = Modifier
                    .size(72.dp, 88.dp)
                    .clip(RoundedCornerShape(2.dp)),
                )
                Column(
                  modifier = Modifier.weight(1f),
                  verticalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                  Text(
                    text = watch.name,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                  )
                  Text(
                    text = "${watch.category.label} • ${formatBdt(watch.priceBdt)}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.secondary,
                  )
                  Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedButton(
                      onClick = { onAddToBag(watch) },
                      shape = RoundedCornerShape(2.dp),
                      contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                      modifier = Modifier.minimumInteractiveComponentSize(),
                    ) {
                      Text(
                        text = "ADD TO BAG",
                        style = MaterialTheme.typography.labelSmall,
                      )
                    }
                    IconButton(
                      onClick = { onRemoveFromWishlist(watch.id) },
                      modifier = Modifier.minimumInteractiveComponentSize(),
                    ) {
                      Icon(
                        imageVector = Icons.Outlined.DeleteOutline,
                        contentDescription = "Remove ${watch.name} from wishlist",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                      )
                    }
                  }
                }
              }
            }
          }
        }
      }
    }
  }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ConciergeTopicSheet(
  topic: ConciergeTopic,
  orders: List<OrderRecord>,
  onDismiss: () -> Unit,
) {
  val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

  ModalBottomSheet(
    onDismissRequest = onDismiss,
    sheetState = sheetState,
    containerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
    contentColor = MaterialTheme.colorScheme.onSurface,
    shape = RoundedCornerShape(topStart = 8.dp, topEnd = 8.dp),
  ) {
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .verticalScroll(rememberScrollState())
        .navigationBarsPadding()
        .padding(horizontal = 20.dp, vertical = 12.dp)
        .padding(bottom = 24.dp),
      verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Text(
          text = topic.title,
          style = MaterialTheme.typography.headlineMedium,
          color = MaterialTheme.colorScheme.onSurface,
        )
        IconButton(
          onClick = onDismiss,
          modifier = Modifier.minimumInteractiveComponentSize(),
        ) {
          Icon(
            imageVector = Icons.Outlined.Close,
            contentDescription = "Close concierge info",
          )
        }
      }
      HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

      when (topic) {
        ConciergeTopic.TRACK_ORDER -> {
          if (orders.isEmpty()) {
            Surface(
              shape = RoundedCornerShape(4.dp),
              color = MaterialTheme.colorScheme.surfaceContainerLow,
              border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
              modifier = Modifier.fillMaxWidth(),
            ) {
              Column(
                modifier = Modifier.padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
              ) {
                Row(
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                  Icon(
                    imageVector = Icons.Outlined.LocalShipping,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.secondary,
                  )
                  Text(
                    text = "No Active Orders Yet",
                    style = MaterialTheme.typography.titleMedium,
                  )
                }
                Text(
                  text =
                    "Once you confirm an order in your Shopping Bag, your live courier status and CHRONOVA order number will appear right here.",
                  style = MaterialTheme.typography.bodyMedium,
                  color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
              }
            }
          } else {
            orders.forEach { order ->
              Surface(
                shape = RoundedCornerShape(4.dp),
                color = MaterialTheme.colorScheme.surfaceContainerLow,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                modifier = Modifier.fillMaxWidth(),
              ) {
                Column(
                  modifier = Modifier.padding(16.dp),
                  verticalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                  Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                  ) {
                    Text(
                      text = order.orderId,
                      style = MonoMediumStyle,
                      color = MaterialTheme.colorScheme.secondary,
                    )
                    Text(
                      text = formatBdt(order.totalBdt),
                      style = MaterialTheme.typography.titleMedium,
                    )
                  }
                  Text(
                    text = order.itemsSummary,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                  )
                  Text(
                    text = "${order.deliveryZone} • ${order.paymentMethod.label}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                  )
                  Text(
                    text = order.status,
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.secondary,
                  )
                }
              }
            }
          }
        }
        ConciergeTopic.WARRANTY -> {
          ConciergeDetailBox(
            title = "Official 2-Year CHRONOVA Movement Warranty",
            body =
              "Every timepiece includes a serialized certificate of origin and 24 months of movement coverage serviced by our Gulshan Avenue watchmaking atelier in Dhaka.",
          )
        }
        ConciergeTopic.RETURNS -> {
          ConciergeDetailBox(
            title = "7-Day Hassle-Free Return & Exchange",
            body =
              "Unworn watches with intact factory seals and presentation box may be returned or exchanged within 7 days of delivery across Dhaka and nationwide.",
          )
        }
        ConciergeTopic.DELIVERY -> {
          ConciergeDetailBox(
            title = "Complimentary 24H Dhaka Express & Nationwide Insured Courier",
            body =
              "Orders within Dhaka Metro arrive within 24 hours via dedicated CHRONOVA courier. Nationwide deliveries to Chattogram, Sylhet, Rajshahi, Khulna, and beyond arrive in 3–5 business days with full transit insurance.",
          )
        }
      }
    }
  }
}

@Composable
private fun ConciergeDetailBox(title: String, body: String) {
  Surface(
    shape = RoundedCornerShape(4.dp),
    color = MaterialTheme.colorScheme.surfaceContainerLow,
    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
    modifier = Modifier.fillMaxWidth(),
  ) {
    Column(
      modifier = Modifier.padding(18.dp),
      verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
      Icon(
        imageVector = Icons.Outlined.Shield,
        contentDescription = null,
        tint = MaterialTheme.colorScheme.secondary,
      )
      Text(
        text = title,
        style = MaterialTheme.typography.titleMedium,
        color = MaterialTheme.colorScheme.onSurface,
      )
      Text(
        text = body,
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
      )
    }
  }
}
