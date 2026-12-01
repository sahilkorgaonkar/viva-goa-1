package com.example.features.community

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AddPhotoAlternate
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.Tag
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
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.R
import com.example.core.widgets.CategoryChips
import com.example.models.PostMedia
import com.example.models.PostType
import com.example.ui.theme.VivaGoaTheme

private data class MediaPreset(
  val title: String,
  val drawableRes: Int,
)

private val goanMediaPresets =
  listOf(
    MediaPreset("Village Heritage", R.drawable.img_onboard_discover_1795513749413),
    MediaPreset("Kitchen & Crafts", R.drawable.img_onboard_local_1795513750878),
    MediaPreset("Shigmo & Music", R.drawable.img_onboard_culture_1795513749376),
    MediaPreset("Mandovi Sunset", R.drawable.img_splash_sunset_1795513749378),
  )

private val quickLocations =
  listOf("Fontainhas, Panaji", "Margao, South Goa", "Mapusa Market", "Siolim, Bardez", "Old Goa")

private val suggestedHashtags =
  listOf("#GoanFood", "#Fontainhas", "#Susegad", "#KunbiWeave", "#Shigmo", "#SupportLocalGoa")

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun CreatePostScreen(
  authorName: String,
  authorHandle: String,
  onSharePost: (
    postType: PostType,
    caption: String,
    location: String,
    hashtags: List<String>,
    media: PostMedia,
  ) -> Unit,
  modifier: Modifier = Modifier,
) {
  val extended = VivaGoaTheme.extendedColors
  var selectedType by remember { mutableStateOf(PostType.PHOTO) }
  var selectedPresetIndex by remember { mutableIntStateOf(0) }
  var pickedUri by remember { mutableStateOf<Uri?>(null) }
  var caption by remember { mutableStateOf("") }
  var location by remember { mutableStateOf("Fontainhas, Panaji") }
  var hashtagsInput by remember { mutableStateOf("#VivaGoa #Susegad") }
  var captionError by remember { mutableStateOf<String?>(null) }

  val photoPickerLauncher =
    rememberLauncherForActivityResult(ActivityResultContracts.PickVisualMedia()) { uri ->
      if (uri != null) {
        pickedUri = uri
      }
    }

  val errorMessage = stringResource(R.string.create_post_error_caption)

  Box(
    modifier = modifier.fillMaxSize().background(MaterialTheme.colorScheme.background),
    contentAlignment = Alignment.TopCenter,
  ) {
    Column(
      modifier =
        Modifier.widthIn(max = 580.dp)
          .fillMaxSize()
          .imePadding()
          .verticalScroll(rememberScrollState())
          .padding(vertical = 16.dp),
      verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
      Column(modifier = Modifier.padding(horizontal = 16.dp)) {
        Text(
          text = stringResource(R.string.create_post_type_label),
          style = MaterialTheme.typography.titleSmall,
          fontWeight = FontWeight.Bold,
          color = MaterialTheme.colorScheme.onBackground,
        )
      }

      CategoryChips(
        categories = PostType.entries.map { it.label },
        selectedCategory = selectedType.label,
        onCategorySelected = { label ->
          selectedType = PostType.entries.firstOrNull { it.label == label } ?: PostType.PHOTO
        },
        testTagPrefix = "create_post_type",
      )

      // Media Preview Card
      Surface(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(0.75.dp, extended.subtleBorder),
      ) {
        Column(
          modifier = Modifier.padding(14.dp),
          verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Text(
              text = stringResource(R.string.create_post_media_label),
              style = MaterialTheme.typography.titleSmall,
              fontWeight = FontWeight.SemiBold,
              color = MaterialTheme.colorScheme.onSurface,
            )
            Surface(
              shape = CircleShape,
              color = extended.tealContainer,
            ) {
              Text(
                text = selectedType.label,
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Bold,
                color = extended.onTealContainer,
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
              )
            }
          }

          Box(
            modifier =
              Modifier.fillMaxWidth()
                .aspectRatio(16f / 10f)
                .clip(MaterialTheme.shapes.medium)
                .background(MaterialTheme.colorScheme.surfaceVariant)
          ) {
            if (pickedUri != null) {
              AsyncImage(
                model = pickedUri,
                contentDescription = "Selected Goan photo",
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize(),
              )
            } else {
              Image(
                painter = painterResource(id = goanMediaPresets[selectedPresetIndex].drawableRes),
                contentDescription = goanMediaPresets[selectedPresetIndex].title,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize(),
              )
            }
          }

          OutlinedButton(
            onClick = {
              photoPickerLauncher.launch(
                PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
              )
            },
            shape = RoundedCornerShape(24.dp),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary),
            modifier = Modifier.fillMaxWidth().height(48.dp).testTag("create_post_pick_photo"),
          ) {
            Icon(
              imageVector = Icons.Outlined.AddPhotoAlternate,
              contentDescription = null,
              tint = MaterialTheme.colorScheme.primary,
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
              text = stringResource(R.string.create_post_pick_photo),
              style = MaterialTheme.typography.labelLarge,
              color = MaterialTheme.colorScheme.primary,
            )
          }

          Text(
            text = stringResource(R.string.create_post_preset_label),
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )

          LazyRow(
            horizontalArrangement = Arrangement.spacedBy(10.dp),
          ) {
            itemsIndexed(goanMediaPresets) { index, preset ->
              val isSelected = pickedUri == null && selectedPresetIndex == index
              Surface(
                shape = MaterialTheme.shapes.small,
                border =
                  BorderStroke(
                    width = if (isSelected) 2.dp else 1.dp,
                    color =
                      if (isSelected) MaterialTheme.colorScheme.primary
                      else extended.subtleBorder,
                  ),
                modifier =
                  Modifier.clickable {
                      pickedUri = null
                      selectedPresetIndex = index
                    }
                    .testTag("create_post_preset_$index"),
              ) {
                Column(modifier = Modifier.padding(4.dp)) {
                  Image(
                    painter = painterResource(id = preset.drawableRes),
                    contentDescription = preset.title,
                    contentScale = ContentScale.Crop,
                    modifier =
                      Modifier.size(width = 96.dp, height = 64.dp).clip(MaterialTheme.shapes.extraSmall),
                  )
                  Text(
                    text = preset.title,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.padding(top = 4.dp, start = 4.dp, end = 4.dp),
                  )
                }
              }
            }
          }
        }
      }

      // Caption, Location & Hashtags Form
      Surface(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(0.75.dp, extended.subtleBorder),
      ) {
        Column(
          modifier = Modifier.padding(16.dp),
          verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
          Text(
            text = "Posting as $authorName ($authorHandle)",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.primary,
          )

          OutlinedTextField(
            value = caption,
            onValueChange = {
              caption = it
              captionError = null
            },
            label = { Text(stringResource(R.string.create_post_caption_label)) },
            placeholder = { Text(stringResource(R.string.create_post_caption_hint)) },
            minLines = 3,
            maxLines = 5,
            isError = captionError != null,
            supportingText = captionError?.let { err -> { Text(err) } },
            shape = MaterialTheme.shapes.small,
            colors = createPostFieldColors(),
            modifier = Modifier.fillMaxWidth().testTag("create_post_caption_input"),
          )

          OutlinedTextField(
            value = location,
            onValueChange = { location = it },
            label = { Text(stringResource(R.string.create_post_location_label)) },
            leadingIcon = {
              Icon(
                imageVector = Icons.Outlined.LocationOn,
                contentDescription = null,
                tint = extended.teal,
              )
            },
            singleLine = true,
            shape = MaterialTheme.shapes.small,
            colors = createPostFieldColors(),
            modifier = Modifier.fillMaxWidth().testTag("create_post_location_input"),
          )

          LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = PaddingValues(vertical = 2.dp),
          ) {
            itemsIndexed(quickLocations) { _, village ->
              FilterChip(
                selected = location == village,
                onClick = { location = village },
                label = { Text(village, style = MaterialTheme.typography.labelSmall) },
                shape = CircleShape,
                colors =
                  FilterChipDefaults.filterChipColors(
                    selectedContainerColor = extended.tealContainer,
                    selectedLabelColor = extended.onTealContainer,
                  ),
              )
            }
          }

          OutlinedTextField(
            value = hashtagsInput,
            onValueChange = { hashtagsInput = it },
            label = { Text(stringResource(R.string.create_post_hashtags_label)) },
            leadingIcon = {
              Icon(
                imageVector = Icons.Outlined.Tag,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
              )
            },
            singleLine = true,
            shape = MaterialTheme.shapes.small,
            colors = createPostFieldColors(),
            modifier = Modifier.fillMaxWidth().testTag("create_post_hashtags_input"),
          )

          FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp),
          ) {
            suggestedHashtags.forEach { tag ->
              val added = hashtagsInput.contains(tag, ignoreCase = true)
              FilterChip(
                selected = added,
                onClick = {
                  if (!added) {
                    hashtagsInput =
                      if (hashtagsInput.isBlank()) tag else "${hashtagsInput.trim()} $tag"
                  }
                },
                label = { Text(tag, style = MaterialTheme.typography.labelSmall) },
                shape = CircleShape,
                colors =
                  FilterChipDefaults.filterChipColors(
                    selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                    selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer,
                  ),
              )
            }
          }
        }
      }

      Button(
        onClick = {
          if (caption.isBlank()) {
            captionError = errorMessage
          } else {
            val parsedTags =
              hashtagsInput
                .split(" ", ",")
                .map { it.trim() }
                .filter { it.isNotBlank() }
                .map { if (it.startsWith("#")) it else "#$it" }
            val preset = goanMediaPresets[selectedPresetIndex]
            val media =
              if (pickedUri != null) {
                PostMedia(
                  id = "picked_${System.currentTimeMillis()}",
                  localUriString = pickedUri.toString(),
                  label = "Community upload",
                )
              } else {
                PostMedia(
                  id = "preset_${System.currentTimeMillis()}",
                  drawableRes = preset.drawableRes,
                  label = preset.title,
                )
              }
            onSharePost(selectedType, caption, location, parsedTags, media)
          }
        },
        shape = RoundedCornerShape(28.dp),
        colors =
          ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.primary,
            contentColor = MaterialTheme.colorScheme.onPrimary,
          ),
        modifier =
          Modifier.fillMaxWidth()
            .padding(horizontal = 16.dp)
            .height(54.dp)
            .testTag("create_post_share_button"),
      ) {
        Text(
          text = stringResource(R.string.create_post_share_btn),
          style = MaterialTheme.typography.titleMedium,
          fontWeight = FontWeight.SemiBold,
        )
      }
    }
  }
}

@Composable
private fun createPostFieldColors() =
  OutlinedTextFieldDefaults.colors(
    focusedBorderColor = MaterialTheme.colorScheme.primary,
    unfocusedBorderColor = VivaGoaTheme.extendedColors.subtleBorder,
    focusedLabelColor = MaterialTheme.colorScheme.primary,
    cursorColor = MaterialTheme.colorScheme.primary,
  )
