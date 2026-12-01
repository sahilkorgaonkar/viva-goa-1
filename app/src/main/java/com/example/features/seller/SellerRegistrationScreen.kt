package com.example.features.seller

import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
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
import androidx.compose.material.icons.outlined.AddPhotoAlternate
import androidx.compose.material.icons.outlined.Storefront
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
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
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.core.widgets.VivaGoaImage
import com.example.models.SellerCategory
import com.example.models.SellerProfile
import com.example.ui.theme.VivaGoaTheme

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SellerRegistrationScreen(
  existingProfile: SellerProfile?,
  onBack: () -> Unit,
  onSaveProfile: (SellerProfile) -> Unit,
  onActivateDemoStore: () -> Unit,
  modifier: Modifier = Modifier,
) {
  BackHandler(onBack = onBack)

  val extended = VivaGoaTheme.extendedColors
  var businessName by remember(existingProfile) {
    mutableStateOf(existingProfile?.businessName.orEmpty())
  }
  var selectedCategory by remember(existingProfile) {
    mutableStateOf(existingProfile?.category ?: SellerCategory.HOME_KITCHEN)
  }
  var address by remember(existingProfile) {
    mutableStateOf(existingProfile?.address.orEmpty())
  }
  var phone by remember(existingProfile) {
    mutableStateOf(existingProfile?.phone.orEmpty())
  }
  var hours by remember(existingProfile) {
    mutableStateOf(existingProfile?.hours ?: "9:00 AM – 7:00 PM")
  }
  var logoUri by remember(existingProfile) {
    mutableStateOf(existingProfile?.logoUri)
  }
  val logoPreset by remember(existingProfile) {
    mutableIntStateOf(
      existingProfile?.logoPresetDrawable ?: R.drawable.img_onboard_local_1795513750878
    )
  }
  var errorText by remember { mutableStateOf<String?>(null) }

  val photoPickerLauncher =
    rememberLauncherForActivityResult(ActivityResultContracts.PickVisualMedia()) { uri ->
      if (uri != null) {
        logoUri = uri.toString()
      }
    }

  val requiredError = stringResource(R.string.seller_error_required)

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
      verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
      Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f),
        border = BorderStroke(0.75.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.25f)),
      ) {
        Row(
          modifier = Modifier.padding(16.dp),
          horizontalArrangement = Arrangement.spacedBy(12.dp),
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Surface(
            shape = CircleShape,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(44.dp),
          ) {
            Box(contentAlignment = Alignment.Center) {
              Icon(
                imageVector = Icons.Outlined.Storefront,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onPrimary,
              )
            }
          }
          Column(modifier = Modifier.weight(1f)) {
            Text(
              text = stringResource(R.string.seller_register_title),
              style = MaterialTheme.typography.titleMedium,
              fontWeight = FontWeight.Bold,
              color = MaterialTheme.colorScheme.onBackground,
            )
            Text(
              text = stringResource(R.string.seller_register_sub),
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
        }
      }

      // Logo Upload Placeholder + Preview
      Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(0.75.dp, extended.subtleBorder),
      ) {
        Row(
          modifier = Modifier.padding(14.dp),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(14.dp),
        ) {
          if (logoUri != null) {
            VivaGoaImage(
              imageUrl = logoUri.orEmpty(),
              contentDescription = stringResource(R.string.seller_logo_label),
              modifier = Modifier.size(64.dp).clip(CircleShape),
            )
          } else {
            Image(
              painter = painterResource(logoPreset),
              contentDescription = stringResource(R.string.seller_logo_label),
              contentScale = ContentScale.Crop,
              modifier = Modifier.size(64.dp).clip(CircleShape),
            )
          }

          Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Text(
              text = stringResource(R.string.seller_logo_label),
              style = MaterialTheme.typography.titleSmall,
              fontWeight = FontWeight.Bold,
              color = MaterialTheme.colorScheme.onSurface,
            )
            Text(
              text =
                if (logoUri != null) "Custom store logo selected"
                else "Upload your kitchen or craft studio mark",
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }

          OutlinedButton(
            onClick = {
              photoPickerLauncher.launch(
                PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
              )
            },
            shape = RoundedCornerShape(20.dp),
            modifier = Modifier.testTag("seller_upload_logo_btn"),
          ) {
            Icon(
              imageVector = Icons.Outlined.AddPhotoAlternate,
              contentDescription = null,
              modifier = Modifier.size(18.dp),
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(text = stringResource(R.string.seller_logo_upload_btn))
          }
        }
      }

      // Form Card
      Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(0.75.dp, extended.subtleBorder),
      ) {
        Column(
          modifier = Modifier.padding(16.dp),
          verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
          OutlinedTextField(
            value = businessName,
            onValueChange = {
              businessName = it
              errorText = null
            },
            label = { Text(stringResource(R.string.seller_business_name)) },
            singleLine = true,
            shape = MaterialTheme.shapes.medium,
            colors =
              OutlinedTextFieldDefaults.colors(
                focusedBorderColor = MaterialTheme.colorScheme.primary,
                unfocusedBorderColor = MaterialTheme.colorScheme.outline,
              ),
            modifier = Modifier.fillMaxWidth().testTag("seller_business_name_input"),
          )

          Text(
            text = stringResource(R.string.seller_category_label),
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.onSurface,
          )

          FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            SellerCategory.entries.forEach { category ->
              val selected = category == selectedCategory
              FilterChip(
                selected = selected,
                onClick = { selectedCategory = category },
                label = { Text(category.label) },
                colors =
                  FilterChipDefaults.filterChipColors(
                    selectedContainerColor = MaterialTheme.colorScheme.primary,
                    selectedLabelColor = MaterialTheme.colorScheme.onPrimary,
                  ),
                modifier = Modifier.testTag("seller_cat_${category.name}"),
              )
            }
          }

          OutlinedTextField(
            value = address,
            onValueChange = {
              address = it
              errorText = null
            },
            label = { Text(stringResource(R.string.seller_address_label)) },
            singleLine = true,
            shape = MaterialTheme.shapes.medium,
            colors =
              OutlinedTextFieldDefaults.colors(
                focusedBorderColor = MaterialTheme.colorScheme.primary,
                unfocusedBorderColor = MaterialTheme.colorScheme.outline,
              ),
            modifier = Modifier.fillMaxWidth().testTag("seller_address_input"),
          )

          OutlinedTextField(
            value = phone,
            onValueChange = {
              phone = it
              errorText = null
            },
            label = { Text(stringResource(R.string.seller_phone_label)) },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
            shape = MaterialTheme.shapes.medium,
            colors =
              OutlinedTextFieldDefaults.colors(
                focusedBorderColor = MaterialTheme.colorScheme.primary,
                unfocusedBorderColor = MaterialTheme.colorScheme.outline,
              ),
            modifier = Modifier.fillMaxWidth().testTag("seller_phone_input"),
          )

          OutlinedTextField(
            value = hours,
            onValueChange = {
              hours = it
              errorText = null
            },
            label = { Text(stringResource(R.string.seller_hours_label)) },
            singleLine = true,
            shape = MaterialTheme.shapes.medium,
            colors =
              OutlinedTextFieldDefaults.colors(
                focusedBorderColor = MaterialTheme.colorScheme.primary,
                unfocusedBorderColor = MaterialTheme.colorScheme.outline,
              ),
            modifier = Modifier.fillMaxWidth().testTag("seller_hours_input"),
          )

          if (errorText != null) {
            Text(
              text = errorText.orEmpty(),
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.error,
            )
          }
        }
      }

      Button(
        onClick = {
          val digits = phone.filter { it.isDigit() }
          if (businessName.isBlank() || address.isBlank() || hours.isBlank() || digits.length < 10) {
            errorText = requiredError
          } else {
            onSaveProfile(
              SellerProfile(
                businessName = businessName.trim(),
                category = selectedCategory,
                address = address.trim(),
                phone = phone.trim(),
                hours = hours.trim(),
                logoUri = logoUri,
                logoPresetDrawable = logoPreset,
                totalViews = existingProfile?.totalViews ?: 1420,
              )
            )
          }
        },
        shape = RoundedCornerShape(26.dp),
        contentPadding = PaddingValues(vertical = 15.dp),
        colors =
          ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.primary,
            contentColor = MaterialTheme.colorScheme.onPrimary,
          ),
        modifier = Modifier.fillMaxWidth().testTag("seller_register_submit_btn"),
      ) {
        Text(
          text = stringResource(R.string.seller_register_submit),
          style = MaterialTheme.typography.titleSmall,
          fontWeight = FontWeight.Bold,
        )
      }

      if (existingProfile == null) {
        OutlinedButton(
          onClick = onActivateDemoStore,
          shape = RoundedCornerShape(26.dp),
          contentPadding = PaddingValues(vertical = 13.dp),
          modifier = Modifier.fillMaxWidth().testTag("seller_preview_demo_btn"),
        ) {
          Text(
            text = stringResource(R.string.seller_preview_demo_btn),
            style = MaterialTheme.typography.labelLarge,
          )
        }
      }
    }
  }
}
