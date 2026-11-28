package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.Diamond
import androidx.compose.material.icons.outlined.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.ChronovaCatalog
import com.example.data.GenderFilter
import com.example.data.PaymentMethod
import com.example.data.Testimonial
import com.example.data.WatchCategory
import com.example.ui.ConciergeTopic
import com.example.ui.StoreSection
import com.example.ui.theme.ChampagneGold
import com.example.ui.theme.DarkOutlineVariant
import com.example.ui.theme.DarkSurfaceContainerLow
import com.example.ui.theme.IvoryWhite
import com.example.ui.theme.MatteBlack
import com.example.ui.theme.MonoMediumStyle
import com.example.ui.theme.SilverAccent
import com.example.ui.theme.SuccessGreen

@Composable
fun NewArrivalsSection(
  onInspectSovereignNoir: () -> Unit,
) {
  Box(
    modifier = Modifier
      .fillMaxWidth()
      .padding(horizontal = 16.dp, vertical = 40.dp),
    contentAlignment = Alignment.Center,
  ) {
    Surface(
      shape = RoundedCornerShape(4.dp),
      color = MatteBlack,
      modifier = Modifier
        .widthIn(max = 1200.dp)
        .fillMaxWidth(),
    ) {
      BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
        val wide = maxWidth >= 720.dp
        if (wide) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
          ) {
            NewArrivalsCopy(
              onInspectSovereignNoir = onInspectSovereignNoir,
              modifier = Modifier
                .weight(1.3f)
                .padding(36.dp),
            )
            ChronovaImage(
              imageUrl = ChronovaCatalog.watches[2].imageUrl,
              imageResId = ChronovaCatalog.watches[2].imageResId,
              fallbackResId = ChronovaCatalog.watches[2].fallbackResId,
              contentDescription = "CHRONOVA Exclusive Sovereign Heritage Steel Watch",
              contentScale = ContentScale.Crop,
              modifier = Modifier
                .weight(1f)
                .heightIn(min = 380.dp),
            )
          }
        } else {
          Column(modifier = Modifier.fillMaxWidth()) {
            NewArrivalsCopy(
              onInspectSovereignNoir = onInspectSovereignNoir,
              modifier = Modifier.padding(24.dp),
            )
            ChronovaImage(
              imageUrl = ChronovaCatalog.watches[2].imageUrl,
              imageResId = ChronovaCatalog.watches[2].imageResId,
              fallbackResId = ChronovaCatalog.watches[2].fallbackResId,
              contentDescription = "CHRONOVA Exclusive Sovereign Heritage Steel Watch",
              contentScale = ContentScale.Crop,
              modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 280.dp, max = 360.dp)
                .background(DarkSurfaceContainerLow),
            )
          }
        }
      }
    }
  }
}

@Composable
private fun NewArrivalsCopy(
  onInspectSovereignNoir: () -> Unit,
  modifier: Modifier = Modifier,
) {
  Column(
    modifier = modifier,
    verticalArrangement = Arrangement.spacedBy(16.dp),
  ) {
    Text(
      text = "NEW ARRIVALS • EXCLUSIVE EDITION",
      style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 1.8.sp),
      color = ChampagneGold,
    )
    Text(
      text = "Sovereign Heritage",
      style = MaterialTheme.typography.headlineLarge,
      color = IvoryWhite,
    )
    Text(
      text =
        "Featuring our 2026 automatic exhibition caseback, anti-reflective sapphire glass, and hand-stitched full-grain leather straps. Limited allocation available for Dhaka and nationwide delivery.",
      style = MaterialTheme.typography.bodyLarge,
      color = IvoryWhite.copy(alpha = 0.88f),
    )

    HorizontalDivider(color = DarkOutlineVariant, modifier = Modifier.padding(top = 4.dp))

    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.spacedBy(24.dp),
    ) {
      SpecMetric(value = "40 mm", label = "316L Steel")
      SpecMetric(value = "5 ATM", label = "Waterproof")
      SpecMetric(value = "2 Years", label = "Warranty")
    }

    Button(
      onClick = onInspectSovereignNoir,
      shape = RoundedCornerShape(2.dp),
      colors = ButtonDefaults.buttonColors(
        containerColor = ChampagneGold,
        contentColor = MatteBlack,
      ),
      contentPadding = PaddingValues(horizontal = 24.dp, vertical = 14.dp),
      modifier = Modifier
        .padding(top = 4.dp)
        .minimumInteractiveComponentSize()
        .testTag("inspect_sovereign_noir_button"),
    ) {
      Text(
        text = "INSPECT SOVEREIGN NOIR",
        style = MaterialTheme.typography.labelLarge.copy(
          letterSpacing = 1.5.sp,
          fontWeight = FontWeight.SemiBold,
        ),
      )
    }
  }
}

@Composable
private fun SpecMetric(value: String, label: String) {
  Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
    Text(
      text = value,
      style = MonoMediumStyle,
      color = ChampagneGold,
    )
    Text(
      text = label,
      style = MaterialTheme.typography.labelSmall,
      color = SilverAccent,
    )
  }
}

@Composable
fun BrandStorySection() {
  Surface(
    color = MaterialTheme.colorScheme.surfaceContainerLow,
    modifier = Modifier.fillMaxWidth(),
  ) {
    Column {
      HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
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
          val wide = maxWidth >= 740.dp
          if (wide) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.spacedBy(32.dp),
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Surface(
                shape = RoundedCornerShape(4.dp),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                modifier = Modifier.weight(1f),
              ) {
                ChronovaImage(
                  imageUrl = ChronovaCatalog.CRAFTSMANSHIP_IMAGE_URL,
                  fallbackResId = ChronovaCatalog.watches[1].imageResId,
                  contentDescription = "Master watchmaker assembling a mechanical movement",
                  contentScale = ContentScale.Crop,
                  modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(4f / 3f),
                )
              }
              BrandStoryNarrative(modifier = Modifier.weight(1f))
            }
          } else {
            Column(
              modifier = Modifier.fillMaxWidth(),
              verticalArrangement = Arrangement.spacedBy(24.dp),
            ) {
              Surface(
                shape = RoundedCornerShape(4.dp),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
              ) {
                ChronovaImage(
                  imageUrl = ChronovaCatalog.CRAFTSMANSHIP_IMAGE_URL,
                  fallbackResId = ChronovaCatalog.watches[1].imageResId,
                  contentDescription = "Master watchmaker assembling a mechanical movement",
                  contentScale = ContentScale.Crop,
                  modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(4f / 3f),
                )
              }
              BrandStoryNarrative(modifier = Modifier.fillMaxWidth())
            }
          }
        }
      }
      HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
    }
  }
}

@Composable
private fun BrandStoryNarrative(modifier: Modifier = Modifier) {
  Column(
    modifier = modifier,
    verticalArrangement = Arrangement.spacedBy(16.dp),
  ) {
    Text(
      text = "OUR MAISON",
      style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 1.8.sp),
      color = MaterialTheme.colorScheme.secondary,
    )
    Text(
      text = "Built for Legacy.",
      style = MaterialTheme.typography.headlineLarge,
      color = MaterialTheme.colorScheme.onSurface,
    )
    Text(
      text =
        "CHRONOVA was founded on a quiet conviction: a fine timepiece is more than an instrument—it is your signature. Drawing from Swiss horological discipline and contemporary minimalism, every watch undergoes 72-hour precision testing before arriving in our signature presentation box.",
      style = MaterialTheme.typography.bodyLarge,
      color = MaterialTheme.colorScheme.onSurfaceVariant,
    )

    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(top = 4.dp),
      horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
      MaisonPillarCard(
        icon = Icons.Outlined.Verified,
        title = "100% Authentic",
        subtitle = "Serialized warranty card and certificate of origin with every order.",
        modifier = Modifier.weight(1f),
      )
      MaisonPillarCard(
        icon = Icons.Outlined.Diamond,
        title = "Sapphire & Steel",
        subtitle = "Scratch-resistant crystal and hypoallergenic surgical-grade cases.",
        modifier = Modifier.weight(1f),
      )
    }
  }
}

@Composable
private fun MaisonPillarCard(
  icon: androidx.compose.ui.graphics.vector.ImageVector,
  title: String,
  subtitle: String,
  modifier: Modifier = Modifier,
) {
  Surface(
    modifier = modifier,
    shape = RoundedCornerShape(2.dp),
    color = MaterialTheme.colorScheme.surfaceContainerLowest,
    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
  ) {
    Column(
      modifier = Modifier.padding(14.dp),
      verticalArrangement = Arrangement.spacedBy(6.dp),
    ) {
      Icon(
        imageVector = icon,
        contentDescription = null,
        tint = MaterialTheme.colorScheme.secondary,
        modifier = Modifier.size(22.dp),
      )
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
fun TestimonialsSection() {
  Box(
    modifier = Modifier
      .fillMaxWidth()
      .padding(horizontal = 16.dp, vertical = 40.dp),
    contentAlignment = Alignment.Center,
  ) {
    Column(
      modifier = Modifier
        .widthIn(max = 1200.dp)
        .fillMaxWidth(),
      horizontalAlignment = Alignment.CenterHorizontally,
      verticalArrangement = Arrangement.spacedBy(24.dp),
    ) {
      Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(4.dp),
      ) {
        Text(
          text = "CLIENT VOICES",
          style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 1.8.sp),
          color = MaterialTheme.colorScheme.secondary,
        )
        Text(
          text = "Worn Across Bangladesh",
          style = MaterialTheme.typography.headlineLarge,
          color = MaterialTheme.colorScheme.onSurface,
          textAlign = TextAlign.Center,
        )
      }

      BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
        val wide = maxWidth >= 780.dp
        if (wide) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
          ) {
            ChronovaCatalog.testimonials.forEach { testimonial ->
              TestimonialCard(
                testimonial = testimonial,
                modifier = Modifier.weight(1f),
              )
            }
          }
        } else {
          Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(16.dp),
          ) {
            ChronovaCatalog.testimonials.forEach { testimonial ->
              TestimonialCard(
                testimonial = testimonial,
                modifier = Modifier.fillMaxWidth(),
              )
            }
          }
        }
      }
    }
  }
}

@Composable
private fun TestimonialCard(
  testimonial: Testimonial,
  modifier: Modifier = Modifier,
) {
  Card(
    modifier = modifier,
    shape = RoundedCornerShape(4.dp),
    colors = CardDefaults.cardColors(
      containerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
    ),
    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
  ) {
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(20.dp),
      verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
      Row(horizontalArrangement = Arrangement.spacedBy(2.dp)) {
        repeat(testimonial.stars) {
          Icon(
            imageVector = Icons.Filled.Star,
            contentDescription = null,
            tint = ChampagneGold,
            modifier = Modifier.size(16.dp),
          )
        }
      }

      Text(
        text = testimonial.quote,
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
      )

      HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

      Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
        Text(
          text = testimonial.author,
          style = MaterialTheme.typography.titleMedium,
          color = MaterialTheme.colorScheme.onSurface,
        )
        Text(
          text = testimonial.location,
          style = MaterialTheme.typography.labelSmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
      }
    }
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ConciergeAndNewsletterSection(
  newsletterEmail: String,
  newsletterError: String?,
  newsletterSubscribed: Boolean,
  onEmailChange: (String) -> Unit,
  onSubmitNewsletter: () -> Unit,
) {
  val focusManager = LocalFocusManager.current

  Surface(
    color = MaterialTheme.colorScheme.surfaceContainerLow,
    modifier = Modifier.fillMaxWidth(),
  ) {
    Column {
      HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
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
          val wide = maxWidth >= 740.dp
          val deliveryBlock: @Composable (Modifier) -> Unit = { mod ->
            Column(
              modifier = mod,
              verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
              Text(
                text = "BANGLADESH CONCIERGE",
                style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 1.8.sp),
                color = MaterialTheme.colorScheme.secondary,
              )
              Text(
                text = "Delivery & Payments",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onSurface,
              )
              Text(
                text =
                  "Enjoy 24-hour express courier across Dhaka Metro and 3–5 day insured delivery nationwide. Pay with bKash, Nagad, Visa/Mastercard, or Cash on Delivery—backed by 7-day hassle-free returns.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
              FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.padding(top = 4.dp),
              ) {
                PaymentMethod.entries.forEach { method ->
                  Surface(
                    shape = RoundedCornerShape(2.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerLowest,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                  ) {
                    Text(
                      text = method.label,
                      style = MaterialTheme.typography.labelSmall,
                      color = MaterialTheme.colorScheme.onSurface,
                      modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
                    )
                  }
                }
              }
            }
          }

          val newsletterBlock: @Composable (Modifier) -> Unit = { mod ->
            Surface(
              modifier = mod,
              shape = RoundedCornerShape(4.dp),
              color = MaterialTheme.colorScheme.surfaceContainerLowest,
              border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
            ) {
              Column(
                modifier = Modifier.padding(22.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
              ) {
                Text(
                  text = "Private Collector's List",
                  style = MaterialTheme.typography.titleLarge,
                  color = MaterialTheme.colorScheme.onSurface,
                )
                Text(
                  text =
                    "Receive early access to limited editions and private Dhaka salon previews.",
                  style = MaterialTheme.typography.bodyMedium,
                  color = MaterialTheme.colorScheme.onSurfaceVariant,
                )

                OutlinedTextField(
                  value = newsletterEmail,
                  onValueChange = onEmailChange,
                  placeholder = {
                    Text(
                      text = "Enter your email address",
                      style = MaterialTheme.typography.bodyMedium,
                    )
                  },
                  isError = newsletterError != null,
                  supportingText = newsletterError?.let { err ->
                    {
                      Text(
                        text = err,
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.labelSmall,
                      )
                    }
                  },
                  singleLine = true,
                  keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Email,
                    imeAction = ImeAction.Done,
                  ),
                  keyboardActions = KeyboardActions(
                    onDone = {
                      focusManager.clearFocus()
                      onSubmitNewsletter()
                    }
                  ),
                  shape = RoundedCornerShape(2.dp),
                  colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = ChampagneGold,
                    unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant,
                  ),
                  modifier = Modifier
                    .fillMaxWidth()
                    .testTag("newsletter_email_input"),
                )

                Button(
                  onClick = {
                    focusManager.clearFocus()
                    onSubmitNewsletter()
                  },
                  shape = RoundedCornerShape(2.dp),
                  colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary,
                  ),
                  contentPadding = PaddingValues(vertical = 14.dp),
                  modifier = Modifier
                    .fillMaxWidth()
                    .minimumInteractiveComponentSize()
                    .testTag("newsletter_subscribe_button"),
                ) {
                  Text(
                    text = "SUBSCRIBE",
                    style = MaterialTheme.typography.labelLarge.copy(letterSpacing = 1.6.sp),
                  )
                }

                if (newsletterSubscribed) {
                  Text(
                    text = "Thank you. You are now on the CHRONOVA private list.",
                    style = MaterialTheme.typography.labelSmall,
                    color = SuccessGreen,
                    modifier = Modifier.testTag("newsletter_success_msg"),
                  )
                }
              }
            }
          }

          if (wide) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.spacedBy(28.dp),
              verticalAlignment = Alignment.CenterVertically,
            ) {
              deliveryBlock(Modifier.weight(1f))
              newsletterBlock(Modifier.weight(1f))
            }
          } else {
            Column(
              modifier = Modifier.fillMaxWidth(),
              verticalArrangement = Arrangement.spacedBy(24.dp),
            ) {
              deliveryBlock(Modifier.fillMaxWidth())
              newsletterBlock(Modifier.fillMaxWidth())
            }
          }
        }
      }
    }
  }
}

@Composable
fun ChronovaFooter(
  onFilterGender: (GenderFilter) -> Unit,
  onFilterCategory: (WatchCategory) -> Unit,
  onNavigateSection: (StoreSection) -> Unit,
  onOpenConciergeTopic: (ConciergeTopic) -> Unit,
) {
  Surface(
    color = MatteBlack,
    modifier = Modifier.fillMaxWidth(),
  ) {
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .navigationBarsPadding(),
      horizontalAlignment = Alignment.CenterHorizontally,
    ) {
      HorizontalDivider(color = DarkOutlineVariant)

      Column(
        modifier = Modifier
          .widthIn(max = 1200.dp)
          .fillMaxWidth()
          .padding(horizontal = 20.dp, vertical = 36.dp),
        verticalArrangement = Arrangement.spacedBy(28.dp),
      ) {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
          Text(
            text = "CHRONOVA",
            style = MaterialTheme.typography.titleLarge.copy(
              letterSpacing = 3.sp,
              fontWeight = FontWeight.SemiBold,
            ),
            color = IvoryWhite,
          )
          Text(
            text =
              "Time Is Your Signature. Luxury timepieces curated for collectors in Bangladesh.",
            style = MaterialTheme.typography.bodyMedium,
            color = SilverAccent,
          )
        }

        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(24.dp),
        ) {
          Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(6.dp),
          ) {
            Text(
              text = "COLLECTIONS",
              style = MaterialTheme.typography.labelLarge.copy(letterSpacing = 1.6.sp),
              color = ChampagneGold,
            )
            Spacer(modifier = Modifier.height(2.dp))
            FooterLink("Men's Watches") {
              onFilterGender(GenderFilter.MEN)
              onNavigateSection(StoreSection.COLLECTIONS)
            }
            FooterLink("Women's Watches") {
              onFilterGender(GenderFilter.WOMEN)
              onNavigateSection(StoreSection.COLLECTIONS)
            }
            FooterLink("New Arrivals") {
              onNavigateSection(StoreSection.NEW_ARRIVALS)
            }
            FooterLink("Chronographs") {
              onFilterCategory(WatchCategory.CHRONOGRAPH)
              onNavigateSection(StoreSection.COLLECTIONS)
            }
          }

          Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(6.dp),
          ) {
            Text(
              text = "CLIENT CARE",
              style = MaterialTheme.typography.labelLarge.copy(letterSpacing = 1.6.sp),
              color = ChampagneGold,
            )
            Spacer(modifier = Modifier.height(2.dp))
            FooterLink("Track Your Order") {
              onOpenConciergeTopic(ConciergeTopic.TRACK_ORDER)
            }
            FooterLink("2-Year Official Warranty") {
              onOpenConciergeTopic(ConciergeTopic.WARRANTY)
            }
            FooterLink("7-Day Return & Refund Policy") {
              onOpenConciergeTopic(ConciergeTopic.RETURNS)
            }
            FooterLink("Dhaka & Nationwide Delivery") {
              onOpenConciergeTopic(ConciergeTopic.DELIVERY)
            }
          }
        }

        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
          Text(
            text = "DHAKA FLAGSHIP & CONCIERGE",
            style = MaterialTheme.typography.labelLarge.copy(letterSpacing = 1.6.sp),
            color = ChampagneGold,
          )
          Spacer(modifier = Modifier.height(2.dp))
          Text(
            text = "Gulshan Avenue, Dhaka 1212, Bangladesh",
            style = MaterialTheme.typography.bodyMedium,
            color = SilverAccent,
          )
          Text(
            text = ChronovaCatalog.CONCIERGE_PHONE,
            style = MonoMediumStyle,
            color = IvoryWhite,
          )
          Text(
            text = ChronovaCatalog.CONCIERGE_EMAIL,
            style = MaterialTheme.typography.bodyMedium,
            color = SilverAccent,
          )
        }
      }

      HorizontalDivider(color = DarkOutlineVariant)

      // Leave extra bottom padding for the floating WhatsApp Concierge FAB
      Box(
        modifier = Modifier
          .fillMaxWidth()
          .padding(start = 20.dp, end = 20.dp, top = 20.dp, bottom = 84.dp),
        contentAlignment = Alignment.Center,
      ) {
        Text(
          text = "© 2026 CHRONOVA Horology Bangladesh. All rights reserved.",
          style = MaterialTheme.typography.labelSmall,
          color = SilverAccent,
          textAlign = TextAlign.Center,
        )
      }
    }
  }
}

@Composable
private fun FooterLink(
  label: String,
  onClick: () -> Unit,
) {
  Text(
    text = label,
    style = MaterialTheme.typography.bodyMedium,
    color = SilverAccent,
    modifier = Modifier
      .fillMaxWidth()
      .clickable(onClick = onClick)
      .padding(vertical = 6.dp),
  )
}
