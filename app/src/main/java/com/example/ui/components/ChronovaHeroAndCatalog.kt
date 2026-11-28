package com.example.ui.components

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowForward
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.ExpandMore
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.RangeSlider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.ChronovaCatalog
import com.example.data.GenderFilter
import com.example.data.SortOption
import com.example.data.WatchCategory
import com.example.data.WatchProduct
import com.example.data.WatchSwatch
import com.example.data.formatBdt
import com.example.ui.theme.ChampagneGold
import com.example.ui.theme.IvoryWhite
import com.example.ui.theme.MatteBlack
import kotlin.math.roundToInt

@Composable
fun StorefrontSearchBar(
  searchQuery: String,
  resultCount: Int,
  onSearchQueryChange: (String) -> Unit,
  onClearSearch: () -> Unit,
) {
  val focusManager = LocalFocusManager.current

  Box(
    modifier = Modifier
      .fillMaxWidth()
      .background(MaterialTheme.colorScheme.surfaceContainerLow)
      .padding(horizontal = 16.dp, vertical = 12.dp),
    contentAlignment = Alignment.Center,
  ) {
    Column(
      modifier = Modifier
        .widthIn(max = 1200.dp)
        .fillMaxWidth(),
      verticalArrangement = Arrangement.spacedBy(6.dp),
    ) {
      OutlinedTextField(
        value = searchQuery,
        onValueChange = onSearchQueryChange,
        placeholder = {
          Text(
            text = stringResource(R.string.search_placeholder),
            style = MaterialTheme.typography.bodyMedium,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
          )
        },
        leadingIcon = {
          Icon(
            imageVector = Icons.Outlined.Search,
            contentDescription = stringResource(R.string.cd_search_timepieces),
            tint =
              if (searchQuery.isNotBlank()) ChampagneGold
              else MaterialTheme.colorScheme.onSurfaceVariant,
          )
        },
        trailingIcon = {
          if (searchQuery.isNotEmpty()) {
            IconButton(
              onClick = {
                onClearSearch()
                focusManager.clearFocus()
              },
              modifier = Modifier
                .minimumInteractiveComponentSize()
                .testTag("storefront_search_clear_button"),
            ) {
              Icon(
                imageVector = Icons.Outlined.Close,
                contentDescription = "Clear search",
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
              )
            }
          }
        },
        singleLine = true,
        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
        keyboardActions = KeyboardActions(onSearch = { focusManager.clearFocus() }),
        shape = RoundedCornerShape(4.dp),
        colors = OutlinedTextFieldDefaults.colors(
          focusedContainerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
          unfocusedContainerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
          focusedBorderColor = ChampagneGold,
          unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant,
        ),
        modifier = Modifier
          .fillMaxWidth()
          .testTag("storefront_search_input"),
      )

      if (searchQuery.isNotBlank()) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Text(
            text =
              "$resultCount ${if (resultCount == 1) "timepiece" else "timepieces"} matching \"${searchQuery.trim()}\"",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier
              .weight(1f)
              .testTag("storefront_search_result_count"),
          )
          TextButton(
            onClick = {
              onClearSearch()
              focusManager.clearFocus()
            },
            contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp),
            modifier = Modifier.minimumInteractiveComponentSize(),
          ) {
            Text(
              text = "RESET",
              style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 1.0.sp),
              color = MaterialTheme.colorScheme.secondary,
            )
          }
        }
      }
    }
  }
}

@Composable
fun HeroSection(
  onShopMen: () -> Unit,
  onShopWomen: () -> Unit,
) {
  Box(
    modifier = Modifier
      .fillMaxWidth()
      .heightIn(min = 500.dp, max = 600.dp)
      .background(MatteBlack),
    contentAlignment = Alignment.CenterStart,
  ) {
    ChronovaImage(
      imageUrl = ChronovaCatalog.HERO_IMAGE_URL,
      imageResId = R.drawable.img_watch_sovereign_noir,
      contentDescription = "CHRONOVA flagship luxury watches on obsidian stone",
      contentScale = ContentScale.Crop,
      modifier = Modifier.matchParentSize(),
    )

    // Editorial dark scrim matching HTML gradient
    Box(
      modifier = Modifier
        .matchParentSize()
        .background(
          Brush.horizontalGradient(
            colors = listOf(
              MatteBlack.copy(alpha = 0.94f),
              MatteBlack.copy(alpha = 0.80f),
              MatteBlack.copy(alpha = 0.42f),
            )
          )
        )
    )

    Box(
      modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 20.dp, vertical = 48.dp),
      contentAlignment = Alignment.Center,
    ) {
      Column(
        modifier = Modifier
          .widthIn(max = 1200.dp)
          .fillMaxWidth(),
      ) {
        Column(
          modifier = Modifier.widthIn(max = 560.dp),
          verticalArrangement = Arrangement.spacedBy(18.dp),
        ) {
          Text(
            text = stringResource(R.string.hero_eyebrow),
            style = MaterialTheme.typography.labelLarge.copy(letterSpacing = 2.0.sp),
            color = ChampagneGold,
          )
          Text(
            text = stringResource(R.string.hero_headline),
            style = MaterialTheme.typography.displayLarge,
            color = IvoryWhite,
          )
          Text(
            text = stringResource(R.string.hero_subtitle),
            style = MaterialTheme.typography.bodyLarge,
            color = IvoryWhite.copy(alpha = 0.88f),
          )

          Row(
            modifier = Modifier.padding(top = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
          ) {
            Button(
              onClick = onShopMen,
              shape = RoundedCornerShape(2.dp),
              colors = ButtonDefaults.buttonColors(
                containerColor = ChampagneGold,
                contentColor = MatteBlack,
              ),
              contentPadding = PaddingValues(horizontal = 24.dp, vertical = 14.dp),
              modifier = Modifier
                .minimumInteractiveComponentSize()
                .testTag("hero_shop_men_button"),
            ) {
              Text(
                text = stringResource(R.string.cta_shop_men).uppercase(),
                style = MaterialTheme.typography.labelLarge.copy(
                  letterSpacing = 1.6.sp,
                  fontWeight = FontWeight.SemiBold,
                ),
              )
            }

            OutlinedButton(
              onClick = onShopWomen,
              shape = RoundedCornerShape(2.dp),
              border = BorderStroke(1.dp, IvoryWhite),
              colors = ButtonDefaults.outlinedButtonColors(
                containerColor = Color.Transparent,
                contentColor = IvoryWhite,
              ),
              contentPadding = PaddingValues(horizontal = 24.dp, vertical = 14.dp),
              modifier = Modifier
                .minimumInteractiveComponentSize()
                .testTag("hero_shop_women_button"),
            ) {
              Text(
                text = stringResource(R.string.cta_shop_women).uppercase(),
                style = MaterialTheme.typography.labelLarge.copy(
                  letterSpacing = 1.6.sp,
                  fontWeight = FontWeight.Medium,
                ),
              )
            }
          }
        }
      }
    }
  }
}

@Composable
fun MaisonCollectionsSection(
  onExploreMen: () -> Unit,
  onExploreWomen: () -> Unit,
) {
  Box(
    modifier = Modifier
      .fillMaxWidth()
      .padding(horizontal = 16.dp, vertical = 40.dp),
    contentAlignment = Alignment.Center,
  ) {
    BoxWithConstraints(
      modifier = Modifier
        .widthIn(max = 1200.dp)
        .fillMaxWidth()
    ) {
      val useTwoColumns = maxWidth >= 680.dp
      if (useTwoColumns) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(20.dp),
        ) {
          MaisonEditCard(
            eyebrow = "FOR GENTLEMEN",
            title = "Men's Edit",
            description =
              "Chronographs, Luxury Classic, Minimalist, Sport, Leather & Stainless Steel.",
            ctaLabel = "EXPLORE MEN'S",
            imageUrl = ChronovaCatalog.watches[1].imageUrl,
            imageResId = ChronovaCatalog.watches[1].imageResId,
            fallbackResId = ChronovaCatalog.watches[1].fallbackResId,
            testTag = "maison_men_card",
            onClick = onExploreMen,
            modifier = Modifier.weight(1f),
          )
          MaisonEditCard(
            eyebrow = "FOR LADIES",
            title = "Women's Edit",
            description =
              "Rose Gold, Diamond-Style, Elegant Luxury, Minimalist, Classic Leather & Modern Fashion.",
            ctaLabel = "EXPLORE WOMEN'S",
            imageUrl = ChronovaCatalog.watches[3].imageUrl,
            imageResId = ChronovaCatalog.watches[3].imageResId,
            fallbackResId = ChronovaCatalog.watches[3].fallbackResId,
            testTag = "maison_women_card",
            onClick = onExploreWomen,
            modifier = Modifier.weight(1f),
          )
        }
      } else {
        Column(
          modifier = Modifier.fillMaxWidth(),
          verticalArrangement = Arrangement.spacedBy(20.dp),
        ) {
          MaisonEditCard(
            eyebrow = "FOR GENTLEMEN",
            title = "Men's Edit",
            description =
              "Chronographs, Luxury Classic, Minimalist, Sport, Leather & Stainless Steel.",
            ctaLabel = "EXPLORE MEN'S",
            imageUrl = ChronovaCatalog.watches[1].imageUrl,
            imageResId = ChronovaCatalog.watches[1].imageResId,
            fallbackResId = ChronovaCatalog.watches[1].fallbackResId,
            testTag = "maison_men_card",
            onClick = onExploreMen,
            modifier = Modifier.fillMaxWidth(),
          )
          MaisonEditCard(
            eyebrow = "FOR LADIES",
            title = "Women's Edit",
            description =
              "Rose Gold, Diamond-Style, Elegant Luxury, Minimalist, Classic Leather & Modern Fashion.",
            ctaLabel = "EXPLORE WOMEN'S",
            imageUrl = ChronovaCatalog.watches[3].imageUrl,
            imageResId = ChronovaCatalog.watches[3].imageResId,
            fallbackResId = ChronovaCatalog.watches[3].fallbackResId,
            testTag = "maison_women_card",
            onClick = onExploreWomen,
            modifier = Modifier.fillMaxWidth(),
          )
        }
      }
    }
  }
}

@Composable
private fun MaisonEditCard(
  eyebrow: String,
  title: String,
  description: String,
  ctaLabel: String,
  imageUrl: String,
  imageResId: Int?,
  fallbackResId: Int?,
  testTag: String,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  Card(
    onClick = onClick,
    modifier = modifier.testTag(testTag),
    shape = RoundedCornerShape(4.dp),
    colors = CardDefaults.cardColors(
      containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
    ),
    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
  ) {
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .heightIn(min = 210.dp),
      verticalAlignment = Alignment.CenterVertically,
    ) {
      Column(
        modifier = Modifier
          .weight(1.15f)
          .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
      ) {
        Text(
          text = eyebrow,
          style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 1.6.sp),
          color = MaterialTheme.colorScheme.secondary,
        )
        Text(
          text = title,
          style = MaterialTheme.typography.headlineMedium,
          color = MaterialTheme.colorScheme.onSurface,
        )
        Text(
          text = description,
          style = MaterialTheme.typography.bodyMedium,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
          maxLines = 4,
          overflow = TextOverflow.Ellipsis,
        )
        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(6.dp),
          modifier = Modifier.padding(top = 4.dp),
        ) {
          Text(
            text = ctaLabel,
            style = MaterialTheme.typography.labelLarge.copy(letterSpacing = 1.2.sp),
            color = MaterialTheme.colorScheme.onSurface,
          )
          Icon(
            imageVector = Icons.AutoMirrored.Outlined.ArrowForward,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.secondary,
            modifier = Modifier.size(18.dp),
          )
        }
      }

      ChronovaImage(
        imageUrl = imageUrl,
        imageResId = imageResId,
        fallbackResId = fallbackResId,
        contentDescription = title,
        contentScale = ContentScale.Crop,
        modifier = Modifier
          .weight(0.85f)
          .aspectRatio(3f / 4f),
      )
    }
  }
}

@Composable
fun CatalogHeaderAndFilters(
  activeGender: GenderFilter,
  activeCategory: WatchCategory,
  sortOption: SortOption,
  priceRangeMinBdt: Int,
  priceRangeMaxBdt: Int,
  isPriceRangeFiltered: Boolean,
  resultCount: Int,
  searchQuery: String,
  onSelectGender: (GenderFilter) -> Unit,
  onSelectCategory: (WatchCategory) -> Unit,
  onSelectSort: (SortOption) -> Unit,
  onPriceRangeChange: (Int, Int) -> Unit,
  onResetPriceRange: () -> Unit,
  onClearSearch: () -> Unit,
) {
  var sortDropdownExpanded by remember { mutableStateOf(false) }

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .background(MaterialTheme.colorScheme.surfaceContainerLow)
      .padding(top = 36.dp, bottom = 20.dp),
    horizontalAlignment = Alignment.CenterHorizontally,
  ) {
    Column(
      modifier = Modifier
        .widthIn(max = 1200.dp)
        .fillMaxWidth()
        .padding(horizontal = 16.dp),
      verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
      Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(
          text = "CURATED SELECTION",
          style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 1.8.sp),
          color = MaterialTheme.colorScheme.secondary,
        )
        Text(
          text = "Best-Selling Timepieces",
          style = MaterialTheme.typography.headlineLarge,
          color = MaterialTheme.colorScheme.onSurface,
        )
      }

      // Gender Tabs + Sort Selector
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Surface(
          shape = RoundedCornerShape(2.dp),
          color = MaterialTheme.colorScheme.surfaceContainerLowest,
          border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
          modifier = Modifier.weight(1f, fill = false),
        ) {
          Row(
            modifier = Modifier
              .horizontalScroll(rememberScrollState())
              .padding(4.dp),
            horizontalArrangement = Arrangement.spacedBy(4.dp),
          ) {
            GenderFilter.entries.forEach { gender ->
              val selected = activeGender == gender
              Surface(
                onClick = { onSelectGender(gender) },
                shape = RoundedCornerShape(2.dp),
                color = if (selected) MaterialTheme.colorScheme.primary else Color.Transparent,
                modifier = Modifier
                  .minimumInteractiveComponentSize()
                  .testTag("gender_tab_${gender.name.lowercase()}"),
              ) {
                Box(
                  modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                  contentAlignment = Alignment.Center,
                ) {
                  Text(
                    text = gender.label.uppercase(),
                    style = MaterialTheme.typography.labelLarge.copy(letterSpacing = 1.0.sp),
                    color =
                      if (selected) MaterialTheme.colorScheme.onPrimary
                      else MaterialTheme.colorScheme.onSurfaceVariant,
                  )
                }
              }
            }
          }
        }

        Spacer(modifier = Modifier.width(8.dp))

        Box {
          Surface(
            onClick = { sortDropdownExpanded = true },
            shape = RoundedCornerShape(2.dp),
            color = MaterialTheme.colorScheme.surfaceContainerLowest,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
            modifier = Modifier
              .minimumInteractiveComponentSize()
              .testTag("sort_dropdown_button"),
          ) {
            Row(
              modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(4.dp),
            ) {
              Text(
                text = sortOption.label,
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
              )
              Icon(
                imageVector = Icons.Outlined.ExpandMore,
                contentDescription = "Select sort order",
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(18.dp),
              )
            }
          }

          DropdownMenu(
            expanded = sortDropdownExpanded,
            onDismissRequest = { sortDropdownExpanded = false },
          ) {
            SortOption.entries.forEach { option ->
              val isSelected = sortOption == option
              DropdownMenuItem(
                text = {
                  Text(
                    text = option.label,
                    style = MaterialTheme.typography.bodyMedium.copy(
                      fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal,
                    ),
                  )
                },
                trailingIcon = if (isSelected) {
                  {
                    Icon(
                      imageVector = Icons.Filled.Check,
                      contentDescription = null,
                      tint = ChampagneGold,
                      modifier = Modifier.size(18.dp),
                    )
                  }
                } else {
                  null
                },
                onClick = {
                  onSelectSort(option)
                  sortDropdownExpanded = false
                },
                modifier = Modifier.testTag("sort_option_${option.name.lowercase()}"),
              )
            }
          }
        }
      }

      // Category Filter Pills
      Row(
        modifier = Modifier
          .fillMaxWidth()
          .horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        WatchCategory.entries.forEach { category ->
          val selected = activeCategory == category
          Surface(
            onClick = { onSelectCategory(category) },
            shape = CircleShape,
            color =
              if (selected) MaterialTheme.colorScheme.primary
              else MaterialTheme.colorScheme.surfaceContainerLowest,
            border = BorderStroke(
              1.dp,
              if (selected) MaterialTheme.colorScheme.primary
              else MaterialTheme.colorScheme.outlineVariant,
            ),
            modifier = Modifier
              .minimumInteractiveComponentSize()
              .testTag("category_pill_${category.name.lowercase()}"),
          ) {
            Box(
              modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
              contentAlignment = Alignment.Center,
            ) {
              Text(
                text = category.label.uppercase(),
                style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 1.0.sp),
                color =
                  if (selected) MaterialTheme.colorScheme.onPrimary
                  else MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
              )
            }
          }
        }
      }

      // Price Range Slider Filter
      PriceRangeFilterSection(
        minBdt = priceRangeMinBdt,
        maxBdt = priceRangeMaxBdt,
        isFiltered = isPriceRangeFiltered,
        resultCount = resultCount,
        onPriceRangeChange = onPriceRangeChange,
        onReset = onResetPriceRange,
      )

      if (searchQuery.isNotBlank()) {
        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
          Text(
            text = "Showing results for \"$searchQuery\"",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
          Text(
            text = "Clear",
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.secondary,
            modifier = Modifier
              .clickable(onClick = onClearSearch)
              .padding(4.dp),
          )
        }
      }
    }
  }
}

@Composable
fun PriceRangeFilterSection(
  minBdt: Int,
  maxBdt: Int,
  isFiltered: Boolean,
  resultCount: Int,
  onPriceRangeChange: (Int, Int) -> Unit,
  onReset: () -> Unit,
) {
  Surface(
    shape = RoundedCornerShape(4.dp),
    color = MaterialTheme.colorScheme.surfaceContainerLowest,
    border = BorderStroke(
      width = 1.dp,
      color = if (isFiltered) ChampagneGold else MaterialTheme.colorScheme.outlineVariant,
    ),
    modifier = Modifier
      .fillMaxWidth()
      .testTag("price_range_filter_card"),
  ) {
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 16.dp, vertical = 12.dp),
      verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
          Text(
            text = "PRICE RANGE",
            style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 1.4.sp),
            color = MaterialTheme.colorScheme.secondary,
          )
          Text(
            text = "${formatBdt(minBdt)} – ${formatBdt(maxBdt)}",
            style = MaterialTheme.typography.titleSmall.copy(
              fontFeatureSettings = "tnum",
              fontWeight = FontWeight.SemiBold,
            ),
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.testTag("price_range_value_label"),
          )
        }

        if (isFiltered) {
          TextButton(
            onClick = onReset,
            contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
            modifier = Modifier
              .minimumInteractiveComponentSize()
              .testTag("price_range_reset_button"),
          ) {
            Text(
              text = "RESET",
              style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 1.0.sp),
              color = MaterialTheme.colorScheme.secondary,
            )
          }
        } else {
          Text(
            text = "$resultCount ${if (resultCount == 1) "watch" else "watches"}",
            style = MaterialTheme.typography.labelMedium.copy(fontFeatureSettings = "tnum"),
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
        }
      }

      RangeSlider(
        value = minBdt.toFloat()..maxBdt.toFloat(),
        onValueChange = { range ->
          val step = ChronovaCatalog.PRICE_STEP_BDT.toFloat()
          val snappedMin =
            (range.start / step).roundToInt() * ChronovaCatalog.PRICE_STEP_BDT
          val snappedMax =
            (range.endInclusive / step).roundToInt() * ChronovaCatalog.PRICE_STEP_BDT
          onPriceRangeChange(snappedMin, maxOf(snappedMin, snappedMax))
        },
        valueRange =
          ChronovaCatalog.MIN_PRICE_BDT.toFloat()..ChronovaCatalog.MAX_PRICE_BDT.toFloat(),
        colors = SliderDefaults.colors(
          thumbColor = ChampagneGold,
          activeTrackColor = ChampagneGold,
          inactiveTrackColor = MaterialTheme.colorScheme.outlineVariant,
        ),
        modifier = Modifier
          .fillMaxWidth()
          .semantics {
            contentDescription = "Filter watches by price from ${formatBdt(minBdt)} to ${formatBdt(maxBdt)}"
          }
          .testTag("price_range_slider"),
      )

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
      ) {
        Text(
          text = formatBdt(ChronovaCatalog.MIN_PRICE_BDT),
          style = MaterialTheme.typography.labelSmall.copy(fontFeatureSettings = "tnum"),
          color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Text(
          text = formatBdt(ChronovaCatalog.MAX_PRICE_BDT),
          style = MaterialTheme.typography.labelSmall.copy(fontFeatureSettings = "tnum"),
          color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
      }
    }
  }
}

@Composable
fun WatchProductCard(
  watch: WatchProduct,
  selectedSwatch: WatchSwatch,
  isWishlisted: Boolean,
  onSelectSwatch: (WatchSwatch) -> Unit,
  onToggleWishlist: () -> Unit,
  onOpenDetail: () -> Unit,
  onQuickView: () -> Unit,
  onAddToBag: () -> Unit,
  modifier: Modifier = Modifier,
) {
  Card(
    modifier = modifier.testTag("product_card_${watch.id}"),
    shape = RoundedCornerShape(4.dp),
    colors = CardDefaults.cardColors(
      containerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
    ),
    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
  ) {
    Column(modifier = Modifier.fillMaxWidth()) {
      // Product Image + Wishlist & Quick View overlays
      Box(
        modifier = Modifier
          .fillMaxWidth()
          .aspectRatio(3f / 4f)
          .background(MaterialTheme.colorScheme.surfaceContainerLow)
          .clickable(onClick = onOpenDetail),
      ) {
        ChronovaImage(
          imageUrl = watch.imageUrl,
          imageResId = watch.imageResId,
          fallbackResId = watch.fallbackResId,
          contentDescription = watch.name,
          contentScale = ContentScale.Crop,
          modifier = Modifier.fillMaxSize(),
        )

        if (watch.isLimitedEdition) {
          Surface(
            shape = RoundedCornerShape(2.dp),
            color = MatteBlack.copy(alpha = 0.86f),
            border = BorderStroke(1.dp, ChampagneGold),
            modifier = Modifier
              .align(Alignment.TopStart)
              .padding(12.dp),
          ) {
            Text(
              text = "LIMITED EDITION",
              style = MaterialTheme.typography.labelSmall.copy(
                letterSpacing = 1.1.sp,
                fontSize = 10.sp,
              ),
              color = ChampagneGold,
              modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            )
          }
        }

        // Wishlist Heart Button
        val heartScale by animateFloatAsState(
          targetValue = if (isWishlisted) 1.15f else 1.0f,
          animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMedium,
          ),
          label = "wishlist_heart_scale",
        )
        Surface(
          onClick = onToggleWishlist,
          shape = CircleShape,
          color = MaterialTheme.colorScheme.surfaceContainerLowest.copy(alpha = 0.92f),
          border = BorderStroke(
            width = 1.dp,
            color =
              if (isWishlisted) ChampagneGold
              else MaterialTheme.colorScheme.outlineVariant,
          ),
          modifier = Modifier
            .align(Alignment.TopEnd)
            .padding(12.dp)
            .size(48.dp)
            .semantics {
              contentDescription =
                if (isWishlisted) "Remove ${watch.name} from wishlist"
                else "Save ${watch.name} to wishlist"
            }
            .testTag("wishlist_toggle_${watch.id}"),
        ) {
          Box(contentAlignment = Alignment.Center) {
            Icon(
              imageVector =
                if (isWishlisted) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
              contentDescription = null,
              tint =
                if (isWishlisted) MaterialTheme.colorScheme.secondary
                else MaterialTheme.colorScheme.onSurface,
              modifier = Modifier
                .size(20.dp)
                .graphicsLayer(scaleX = heartScale, scaleY = heartScale),
            )
          }
        }

        // Quick View Pill at Bottom of Photo
        Surface(
          onClick = onQuickView,
          shape = RoundedCornerShape(2.dp),
          color = MaterialTheme.colorScheme.surfaceContainerLowest.copy(alpha = 0.94f),
          border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
          modifier = Modifier
            .align(Alignment.BottomCenter)
            .fillMaxWidth()
            .padding(12.dp)
            .minimumInteractiveComponentSize()
            .testTag("quick_view_button_${watch.id}"),
        ) {
          Row(
            modifier = Modifier.padding(vertical = 10.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Icon(
              imageVector = Icons.Outlined.Visibility,
              contentDescription = null,
              tint = MaterialTheme.colorScheme.onSurface,
              modifier = Modifier.size(16.dp),
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
              text = "QUICK VIEW",
              style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 1.2.sp),
              color = MaterialTheme.colorScheme.onSurface,
            )
          }
        }
      }

      // Details Body
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Text(
            text = "${watch.category.label} • ${watch.releaseYear}".uppercase(),
            style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 1.5.sp),
            color = MaterialTheme.colorScheme.secondary,
          )
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(3.dp),
          ) {
            Icon(
              imageVector = Icons.Filled.Star,
              contentDescription = null,
              tint = ChampagneGold,
              modifier = Modifier.size(14.dp),
            )
            Text(
              text = "${watch.rating} (${watch.reviewsCount})",
              style = MaterialTheme.typography.labelSmall.copy(fontFeatureSettings = "tnum"),
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
        }

        Text(
          text = watch.name,
          style = MaterialTheme.typography.titleLarge,
          color = MaterialTheme.colorScheme.onSurface,
          maxLines = 1,
          overflow = TextOverflow.Ellipsis,
          modifier = Modifier.clickable(onClick = onOpenDetail),
        )

        Text(
          text = watch.brand,
          style = MaterialTheme.typography.labelMedium.copy(letterSpacing = 0.6.sp),
          color = MaterialTheme.colorScheme.onSurfaceVariant,
          maxLines = 1,
          overflow = TextOverflow.Ellipsis,
        )

        // Swatches Row
        Row(
          horizontalArrangement = Arrangement.spacedBy(10.dp),
          verticalAlignment = Alignment.CenterVertically,
        ) {
          watch.swatches.forEach { swatch ->
            val isSelected = swatch == selectedSwatch
            Box(
              modifier = Modifier
                .size(28.dp)
                .clip(CircleShape)
                .clickable { onSelectSwatch(swatch) }
                .semantics { contentDescription = "${swatch.label} finish" }
                .padding(3.dp)
                .then(
                  if (isSelected) {
                    Modifier.border(1.5.dp, ChampagneGold, CircleShape)
                  } else {
                    Modifier
                  }
                )
                .padding(2.dp)
                .clip(CircleShape)
                .background(swatch.color)
                .border(0.8.dp, MaterialTheme.colorScheme.outlineVariant, CircleShape),
            )
          }
          Text(
            text = selectedSwatch.label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
          )
        }

        // Price Row
        Row(
          verticalAlignment = Alignment.Bottom,
          horizontalArrangement = Arrangement.spacedBy(10.dp),
          modifier = Modifier.padding(top = 2.dp),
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

        Spacer(modifier = Modifier.height(4.dp))

        Button(
          onClick = onAddToBag,
          shape = RoundedCornerShape(2.dp),
          colors = ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.primary,
            contentColor = MaterialTheme.colorScheme.onPrimary,
          ),
          contentPadding = PaddingValues(vertical = 14.dp),
          modifier = Modifier
            .fillMaxWidth()
            .minimumInteractiveComponentSize()
            .testTag("add_to_bag_${watch.id}"),
        ) {
          Text(
            text = "ADD TO BAG",
            style = MaterialTheme.typography.labelLarge.copy(letterSpacing = 1.6.sp),
          )
        }
      }
    }
  }
}
