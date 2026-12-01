package com.example.features.user

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Logout
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.Language
import androidx.compose.material.icons.outlined.NotificationsActive
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.models.AppLanguage
import com.example.models.NotificationPreferences
import com.example.ui.theme.VivaGoaTheme

@Composable
fun SettingsScreen(
  selectedLanguage: AppLanguage,
  notificationPrefs: NotificationPreferences,
  onSelectLanguage: (AppLanguage) -> Unit,
  onUpdateNotifications: (NotificationPreferences) -> Unit,
  onEditProfile: () -> Unit,
  onOpenSaved: () -> Unit,
  onLogout: () -> Unit,
  onNavigateBack: () -> Unit,
  modifier: Modifier = Modifier,
) {
  BackHandler(onBack = onNavigateBack)

  val extended = VivaGoaTheme.extendedColors

  Box(
    modifier = modifier.fillMaxSize().background(MaterialTheme.colorScheme.background),
    contentAlignment = Alignment.TopCenter,
  ) {
    Column(
      modifier =
        Modifier.widthIn(max = 560.dp)
          .fillMaxSize()
          .verticalScroll(rememberScrollState())
          .padding(horizontal = 16.dp, vertical = 18.dp),
      verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
      // Language Section
      SettingsSectionTitle(
        icon = Icons.Outlined.Language,
        title = stringResource(R.string.settings_section_language),
      )

      Surface(
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(0.75.dp, extended.subtleBorder),
      ) {
        Column {
          AppLanguage.entries.forEachIndexed { index, language ->
            val selected = language == selectedLanguage
            Row(
              modifier =
                Modifier.fillMaxWidth()
                  .clickable { onSelectLanguage(language) }
                  .padding(horizontal = 16.dp, vertical = 14.dp)
                  .testTag("settings_lang_${language.name.lowercase()}"),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Column {
                Text(
                  text = language.displayName,
                  style = MaterialTheme.typography.titleSmall,
                  fontWeight = FontWeight.SemiBold,
                  color = MaterialTheme.colorScheme.onSurface,
                )
                Text(
                  text = language.nativeLabel,
                  style = MaterialTheme.typography.bodySmall,
                  color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
              }
              if (selected) {
                Icon(
                  imageVector = Icons.Outlined.CheckCircle,
                  contentDescription = "Selected",
                  tint = MaterialTheme.colorScheme.primary,
                )
              }
            }
            if (index < AppLanguage.entries.lastIndex) {
              HorizontalDivider(
                modifier = Modifier.padding(horizontal = 16.dp),
                color = extended.subtleBorder.copy(alpha = 0.7f),
              )
            }
          }
        }
      }

      // Notifications Section
      SettingsSectionTitle(
        icon = Icons.Outlined.NotificationsActive,
        title = stringResource(R.string.settings_section_notifications),
      )

      Surface(
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(0.75.dp, extended.subtleBorder),
      ) {
        Column {
          NotificationToggleRow(
            title = stringResource(R.string.settings_notif_push),
            checked = notificationPrefs.pushEnabled,
            onCheckedChange = {
              onUpdateNotifications(notificationPrefs.copy(pushEnabled = it))
            },
            testTag = "settings_toggle_push",
          )
          HorizontalDivider(
            modifier = Modifier.padding(horizontal = 16.dp),
            color = extended.subtleBorder.copy(alpha = 0.7f),
          )
          NotificationToggleRow(
            title = stringResource(R.string.settings_notif_events),
            checked = notificationPrefs.eventReminders,
            onCheckedChange = {
              onUpdateNotifications(notificationPrefs.copy(eventReminders = it))
            },
            testTag = "settings_toggle_events",
          )
          HorizontalDivider(
            modifier = Modifier.padding(horizontal = 16.dp),
            color = extended.subtleBorder.copy(alpha = 0.7f),
          )
          NotificationToggleRow(
            title = stringResource(R.string.settings_notif_community),
            checked = notificationPrefs.communityReplies,
            onCheckedChange = {
              onUpdateNotifications(notificationPrefs.copy(communityReplies = it))
            },
            testTag = "settings_toggle_community",
          )
          HorizontalDivider(
            modifier = Modifier.padding(horizontal = 16.dp),
            color = extended.subtleBorder.copy(alpha = 0.7f),
          )
          NotificationToggleRow(
            title = stringResource(R.string.settings_notif_artisans),
            checked = notificationPrefs.artisanUpdates,
            onCheckedChange = {
              onUpdateNotifications(notificationPrefs.copy(artisanUpdates = it))
            },
            testTag = "settings_toggle_artisans",
          )
        }
      }

      // Account Actions
      SettingsSectionTitle(
        icon = Icons.Outlined.Edit,
        title = stringResource(R.string.settings_section_account),
      )

      Surface(
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(0.75.dp, extended.subtleBorder),
      ) {
        Column {
          Row(
            modifier =
              Modifier.fillMaxWidth()
                .clickable(onClick = onEditProfile)
                .padding(horizontal = 16.dp, vertical = 15.dp)
                .testTag("settings_edit_profile"),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
          ) {
            Icon(
              imageVector = Icons.Outlined.Edit,
              contentDescription = null,
              tint = MaterialTheme.colorScheme.primary,
            )
            Text(
              text = stringResource(R.string.profile_edit),
              style = MaterialTheme.typography.titleSmall,
              color = MaterialTheme.colorScheme.onSurface,
            )
          }
          HorizontalDivider(
            modifier = Modifier.padding(horizontal = 16.dp),
            color = extended.subtleBorder.copy(alpha = 0.7f),
          )
          Row(
            modifier =
              Modifier.fillMaxWidth()
                .clickable(onClick = onOpenSaved)
                .padding(horizontal = 16.dp, vertical = 15.dp)
                .testTag("settings_open_saved"),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
          ) {
            Icon(
              imageVector = Icons.Outlined.BookmarkBorder,
              contentDescription = null,
              tint = extended.teal,
            )
            Text(
              text = stringResource(R.string.module_saved),
              style = MaterialTheme.typography.titleSmall,
              color = MaterialTheme.colorScheme.onSurface,
            )
          }
        }
      }

      Spacer(modifier = Modifier.height(6.dp))

      OutlinedButton(
        onClick = onLogout,
        shape = RoundedCornerShape(28.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.error.copy(alpha = 0.6f)),
        colors =
          ButtonDefaults.outlinedButtonColors(contentColor = MaterialTheme.colorScheme.error),
        modifier = Modifier.fillMaxWidth().height(50.dp).testTag("settings_logout_button"),
      ) {
        Icon(
          imageVector = Icons.AutoMirrored.Rounded.Logout,
          contentDescription = null,
        )
        Text(
          text = stringResource(R.string.settings_logout),
          style = MaterialTheme.typography.labelLarge,
          modifier = Modifier.padding(start = 8.dp),
        )
      }
    }
  }
}

@Composable
private fun SettingsSectionTitle(
  icon: androidx.compose.ui.graphics.vector.ImageVector,
  title: String,
) {
  Row(
    verticalAlignment = Alignment.CenterVertically,
    horizontalArrangement = Arrangement.spacedBy(8.dp),
    modifier = Modifier.padding(horizontal = 4.dp),
  ) {
    Icon(
      imageVector = icon,
      contentDescription = null,
      tint = MaterialTheme.colorScheme.primary,
    )
    Text(
      text = title,
      style = MaterialTheme.typography.titleMedium,
      fontWeight = FontWeight.Bold,
      color = MaterialTheme.colorScheme.onBackground,
    )
  }
}

@Composable
private fun NotificationToggleRow(
  title: String,
  checked: Boolean,
  onCheckedChange: (Boolean) -> Unit,
  testTag: String,
) {
  Row(
    modifier =
      Modifier.fillMaxWidth()
        .clickable { onCheckedChange(!checked) }
        .padding(horizontal = 16.dp, vertical = 10.dp),
    horizontalArrangement = Arrangement.SpaceBetween,
    verticalAlignment = Alignment.CenterVertically,
  ) {
    Text(
      text = title,
      style = MaterialTheme.typography.bodyMedium,
      color = MaterialTheme.colorScheme.onSurface,
      modifier = Modifier.weight(1f).padding(end = 12.dp),
    )
    Switch(
      checked = checked,
      onCheckedChange = onCheckedChange,
      colors =
        SwitchDefaults.colors(
          checkedThumbColor = MaterialTheme.colorScheme.onPrimary,
          checkedTrackColor = MaterialTheme.colorScheme.primary,
        ),
      modifier = Modifier.testTag(testTag),
    )
  }
}
