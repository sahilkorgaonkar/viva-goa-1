package com.example.features.user

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.models.ProfileAvatarStyle
import com.example.models.UserProfile
import com.example.ui.theme.VivaGoaTheme

@Composable
fun EditProfileScreen(
  profile: UserProfile,
  onSaveProfile: (
    name: String,
    bio: String,
    village: String,
    email: String,
    phone: String,
    avatarStyle: ProfileAvatarStyle,
  ) -> Unit,
  onNavigateBack: () -> Unit,
  modifier: Modifier = Modifier,
) {
  BackHandler(onBack = onNavigateBack)

  val extended = VivaGoaTheme.extendedColors
  var name by remember(profile.name) { mutableStateOf(profile.name) }
  var bio by remember(profile.bio) { mutableStateOf(profile.bio) }
  var village by remember(profile.village) { mutableStateOf(profile.village) }
  var email by remember(profile.email) { mutableStateOf(profile.email) }
  var phone by remember(profile.phone) { mutableStateOf(profile.phone) }
  var avatarStyle by remember(profile.avatarStyle) { mutableStateOf(profile.avatarStyle) }

  val (avatarBg, avatarFg) =
    when (avatarStyle) {
      ProfileAvatarStyle.TERRACOTTA ->
        MaterialTheme.colorScheme.primary to MaterialTheme.colorScheme.onPrimary
      ProfileAvatarStyle.TEAL -> extended.teal to MaterialTheme.colorScheme.onSecondary
      ProfileAvatarStyle.MARIGOLD -> extended.marigold to MaterialTheme.colorScheme.onTertiary
    }

  val initials =
    name
      .trim()
      .split(" ")
      .filter { it.isNotBlank() }
      .take(2)
      .joinToString("") { it.first().uppercaseChar().toString() }
      .ifBlank { "VG" }

  Box(
    modifier = modifier.fillMaxSize().background(MaterialTheme.colorScheme.background),
    contentAlignment = Alignment.TopCenter,
  ) {
    Column(
      modifier =
        Modifier.widthIn(max = 560.dp)
          .fillMaxSize()
          .imePadding()
          .verticalScroll(rememberScrollState())
          .padding(horizontal = 16.dp, vertical = 18.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
      verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
      Box(
        modifier =
          Modifier.size(88.dp)
            .clip(CircleShape)
            .background(avatarBg)
            .clickable {
              val styles = ProfileAvatarStyle.entries
              val nextIndex = (styles.indexOf(avatarStyle) + 1) % styles.size
              avatarStyle = styles[nextIndex]
            }
            .testTag("edit_profile_avatar_badge"),
        contentAlignment = Alignment.Center,
      ) {
        Text(
          text = initials,
          style = MaterialTheme.typography.headlineMedium,
          fontWeight = FontWeight.Bold,
          color = avatarFg,
        )
      }

      Text(
        text = stringResource(R.string.edit_profile_avatar_hint),
        style = MaterialTheme.typography.labelSmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
      )

      Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(0.75.dp, extended.subtleBorder),
      ) {
        Column(
          modifier = Modifier.padding(18.dp),
          verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
          OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text(stringResource(R.string.auth_label_name)) },
            singleLine = true,
            shape = MaterialTheme.shapes.small,
            colors = editFieldColors(),
            modifier = Modifier.fillMaxWidth().testTag("edit_profile_name_input"),
          )

          OutlinedTextField(
            value = village,
            onValueChange = { village = it },
            label = { Text(stringResource(R.string.auth_label_village)) },
            singleLine = true,
            shape = MaterialTheme.shapes.small,
            colors = editFieldColors(),
            modifier = Modifier.fillMaxWidth().testTag("edit_profile_village_input"),
          )

          OutlinedTextField(
            value = bio,
            onValueChange = { bio = it },
            label = { Text(stringResource(R.string.edit_profile_bio)) },
            minLines = 3,
            maxLines = 4,
            shape = MaterialTheme.shapes.small,
            colors = editFieldColors(),
            modifier = Modifier.fillMaxWidth().testTag("edit_profile_bio_input"),
          )

          OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text(stringResource(R.string.edit_profile_email)) },
            singleLine = true,
            shape = MaterialTheme.shapes.small,
            colors = editFieldColors(),
            modifier = Modifier.fillMaxWidth().testTag("edit_profile_email_input"),
          )

          OutlinedTextField(
            value = phone,
            onValueChange = { phone = it },
            label = { Text(stringResource(R.string.edit_profile_phone)) },
            singleLine = true,
            shape = MaterialTheme.shapes.small,
            colors = editFieldColors(),
            modifier = Modifier.fillMaxWidth().testTag("edit_profile_phone_input"),
          )
        }
      }

      Spacer(modifier = Modifier.height(4.dp))

      Button(
        onClick = {
          onSaveProfile(name, bio, village, email, phone, avatarStyle)
          onNavigateBack()
        },
        shape = RoundedCornerShape(28.dp),
        colors =
          ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.primary,
            contentColor = MaterialTheme.colorScheme.onPrimary,
          ),
        modifier = Modifier.fillMaxWidth().height(52.dp).testTag("edit_profile_save_button"),
      ) {
        Text(
          text = stringResource(R.string.edit_profile_save),
          style = MaterialTheme.typography.titleMedium,
          fontWeight = FontWeight.SemiBold,
        )
      }
    }
  }
}

@Composable
private fun editFieldColors() =
  OutlinedTextFieldDefaults.colors(
    focusedBorderColor = MaterialTheme.colorScheme.primary,
    unfocusedBorderColor = VivaGoaTheme.extendedColors.subtleBorder,
    focusedLabelColor = MaterialTheme.colorScheme.primary,
    cursorColor = MaterialTheme.colorScheme.primary,
  )
