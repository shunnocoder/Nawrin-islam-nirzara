package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.Sort
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.LocalShipping
import androidx.compose.material.icons.outlined.Menu
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.ShoppingBag
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.VerticalDivider
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.GenderFilter
import com.example.data.SortOption
import com.example.data.TopCollectionFilter
import com.example.ui.ConciergeTopic
import com.example.ui.StoreSection
import com.example.ui.theme.ChampagneGold
import com.example.ui.theme.IvoryWhite
import com.example.ui.theme.MatteBlack

@Composable
fun ChronovaTopBar(
  wishlistCount: Int,
  cartCount: Int,
  isSearchVisible: Boolean,
  searchQuery: String,
  activeTopFilter: TopCollectionFilter,
  sortOption: SortOption,
  onSelectTopFilter: (TopCollectionFilter) -> Unit,
  onSelectSort: (SortOption) -> Unit,
  onMenuClick: () -> Unit,
  onLogoClick: () -> Unit,
  onSearchToggle: () -> Unit,
  onSearchQueryChange: (String) -> Unit,
  onSearchClose: () -> Unit,
  onWishlistClick: () -> Unit,
  onCartClick: () -> Unit,
  onOrdersClick: () -> Unit,
) {
  val focusManager = LocalFocusManager.current

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .background(MatteBlack)
      .statusBarsPadding()
  ) {
    // Top Announcement Bar
    Box(
      modifier = Modifier
        .fillMaxWidth()
        .background(MatteBlack)
        .padding(horizontal = 16.dp, vertical = 7.dp),
      contentAlignment = Alignment.Center,
    ) {
      Text(
        text = stringResource(R.string.announcement_bar).uppercase(),
        style = MaterialTheme.typography.labelSmall.copy(
          letterSpacing = 1.1.sp,
          fontSize = 10.sp,
          lineHeight = 14.sp,
        ),
        color = IvoryWhite,
        textAlign = TextAlign.Center,
        maxLines = 2,
        overflow = TextOverflow.Ellipsis,
      )
    }

    // Sticky Primary Navigation Header
    Surface(
      color = MaterialTheme.colorScheme.surfaceContainerLowest,
      modifier = Modifier.fillMaxWidth(),
    ) {
      Column {
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp, vertical = 10.dp),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.SpaceBetween,
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.weight(1f),
          ) {
            IconButton(
              onClick = onMenuClick,
              modifier = Modifier
                .minimumInteractiveComponentSize()
                .testTag("mobile_menu_button"),
            ) {
              Icon(
                imageVector = Icons.Outlined.Menu,
                contentDescription = stringResource(R.string.cd_open_menu),
                tint = MaterialTheme.colorScheme.onSurface,
              )
            }

            Column(
              modifier = Modifier
                .clickable(onClick = onLogoClick)
                .padding(horizontal = 4.dp, vertical = 4.dp)
                .testTag("brand_logo_button"),
            ) {
              Text(
                text = stringResource(R.string.app_name),
                style = MaterialTheme.typography.titleLarge.copy(
                  letterSpacing = 2.8.sp,
                  fontWeight = FontWeight.SemiBold,
                ),
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
              )
              Text(
                text = stringResource(R.string.brand_tagline),
                style = MaterialTheme.typography.labelSmall.copy(
                  letterSpacing = 1.2.sp,
                  fontSize = 10.sp,
                ),
                color = MaterialTheme.colorScheme.secondary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
              )
            }
          }

          // Utility Icons
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(2.dp),
          ) {
            IconButton(
              onClick = onSearchToggle,
              modifier = Modifier
                .minimumInteractiveComponentSize()
                .testTag("search_toggle_button"),
            ) {
              Icon(
                imageVector = Icons.Outlined.Search,
                contentDescription = stringResource(R.string.cd_search_timepieces),
                tint = MaterialTheme.colorScheme.onSurface,
              )
            }

            IconButton(
              onClick = onOrdersClick,
              modifier = Modifier
                .minimumInteractiveComponentSize()
                .testTag("account_orders_button"),
            ) {
              Icon(
                imageVector = Icons.Outlined.Person,
                contentDescription = "Orders and client care",
                tint = MaterialTheme.colorScheme.onSurface,
              )
            }

            Box(contentAlignment = Alignment.Center) {
              IconButton(
                onClick = onWishlistClick,
                modifier = Modifier
                  .minimumInteractiveComponentSize()
                  .testTag("wishlist_button"),
              ) {
                Icon(
                  imageVector = if (wishlistCount > 0) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                  contentDescription = stringResource(R.string.cd_wishlist),
                  tint = if (wishlistCount > 0) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurface,
                )
              }
              if (wishlistCount > 0) {
                BadgeCounter(
                  count = wishlistCount,
                  containerColor = ChampagneGold,
                  contentColor = MatteBlack,
                  modifier = Modifier
                    .align(Alignment.TopEnd)
                    .offset(x = (-4).dp, y = 4.dp),
                )
              }
            }

            Box(contentAlignment = Alignment.Center) {
              IconButton(
                onClick = onCartClick,
                modifier = Modifier
                  .minimumInteractiveComponentSize()
                  .testTag("cart_open_button"),
              ) {
                Icon(
                  imageVector = Icons.Outlined.ShoppingBag,
                  contentDescription = stringResource(R.string.cd_shopping_bag),
                  tint = MaterialTheme.colorScheme.onSurface,
                )
              }
              if (cartCount > 0) {
                BadgeCounter(
                  count = cartCount,
                  containerColor = MaterialTheme.colorScheme.primary,
                  contentColor = MaterialTheme.colorScheme.onPrimary,
                  modifier = Modifier
                    .align(Alignment.TopEnd)
                    .offset(x = (-4).dp, y = 4.dp),
                )
              }
            }
          }
        }

        // Expandable Smart Search Bar
        AnimatedVisibility(
          visible = isSearchVisible,
          enter = expandVertically() + fadeIn(),
          exit = shrinkVertically() + fadeOut(),
        ) {
          Column(
            modifier = Modifier
              .fillMaxWidth()
              .background(MaterialTheme.colorScheme.surfaceContainerLow)
          ) {
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
            Row(
              modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(8.dp),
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
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                  )
                },
                trailingIcon = {
                  if (searchQuery.isNotEmpty()) {
                    IconButton(onClick = { onSearchQueryChange("") }) {
                      Icon(
                        imageVector = Icons.Outlined.Close,
                        contentDescription = "Clear search",
                      )
                    }
                  }
                },
                singleLine = true,
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                keyboardActions = KeyboardActions(onSearch = { focusManager.clearFocus() }),
                shape = RoundedCornerShape(2.dp),
                colors = OutlinedTextFieldDefaults.colors(
                  focusedContainerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
                  unfocusedContainerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
                  focusedBorderColor = ChampagneGold,
                  unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant,
                ),
                modifier = Modifier
                  .weight(1f)
                  .testTag("smart_search_input"),
              )

              TextButton(
                onClick = {
                  focusManager.clearFocus()
                  onSearchClose()
                },
                modifier = Modifier
                  .minimumInteractiveComponentSize()
                  .testTag("search_close_button"),
              ) {
                Text(
                  text = "CLOSE",
                  style = MaterialTheme.typography.labelLarge,
                  color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
              }
            }
          }
        }

        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

        // Horizontal Category Filter Chips + Sorting Menu pinned at top of screen
        TopCategoryFilterChipsBar(
          activeTopFilter = activeTopFilter,
          sortOption = sortOption,
          onSelectTopFilter = onSelectTopFilter,
          onSelectSort = onSelectSort,
        )

        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
      }
    }
  }
}

@Composable
fun TopCategoryFilterChipsBar(
  activeTopFilter: TopCollectionFilter,
  sortOption: SortOption,
  onSelectTopFilter: (TopCollectionFilter) -> Unit,
  onSelectSort: (SortOption) -> Unit,
) {
  var sortMenuExpanded by remember { mutableStateOf(false) }

  Row(
    modifier = Modifier
      .fillMaxWidth()
      .background(MaterialTheme.colorScheme.surfaceContainerLow),
    verticalAlignment = Alignment.CenterVertically,
  ) {
    LazyRow(
      modifier = Modifier
        .weight(1f)
        .testTag("top_filter_chips_row"),
      contentPadding = PaddingValues(start = 16.dp, top = 8.dp, end = 8.dp, bottom = 8.dp),
      horizontalArrangement = Arrangement.spacedBy(8.dp),
      verticalAlignment = Alignment.CenterVertically,
    ) {
      items(
        items = TopCollectionFilter.entries,
        key = { it.name },
      ) { filter ->
        val selected = activeTopFilter == filter
        FilterChip(
          selected = selected,
          onClick = { onSelectTopFilter(filter) },
          label = {
            Text(
              text = filter.label,
              style = MaterialTheme.typography.labelLarge.copy(
                letterSpacing = 0.4.sp,
                fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Medium,
              ),
            )
          },
          leadingIcon = when {
            selected -> {
              {
                Icon(
                  imageVector = Icons.Filled.Check,
                  contentDescription = null,
                  tint = ChampagneGold,
                  modifier = Modifier.size(16.dp),
                )
              }
            }
            filter == TopCollectionFilter.LIMITED_EDITION -> {
              {
                Icon(
                  imageVector = Icons.Outlined.AutoAwesome,
                  contentDescription = null,
                  tint = MaterialTheme.colorScheme.secondary,
                  modifier = Modifier.size(16.dp),
                )
              }
            }
            else -> null
          },
          shape = CircleShape,
          colors = FilterChipDefaults.filterChipColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
            labelColor = MaterialTheme.colorScheme.onSurfaceVariant,
            selectedContainerColor = MaterialTheme.colorScheme.primary,
            selectedLabelColor = MaterialTheme.colorScheme.onPrimary,
            selectedLeadingIconColor = ChampagneGold,
          ),
          border = FilterChipDefaults.filterChipBorder(
            enabled = true,
            selected = selected,
            borderColor = MaterialTheme.colorScheme.outlineVariant,
            selectedBorderColor = ChampagneGold,
            borderWidth = 1.dp,
            selectedBorderWidth = 1.dp,
          ),
          modifier = Modifier
            .minimumInteractiveComponentSize()
            .testTag("top_filter_chip_${filter.name.lowercase()}"),
        )
      }
    }

    VerticalDivider(
      modifier = Modifier.height(28.dp),
      color = MaterialTheme.colorScheme.outlineVariant,
    )

    Box(modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp)) {
      val isCustomSort = sortOption != SortOption.FEATURED
      Surface(
        onClick = { sortMenuExpanded = true },
        shape = CircleShape,
        color =
          if (isCustomSort) MaterialTheme.colorScheme.primary
          else MaterialTheme.colorScheme.surfaceContainerLowest,
        border = BorderStroke(
          1.dp,
          if (isCustomSort) ChampagneGold else MaterialTheme.colorScheme.outlineVariant,
        ),
        modifier = Modifier
          .minimumInteractiveComponentSize()
          .testTag("top_sort_menu_button"),
      ) {
        Row(
          modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(5.dp),
        ) {
          Icon(
            imageVector = Icons.AutoMirrored.Outlined.Sort,
            contentDescription = "Sort watches",
            tint =
              if (isCustomSort) ChampagneGold
              else MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.size(16.dp),
          )
          Text(
            text = if (isCustomSort) sortOption.shortLabel else "Sort",
            style = MaterialTheme.typography.labelLarge,
            color =
              if (isCustomSort) MaterialTheme.colorScheme.onPrimary
              else MaterialTheme.colorScheme.onSurface,
            maxLines = 1,
          )
        }
      }

      DropdownMenu(
        expanded = sortMenuExpanded,
        onDismissRequest = { sortMenuExpanded = false },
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
              sortMenuExpanded = false
            },
            modifier = Modifier.testTag("top_sort_option_${option.name.lowercase()}"),
          )
        }
      }
    }
  }
}

@Composable
private fun BadgeCounter(
  count: Int,
  containerColor: androidx.compose.ui.graphics.Color,
  contentColor: androidx.compose.ui.graphics.Color,
  modifier: Modifier = Modifier,
) {
  Box(
    modifier = modifier
      .size(18.dp)
      .clip(CircleShape)
      .background(containerColor),
    contentAlignment = Alignment.Center,
  ) {
    Text(
      text = count.toString(),
      style = MaterialTheme.typography.labelSmall.copy(
        fontSize = 10.sp,
        lineHeight = 12.sp,
        fontFeatureSettings = "tnum",
      ),
      color = contentColor,
    )
  }
}

@Composable
fun ChronovaDrawerContent(
  activeGender: GenderFilter,
  onNavigateSection: (StoreSection) -> Unit,
  onSelectGender: (GenderFilter) -> Unit,
  onOpenConciergeTopic: (ConciergeTopic) -> Unit,
  onCloseDrawer: () -> Unit,
) {
  ModalDrawerSheet(
    drawerContainerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
    drawerContentColor = MaterialTheme.colorScheme.onSurface,
    modifier = Modifier.width(300.dp),
  ) {
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 20.dp, vertical = 24.dp),
    ) {
      Text(
        text = "CHRONOVA",
        style = MaterialTheme.typography.titleLarge.copy(
          letterSpacing = 3.sp,
          fontWeight = FontWeight.SemiBold,
        ),
        color = MaterialTheme.colorScheme.onSurface,
      )
      Spacer(modifier = Modifier.height(4.dp))
      Text(
        text = "Time Is Your Signature",
        style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 1.4.sp),
        color = MaterialTheme.colorScheme.secondary,
      )
    }
    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
    Spacer(modifier = Modifier.height(12.dp))

    val itemColors = NavigationDrawerItemDefaults.colors(
      selectedContainerColor = MaterialTheme.colorScheme.secondaryContainer,
      selectedTextColor = MaterialTheme.colorScheme.onSecondaryContainer,
      unselectedContainerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
      unselectedTextColor = MaterialTheme.colorScheme.onSurface,
    )

    DrawerNavRow(
      label = "HOME",
      selected = false,
      colors = itemColors,
      testTag = "drawer_home",
      onClick = {
        onCloseDrawer()
        onNavigateSection(StoreSection.TOP)
      },
    )
    DrawerNavRow(
      label = "MEN'S COLLECTION",
      selected = activeGender == GenderFilter.MEN,
      colors = itemColors,
      testTag = "drawer_men",
      onClick = {
        onCloseDrawer()
        onSelectGender(GenderFilter.MEN)
        onNavigateSection(StoreSection.COLLECTIONS)
      },
    )
    DrawerNavRow(
      label = "WOMEN'S COLLECTION",
      selected = activeGender == GenderFilter.WOMEN,
      colors = itemColors,
      testTag = "drawer_women",
      onClick = {
        onCloseDrawer()
        onSelectGender(GenderFilter.WOMEN)
        onNavigateSection(StoreSection.COLLECTIONS)
      },
    )
    DrawerNavRow(
      label = "ALL COLLECTIONS",
      selected = activeGender == GenderFilter.ALL,
      colors = itemColors,
      testTag = "drawer_all",
      onClick = {
        onCloseDrawer()
        onSelectGender(GenderFilter.ALL)
        onNavigateSection(StoreSection.COLLECTIONS)
      },
    )
    DrawerNavRow(
      label = "NEW ARRIVALS",
      selected = false,
      colors = itemColors,
      testTag = "drawer_new_arrivals",
      onClick = {
        onCloseDrawer()
        onNavigateSection(StoreSection.NEW_ARRIVALS)
      },
    )
    DrawerNavRow(
      label = "ABOUT US",
      selected = false,
      colors = itemColors,
      testTag = "drawer_about",
      onClick = {
        onCloseDrawer()
        onNavigateSection(StoreSection.ABOUT)
      },
    )
    DrawerNavRow(
      label = "CONTACT & CONCIERGE",
      selected = false,
      colors = itemColors,
      testTag = "drawer_contact",
      onClick = {
        onCloseDrawer()
        onNavigateSection(StoreSection.CONTACT)
      },
    )

    Spacer(modifier = Modifier.height(16.dp))
    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
    Spacer(modifier = Modifier.height(16.dp))

    Surface(
      modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 16.dp)
        .clickable {
          onCloseDrawer()
          onOpenConciergeTopic(ConciergeTopic.TRACK_ORDER)
        }
        .testTag("drawer_track_order"),
      shape = RoundedCornerShape(4.dp),
      color = MaterialTheme.colorScheme.surfaceContainerLow,
      border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
    ) {
      Row(
        modifier = Modifier.padding(14.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
      ) {
        Icon(
          imageVector = Icons.Outlined.LocalShipping,
          contentDescription = null,
          tint = MaterialTheme.colorScheme.secondary,
        )
        Column {
          Text(
            text = "Track Your Order",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface,
          )
          Text(
            text = "Dhaka 24H Express & Courier",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
        }
      }
    }
  }
}

@Composable
private fun DrawerNavRow(
  label: String,
  selected: Boolean,
  colors: androidx.compose.material3.NavigationDrawerItemColors,
  testTag: String,
  onClick: () -> Unit,
) {
  NavigationDrawerItem(
    label = {
      Text(
        text = label,
        style = MaterialTheme.typography.labelLarge.copy(letterSpacing = 1.3.sp),
      )
    },
    selected = selected,
    onClick = onClick,
    colors = colors,
    shape = RoundedCornerShape(4.dp),
    modifier = Modifier
      .padding(horizontal = 12.dp, vertical = 2.dp)
      .testTag(testTag),
  )
}
