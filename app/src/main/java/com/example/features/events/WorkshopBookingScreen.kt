package com.example.features.events

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.Remove
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.models.GoaWorkshop
import com.example.models.WorkshopBooking
import com.example.ui.theme.VivaGoaTheme

@Composable
fun WorkshopBookingScreen(
  workshop: GoaWorkshop,
  defaultName: String,
  defaultPhone: String,
  onBack: () -> Unit,
  onConfirmBooking: (name: String, phone: String, seats: Int) -> WorkshopBooking?,
  modifier: Modifier = Modifier,
) {
  BackHandler(onBack = onBack)

  val extended = VivaGoaTheme.extendedColors
  var name by remember(defaultName) { mutableStateOf(defaultName) }
  var phone by remember(defaultPhone) { mutableStateOf(defaultPhone) }
  var seats by remember { mutableIntStateOf(1) }
  var validationError by remember { mutableStateOf<String?>(null) }
  var completedBooking by remember { mutableStateOf<WorkshopBooking?>(null) }

  val errorName = stringResource(R.string.workshop_booking_error_name)
  val errorPhone = stringResource(R.string.workshop_booking_error_phone)

  Box(
    modifier = modifier.fillMaxSize().background(MaterialTheme.colorScheme.background),
    contentAlignment = Alignment.TopCenter,
  ) {
    Column(
      modifier =
        Modifier.widthIn(max = 600.dp)
          .fillMaxSize()
          .verticalScroll(rememberScrollState())
          .padding(16.dp),
      verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
      val booking = completedBooking
      if (booking != null) {
        BookingSuccessView(
          booking = booking,
          onDone = onBack,
        )
      } else {
        // Workshop Summary Header Card
        Surface(
          modifier = Modifier.fillMaxWidth(),
          shape = MaterialTheme.shapes.medium,
          color = MaterialTheme.colorScheme.surface,
          border = BorderStroke(0.75.dp, extended.subtleBorder),
        ) {
          Row(
            modifier = Modifier.padding(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Image(
              painter = painterResource(workshop.imageDrawable),
              contentDescription = workshop.title,
              contentScale = ContentScale.Crop,
              modifier = Modifier.size(84.dp).clip(RoundedCornerShape(12.dp)),
            )
            Column(
              modifier = Modifier.weight(1f),
              verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
              Text(
                text = workshop.title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface,
              )
              Text(
                text = stringResource(R.string.workshop_host_prefix, workshop.host),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
              Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp),
              ) {
                Icon(
                  imageVector = Icons.Outlined.Schedule,
                  contentDescription = null,
                  tint = MaterialTheme.colorScheme.secondary,
                  modifier = Modifier.size(14.dp),
                )
                Text(
                  text = workshop.dateTimeLabel,
                  style = MaterialTheme.typography.labelSmall,
                  color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
              }
              Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp),
              ) {
                Icon(
                  imageVector = Icons.Outlined.LocationOn,
                  contentDescription = null,
                  tint = MaterialTheme.colorScheme.primary,
                  modifier = Modifier.size(14.dp),
                )
                Text(
                  text = "${workshop.place} • ₹${workshop.priceInr} / seat",
                  style = MaterialTheme.typography.labelSmall,
                  fontWeight = FontWeight.SemiBold,
                  color = MaterialTheme.colorScheme.primary,
                )
              }
            }
          }
        }

        // Form Fields
        Surface(
          modifier = Modifier.fillMaxWidth(),
          shape = MaterialTheme.shapes.medium,
          color = MaterialTheme.colorScheme.surface,
          border = BorderStroke(0.75.dp, extended.subtleBorder),
        ) {
          Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
          ) {
            Text(
              text = stringResource(R.string.workshop_booking_title),
              style = MaterialTheme.typography.titleMedium,
              fontWeight = FontWeight.Bold,
              color = MaterialTheme.colorScheme.onSurface,
            )

            OutlinedTextField(
              value = name,
              onValueChange = {
                name = it
                validationError = null
              },
              label = { Text(stringResource(R.string.workshop_booking_name)) },
              singleLine = true,
              shape = MaterialTheme.shapes.medium,
              colors =
                OutlinedTextFieldDefaults.colors(
                  focusedBorderColor = MaterialTheme.colorScheme.primary,
                  unfocusedBorderColor = MaterialTheme.colorScheme.outline,
                ),
              modifier = Modifier.fillMaxWidth().testTag("booking_name_input"),
            )

            OutlinedTextField(
              value = phone,
              onValueChange = {
                phone = it
                validationError = null
              },
              label = { Text(stringResource(R.string.workshop_booking_phone)) },
              singleLine = true,
              keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
              shape = MaterialTheme.shapes.medium,
              colors =
                OutlinedTextFieldDefaults.colors(
                  focusedBorderColor = MaterialTheme.colorScheme.primary,
                  unfocusedBorderColor = MaterialTheme.colorScheme.outline,
                ),
              modifier = Modifier.fillMaxWidth().testTag("booking_phone_input"),
            )

            // Seats Stepper
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Column {
                Text(
                  text = stringResource(R.string.workshop_booking_seats),
                  style = MaterialTheme.typography.titleSmall,
                  fontWeight = FontWeight.SemiBold,
                  color = MaterialTheme.colorScheme.onSurface,
                )
                Text(
                  text = stringResource(R.string.workshop_seats_left, workshop.seatsAvailable),
                  style = MaterialTheme.typography.labelSmall,
                  color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
              }

              Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
              ) {
                Surface(
                  shape = CircleShape,
                  color = MaterialTheme.colorScheme.surfaceVariant,
                ) {
                  IconButton(
                    onClick = { if (seats > 1) seats-- },
                    enabled = seats > 1,
                    modifier =
                      Modifier.minimumInteractiveComponentSize().testTag("booking_seats_minus"),
                  ) {
                    Icon(
                      imageVector = Icons.Outlined.Remove,
                      contentDescription = "Decrease seats",
                    )
                  }
                }
                Text(
                  text = seats.toString(),
                  style = MaterialTheme.typography.titleMedium,
                  fontWeight = FontWeight.Bold,
                  color = MaterialTheme.colorScheme.onSurface,
                  modifier = Modifier.testTag("booking_seats_count"),
                )
                Surface(
                  shape = CircleShape,
                  color = MaterialTheme.colorScheme.primaryContainer,
                ) {
                  IconButton(
                    onClick = {
                      if (seats < workshop.seatsAvailable.coerceAtLeast(1)) seats++
                    },
                    enabled = seats < workshop.seatsAvailable.coerceAtLeast(1),
                    modifier =
                      Modifier.minimumInteractiveComponentSize().testTag("booking_seats_plus"),
                  ) {
                    Icon(
                      imageVector = Icons.Outlined.Add,
                      contentDescription = "Increase seats",
                      tint = MaterialTheme.colorScheme.primary,
                    )
                  }
                }
              }
            }

            HorizontalDivider(color = extended.subtleBorder)

            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Text(
                text = stringResource(R.string.workshop_booking_total),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
              Text(
                text = "₹${workshop.priceInr * seats}",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary,
              )
            }

            if (validationError != null) {
              Text(
                text = validationError.orEmpty(),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.error,
              )
            }
          }
        }

        // No Payment Info Card
        Surface(
          modifier = Modifier.fillMaxWidth(),
          shape = MaterialTheme.shapes.medium,
          color = extended.tealContainer,
        ) {
          Row(
            modifier = Modifier.padding(14.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Icon(
              imageVector = Icons.Outlined.Info,
              contentDescription = null,
              tint = MaterialTheme.colorScheme.secondary,
            )
            Text(
              text = stringResource(R.string.workshop_booking_no_payment_note),
              style = MaterialTheme.typography.bodySmall,
              color = extended.onTealContainer,
            )
          }
        }

        Button(
          onClick = {
            val digits = phone.filter { it.isDigit() }
            when {
              name.isBlank() -> validationError = errorName
              digits.length < 10 -> validationError = errorPhone
              else -> {
                val created = onConfirmBooking(name, phone, seats)
                if (created != null) {
                  completedBooking = created
                }
              }
            }
          },
          shape = RoundedCornerShape(26.dp),
          contentPadding = PaddingValues(vertical = 15.dp),
          colors =
            ButtonDefaults.buttonColors(
              containerColor = MaterialTheme.colorScheme.primary,
              contentColor = MaterialTheme.colorScheme.onPrimary,
            ),
          modifier = Modifier.fillMaxWidth().testTag("booking_confirm_btn"),
        ) {
          Text(
            text = stringResource(R.string.workshop_booking_confirm),
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold,
          )
        }
      }
    }
  }
}

@Composable
private fun BookingSuccessView(
  booking: WorkshopBooking,
  onDone: () -> Unit,
) {
  val extended = VivaGoaTheme.extendedColors
  Surface(
    modifier = Modifier.fillMaxWidth().padding(top = 12.dp).testTag("booking_success_card"),
    shape = MaterialTheme.shapes.medium,
    color = MaterialTheme.colorScheme.surface,
    border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.4f)),
  ) {
    Column(
      modifier = Modifier.padding(24.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
      verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
      Box(
        modifier = Modifier.size(72.dp).clip(CircleShape).background(extended.tealContainer),
        contentAlignment = Alignment.Center,
      ) {
        Icon(
          imageVector = Icons.Outlined.CheckCircle,
          contentDescription = null,
          tint = MaterialTheme.colorScheme.secondary,
          modifier = Modifier.size(40.dp),
        )
      }

      Text(
        text = stringResource(R.string.workshop_success_title),
        style = MaterialTheme.typography.headlineSmall,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.onSurface,
        textAlign = TextAlign.Center,
      )

      Text(
        text = stringResource(R.string.workshop_success_subtitle),
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        textAlign = TextAlign.Center,
      )

      HorizontalDivider(color = extended.subtleBorder)

      BookingDetailRow(
        label = stringResource(R.string.workshop_success_ref),
        value = booking.referenceCode,
      )
      BookingDetailRow(label = "Workshop", value = booking.workshopTitle)
      BookingDetailRow(label = "Host", value = booking.host)
      BookingDetailRow(label = "When", value = booking.dateTimeLabel)
      BookingDetailRow(label = "Where", value = booking.place)
      BookingDetailRow(
        label = stringResource(R.string.workshop_success_attendee),
        value = "${booking.attendeeName} (${booking.phone})",
      )
      BookingDetailRow(
        label = stringResource(R.string.workshop_success_seats),
        value = "${booking.seats} • ₹${booking.totalInr} at venue",
      )

      Spacer(modifier = Modifier.height(6.dp))

      Button(
        onClick = onDone,
        shape = RoundedCornerShape(24.dp),
        contentPadding = PaddingValues(horizontal = 24.dp, vertical = 14.dp),
        modifier = Modifier.fillMaxWidth().testTag("booking_success_done_btn"),
      ) {
        Text(
          text = stringResource(R.string.workshop_success_done),
          style = MaterialTheme.typography.labelLarge,
        )
      }
    }
  }
}

@Composable
private fun BookingDetailRow(label: String, value: String) {
  Row(
    modifier = Modifier.fillMaxWidth(),
    horizontalArrangement = Arrangement.SpaceBetween,
    verticalAlignment = Alignment.Top,
  ) {
    Text(
      text = label,
      style = MaterialTheme.typography.bodySmall,
      color = MaterialTheme.colorScheme.onSurfaceVariant,
      modifier = Modifier.weight(0.42f),
    )
    Spacer(modifier = Modifier.width(8.dp))
    Text(
      text = value,
      style = MaterialTheme.typography.bodyMedium,
      fontWeight = FontWeight.SemiBold,
      color = MaterialTheme.colorScheme.onSurface,
      textAlign = TextAlign.End,
      modifier = Modifier.weight(0.58f),
    )
  }
}
