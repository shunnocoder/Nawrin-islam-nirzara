package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.Remove
import androidx.compose.material.icons.outlined.ShoppingBag
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.CartItem
import com.example.data.OrderRecord
import com.example.data.PaymentMethod
import com.example.data.formatBdt
import com.example.ui.theme.ChampagneGold
import com.example.ui.theme.MonoMediumStyle
import com.example.ui.theme.SuccessGreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ShoppingBagSheet(
  cartItems: List<CartItem>,
  subtotalBdt: Int,
  onUpdateQuantity: (CartItem, Int) -> Unit,
  onRemoveItem: (CartItem) -> Unit,
  onProceedToCheckout: () -> Unit,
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
        .navigationBarsPadding(),
    ) {
      Row(
        modifier = Modifier
          .fillMaxWidth()
          .padding(horizontal = 20.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
      ) {
        Text(
          text = "Your Shopping Bag",
          style = MaterialTheme.typography.titleLarge,
          color = MaterialTheme.colorScheme.onSurface,
        )
        IconButton(
          onClick = onDismiss,
          modifier = Modifier
            .minimumInteractiveComponentSize()
            .testTag("cart_close_button"),
        ) {
          Icon(
            imageVector = Icons.Outlined.Close,
            contentDescription = "Close bag",
          )
        }
      }
      HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

      if (cartItems.isEmpty()) {
        Column(
          modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp, vertical = 48.dp),
          horizontalAlignment = Alignment.CenterHorizontally,
          verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
          Icon(
            imageVector = Icons.Outlined.ShoppingBag,
            contentDescription = null,
            tint = ChampagneGold,
            modifier = Modifier.size(36.dp),
          )
          Text(
            text = "Your shopping bag is currently empty.",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
          )
        }
      } else {
        LazyColumn(
          modifier = Modifier.weight(1f, fill = false),
          contentPadding = PaddingValues(20.dp),
          verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
          items(
            items = cartItems,
            key = { "${it.watch.id}_${it.selectedSwatch.name}" },
          ) { item ->
            CartItemRow(
              item = item,
              onDecrement = { onUpdateQuantity(item, -1) },
              onIncrement = { onUpdateQuantity(item, 1) },
              onRemove = { onRemoveItem(item) },
            )
          }
        }
      }

      Surface(
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        modifier = Modifier.fillMaxWidth(),
      ) {
        Column(
          modifier = Modifier
            .fillMaxWidth()
            .padding(20.dp),
          verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
          HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Text(
              text = "Subtotal (BDT)",
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Text(
              text = formatBdt(subtotalBdt),
              style = MaterialTheme.typography.titleMedium.copy(fontFeatureSettings = "tnum"),
              color = MaterialTheme.colorScheme.onSurface,
              modifier = Modifier.testTag("cart_subtotal_text"),
            )
          }

          Text(
            text = "Payable via bKash, Nagad, Cards, or Cash on Delivery.",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )

          Button(
            onClick = onProceedToCheckout,
            enabled = cartItems.isNotEmpty(),
            shape = RoundedCornerShape(2.dp),
            colors = ButtonDefaults.buttonColors(
              containerColor = MaterialTheme.colorScheme.primary,
              contentColor = MaterialTheme.colorScheme.onPrimary,
            ),
            contentPadding = PaddingValues(vertical = 15.dp),
            modifier = Modifier
              .fillMaxWidth()
              .minimumInteractiveComponentSize()
              .testTag("proceed_to_checkout_button"),
          ) {
            Text(
              text = "PROCEED TO CHECKOUT",
              style = MaterialTheme.typography.labelLarge.copy(letterSpacing = 1.6.sp),
            )
          }
        }
      }
    }
  }
}

@Composable
private fun CartItemRow(
  item: CartItem,
  onDecrement: () -> Unit,
  onIncrement: () -> Unit,
  onRemove: () -> Unit,
) {
  Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.spacedBy(14.dp),
    ) {
      ChronovaImage(
        imageUrl = item.watch.imageUrl,
        imageResId = item.watch.imageResId,
        fallbackResId = item.watch.fallbackResId,
        contentDescription = item.watch.name,
        modifier = Modifier
          .size(width = 78.dp, height = 96.dp)
          .clip(RoundedCornerShape(2.dp)),
      )

      Column(
        modifier = Modifier.weight(1f),
        verticalArrangement = Arrangement.spacedBy(4.dp),
      ) {
        Text(
          text = item.watch.name,
          style = MaterialTheme.typography.titleMedium,
          color = MaterialTheme.colorScheme.onSurface,
        )
        Text(
          text = "${item.watch.strap} • ${item.selectedSwatch.label}",
          style = MaterialTheme.typography.labelSmall,
          color = MaterialTheme.colorScheme.secondary,
        )
        Text(
          text = "${formatBdt(item.watch.priceBdt)} × ${item.quantity}",
          style = MaterialTheme.typography.bodyMedium.copy(fontFeatureSettings = "tnum"),
          color = MaterialTheme.colorScheme.onSurface,
        )

        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Row(verticalAlignment = Alignment.CenterVertically) {
            Surface(
              onClick = onDecrement,
              shape = RoundedCornerShape(2.dp),
              border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
              color = MaterialTheme.colorScheme.surfaceContainerLow,
              modifier = Modifier.size(36.dp),
            ) {
              Box(contentAlignment = Alignment.Center) {
                Icon(
                  imageVector = Icons.Outlined.Remove,
                  contentDescription = "Decrease quantity",
                  modifier = Modifier.size(16.dp),
                )
              }
            }
            Text(
              text = item.quantity.toString(),
              style = MonoMediumStyle,
              modifier = Modifier.padding(horizontal = 12.dp),
            )
            Surface(
              onClick = onIncrement,
              shape = RoundedCornerShape(2.dp),
              border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
              color = MaterialTheme.colorScheme.surfaceContainerLow,
              modifier = Modifier.size(36.dp),
            ) {
              Box(contentAlignment = Alignment.Center) {
                Icon(
                  imageVector = Icons.Outlined.Add,
                  contentDescription = "Increase quantity",
                  modifier = Modifier.size(16.dp),
                )
              }
            }
          }

          TextButton(
            onClick = onRemove,
            modifier = Modifier
              .minimumInteractiveComponentSize()
              .testTag("remove_cart_item_${item.watch.id}"),
          ) {
            Text(
              text = "REMOVE",
              style = MaterialTheme.typography.labelSmall,
              color = MaterialTheme.colorScheme.error,
            )
          }
        }
      }
    }
    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
  }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CheckoutSheet(
  cartItems: List<CartItem>,
  subtotalBdt: Int,
  confirmation: OrderRecord?,
  onConfirmOrder: (
    name: String,
    phone: String,
    zone: String,
    address: String,
    payment: PaymentMethod,
  ) -> Unit,
  onDismiss: () -> Unit,
) {
  val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
  var name by remember { mutableStateOf("") }
  var phone by remember { mutableStateOf("") }
  var address by remember { mutableStateOf("") }
  var deliveryZone by remember { mutableStateOf("Dhaka Metro (24H Free Express)") }
  var paymentMethod by remember { mutableStateOf(PaymentMethod.BKASH) }
  var formError by remember { mutableStateOf<String?>(null) }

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
        .padding(bottom = 28.dp),
      verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Text(
          text = if (confirmation == null) "Secure Checkout" else "Order Confirmed",
          style = MaterialTheme.typography.headlineMedium,
          color = MaterialTheme.colorScheme.onSurface,
        )
        IconButton(
          onClick = onDismiss,
          modifier = Modifier.minimumInteractiveComponentSize(),
        ) {
          Icon(
            imageVector = Icons.Outlined.Close,
            contentDescription = "Close checkout",
          )
        }
      }
      HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

      if (confirmation != null) {
        Surface(
          shape = RoundedCornerShape(4.dp),
          color = MaterialTheme.colorScheme.surfaceContainerLow,
          border = BorderStroke(1.dp, ChampagneGold),
          modifier = Modifier
            .fillMaxWidth()
            .testTag("order_confirmation_card"),
        ) {
          Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
          ) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
              Icon(
                imageVector = Icons.Outlined.CheckCircle,
                contentDescription = null,
                tint = SuccessGreen,
                modifier = Modifier.size(26.dp),
              )
              Text(
                text = "Thank you, ${confirmation.customerName}",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurface,
              )
            }
            Text(
              text = "Order Reference: ${confirmation.orderId}",
              style = MonoMediumStyle,
              color = MaterialTheme.colorScheme.secondary,
            )
            Text(
              text = confirmation.itemsSummary,
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onSurface,
            )
            Text(
              text =
                "Delivery: ${confirmation.deliveryZone}\nAddress: ${confirmation.address}\nPayment: ${confirmation.paymentMethod.label}",
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
            ) {
              Text(
                text = "Total Payable",
                style = MaterialTheme.typography.titleMedium,
              )
              Text(
                text = formatBdt(confirmation.totalBdt),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.secondary,
              )
            }
          }
        }

        Button(
          onClick = onDismiss,
          shape = RoundedCornerShape(2.dp),
          colors = ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.primary,
            contentColor = MaterialTheme.colorScheme.onPrimary,
          ),
          contentPadding = PaddingValues(vertical = 15.dp),
          modifier = Modifier
            .fillMaxWidth()
            .minimumInteractiveComponentSize(),
        ) {
          Text(
            text = "CONTINUE BROWSING",
            style = MaterialTheme.typography.labelLarge.copy(letterSpacing = 1.6.sp),
          )
        }
      } else {
        Text(
          text = "DELIVERY DETAILS",
          style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 1.6.sp),
          color = MaterialTheme.colorScheme.secondary,
        )

        val fieldColors = OutlinedTextFieldDefaults.colors(
          focusedBorderColor = ChampagneGold,
          unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant,
        )

        OutlinedTextField(
          value = name,
          onValueChange = {
            name = it
            formError = null
          },
          label = { Text("Full Name") },
          singleLine = true,
          colors = fieldColors,
          shape = RoundedCornerShape(2.dp),
          modifier = Modifier
            .fillMaxWidth()
            .testTag("checkout_name_input"),
        )

        OutlinedTextField(
          value = phone,
          onValueChange = {
            phone = it
            formError = null
          },
          label = { Text("Mobile Number (+880...)") },
          singleLine = true,
          keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
          colors = fieldColors,
          shape = RoundedCornerShape(2.dp),
          modifier = Modifier
            .fillMaxWidth()
            .testTag("checkout_phone_input"),
        )

        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
          listOf(
            "Dhaka Metro (24H Free Express)",
            "Nationwide (3–5 Days Insured)",
          ).forEach { zone ->
            val selected = deliveryZone == zone
            Surface(
              onClick = { deliveryZone = zone },
              shape = RoundedCornerShape(2.dp),
              color =
                if (selected) MaterialTheme.colorScheme.secondaryContainer
                else MaterialTheme.colorScheme.surfaceContainerLow,
              border = BorderStroke(
                1.dp,
                if (selected) ChampagneGold else MaterialTheme.colorScheme.outlineVariant,
              ),
              modifier = Modifier.weight(1f),
            ) {
              Text(
                text = zone,
                style = MaterialTheme.typography.labelSmall,
                color =
                  if (selected) MaterialTheme.colorScheme.onSecondaryContainer
                  else MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(12.dp),
              )
            }
          }
        }

        OutlinedTextField(
          value = address,
          onValueChange = {
            address = it
            formError = null
          },
          label = { Text("Delivery Address (House, Road, Area)") },
          minLines = 2,
          maxLines = 3,
          colors = fieldColors,
          shape = RoundedCornerShape(2.dp),
          modifier = Modifier
            .fillMaxWidth()
            .testTag("checkout_address_input"),
        )

        Spacer(modifier = Modifier.height(2.dp))
        Text(
          text = "PAYMENT METHOD",
          style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 1.6.sp),
          color = MaterialTheme.colorScheme.secondary,
        )

        PaymentMethod.entries.forEach { method ->
          val selected = paymentMethod == method
          Surface(
            shape = RoundedCornerShape(2.dp),
            color = MaterialTheme.colorScheme.surfaceContainerLow,
            border = BorderStroke(
              1.dp,
              if (selected) ChampagneGold else MaterialTheme.colorScheme.outlineVariant,
            ),
            modifier = Modifier
              .fillMaxWidth()
              .clickable { paymentMethod = method },
          ) {
            Row(
              modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
              verticalAlignment = Alignment.CenterVertically,
            ) {
              RadioButton(
                selected = selected,
                onClick = { paymentMethod = method },
                colors = RadioButtonDefaults.colors(selectedColor = ChampagneGold),
              )
              Column {
                Text(
                  text = method.label,
                  style = MaterialTheme.typography.titleMedium,
                )
                Text(
                  text = method.subtitle,
                  style = MaterialTheme.typography.labelSmall,
                  color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
              }
            }
          }
        }

        formError?.let { err ->
          Text(
            text = err,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.error,
          )
        }

        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
        ) {
          Text(
            text = "${cartItems.sumOf { it.quantity }} Timepiece(s)",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
          Text(
            text = formatBdt(subtotalBdt),
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface,
          )
        }

        Button(
          onClick = {
            when {
              name.isBlank() -> formError = "Please enter your full name."
              phone.trim().length < 7 -> formError = "Please enter a valid contact number."
              address.isBlank() -> formError = "Please enter your delivery address."
              else -> onConfirmOrder(name, phone, deliveryZone, address, paymentMethod)
            }
          },
          shape = RoundedCornerShape(2.dp),
          colors = ButtonDefaults.buttonColors(
            containerColor = ChampagneGold,
            contentColor = MaterialTheme.colorScheme.onPrimary,
          ),
          contentPadding = PaddingValues(vertical = 15.dp),
          modifier = Modifier
            .fillMaxWidth()
            .minimumInteractiveComponentSize()
            .testTag("confirm_order_button"),
        ) {
          Text(
            text = "CONFIRM ORDER • ${formatBdt(subtotalBdt)}",
            style = MaterialTheme.typography.labelLarge.copy(letterSpacing = 1.4.sp),
          )
        }
      }
    }
  }
}
