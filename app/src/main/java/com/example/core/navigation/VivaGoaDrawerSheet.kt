package com.example.core.navigation

import androidx.annotation.StringRes
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.Celebration
import androidx.compose.material.icons.outlined.ColorLens
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Map
import androidx.compose.material.icons.outlined.Museum
import androidx.compose.material.icons.outlined.Palette
import androidx.compose.material.icons.outlined.PlayCircle
import androidx.compose.material.icons.outlined.Restaurant
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.Storefront
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.core.widgets.VivaGoaWordmark
import com.example.ui.theme.VivaGoaTheme

private data class DrawerModuleItem(
  val route: String,
  @StringRes val labelRes: Int,
  val icon: ImageVector,
)

private val exploreDrawerItems =
  listOf(
    DrawerModuleItem(AppRoutes.HOME, R.string.module_home, Icons.Outlined.Home),
    DrawerModuleItem(AppRoutes.FOOD, R.string.module_food, Icons.Outlined.Restaurant),
    DrawerModuleItem(AppRoutes.CULTURE, R.string.module_culture, Icons.Outlined.Museum),
    DrawerModuleItem(AppRoutes.HANDICRAFTS, R.string.module_handicrafts, Icons.Outlined.Palette),
    DrawerModuleItem(AppRoutes.EVENTS, R.string.module_events, Icons.Outlined.Celebration),
    DrawerModuleItem(AppRoutes.WORKSHOPS, R.string.module_workshops, Icons.Outlined.ColorLens),
    DrawerModuleItem(AppRoutes.MAP, R.string.module_map, Icons.Outlined.Map),
  )

private val communityDrawerItems =
  listOf(
    DrawerModuleItem(AppRoutes.REELS, R.string.module_reels, Icons.Outlined.PlayCircle),
    DrawerModuleItem(AppRoutes.SAVED, R.string.module_saved, Icons.Outlined.BookmarkBorder),
    DrawerModuleItem(AppRoutes.SELLER, R.string.module_seller, Icons.Outlined.Storefront),
  )

private val accountDrawerItems =
  listOf(
    DrawerModuleItem(AppRoutes.SETTINGS, R.string.module_settings, Icons.Outlined.Settings),
  )

@Composable
fun VivaGoaDrawerSheet(
  currentRoute: String?,
  onNavigateModule: (String) -> Unit,
  modifier: Modifier = Modifier,
) {
  val extended = VivaGoaTheme.extendedColors

  ModalDrawerSheet(
    modifier = modifier,
    drawerContainerColor = MaterialTheme.colorScheme.background,
    drawerShape = RoundedCornerShape(topEnd = 24.dp, bottomEnd = 24.dp),
  ) {
    Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
      Column(
        modifier =
          Modifier.fillMaxWidth()
            .background(
              brush =
                Brush.linearGradient(
                  colors = listOf(extended.sunsetDeep, extended.sunsetMid, extended.sunsetWarm)
                )
            )
            .padding(horizontal = 20.dp, vertical = 24.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp),
      ) {
        VivaGoaWordmark(
          color = MaterialTheme.colorScheme.onPrimary,
          showTagline = true,
          taglineColor = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.85f),
        )
      }

      Spacer(modifier = Modifier.height(10.dp))

      DrawerSectionTitle(stringResource(R.string.drawer_section_explore))
      exploreDrawerItems.forEach { item ->
        DrawerRow(
          item = item,
          selected = currentRoute == item.route,
          onClick = { onNavigateModule(item.route) },
        )
      }

      HorizontalDivider(
        modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp),
        color = extended.subtleBorder,
      )

      DrawerSectionTitle(stringResource(R.string.drawer_section_community))
      communityDrawerItems.forEach { item ->
        DrawerRow(
          item = item,
          selected = currentRoute == item.route,
          onClick = { onNavigateModule(item.route) },
        )
      }

      HorizontalDivider(
        modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp),
        color = extended.subtleBorder,
      )

      DrawerSectionTitle(stringResource(R.string.drawer_section_account))
      accountDrawerItems.forEach { item ->
        DrawerRow(
          item = item,
          selected = currentRoute == item.route,
          onClick = { onNavigateModule(item.route) },
        )
      }

      Spacer(modifier = Modifier.height(16.dp))
    }
  }
}

@Composable
private fun DrawerSectionTitle(text: String) {
  Text(
    text = text,
    style = MaterialTheme.typography.labelMedium,
    fontWeight = FontWeight.SemiBold,
    color = MaterialTheme.colorScheme.onSurfaceVariant,
    modifier = Modifier.padding(horizontal = 24.dp, vertical = 6.dp),
  )
}

@Composable
private fun DrawerRow(
  item: DrawerModuleItem,
  selected: Boolean,
  onClick: () -> Unit,
) {
  val label = stringResource(item.labelRes)
  NavigationDrawerItem(
    icon = { Icon(imageVector = item.icon, contentDescription = label) },
    label = {
      Text(
        text = label,
        style = MaterialTheme.typography.titleSmall,
        fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
      )
    },
    selected = selected,
    onClick = onClick,
    colors =
      NavigationDrawerItemDefaults.colors(
        selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
        selectedIconColor = MaterialTheme.colorScheme.primary,
        selectedTextColor = MaterialTheme.colorScheme.primary,
        unselectedContainerColor = MaterialTheme.colorScheme.background,
        unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
        unselectedTextColor = MaterialTheme.colorScheme.onSurface,
      ),
    modifier = Modifier.padding(horizontal = 12.dp, vertical = 2.dp).testTag("drawer_${item.route}"),
  )
}
