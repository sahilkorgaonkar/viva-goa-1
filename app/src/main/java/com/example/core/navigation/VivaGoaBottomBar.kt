package com.example.core.navigation

import androidx.annotation.StringRes
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ui.theme.VivaGoaTheme

data class BottomTabItem(
  val route: String,
  @StringRes val labelRes: Int,
  val selectedIcon: ImageVector,
  val unselectedIcon: ImageVector,
  val testTag: String,
  val isCreateButton: Boolean = false,
)

val vivaGoaBottomTabs =
  listOf(
    BottomTabItem(
      route = AppRoutes.HOME,
      labelRes = R.string.nav_home,
      selectedIcon = Icons.Filled.Home,
      unselectedIcon = Icons.Outlined.Home,
      testTag = "bottom_tab_home",
    ),
    BottomTabItem(
      route = AppRoutes.SEARCH,
      labelRes = R.string.nav_search,
      selectedIcon = Icons.Filled.Search,
      unselectedIcon = Icons.Outlined.Search,
      testTag = "bottom_tab_search",
    ),
    BottomTabItem(
      route = AppRoutes.CREATE_POST,
      labelRes = R.string.nav_create,
      selectedIcon = Icons.Rounded.Add,
      unselectedIcon = Icons.Rounded.Add,
      testTag = "bottom_tab_create",
      isCreateButton = true,
    ),
    BottomTabItem(
      route = AppRoutes.NOTIFICATIONS,
      labelRes = R.string.nav_notifications,
      selectedIcon = Icons.Filled.Notifications,
      unselectedIcon = Icons.Outlined.Notifications,
      testTag = "bottom_tab_notifications",
    ),
    BottomTabItem(
      route = AppRoutes.PROFILE,
      labelRes = R.string.nav_profile,
      selectedIcon = Icons.Filled.Person,
      unselectedIcon = Icons.Outlined.Person,
      testTag = "bottom_tab_profile",
    ),
  )

@Composable
fun VivaGoaBottomBar(
  currentRoute: String?,
  unreadNotifications: Int,
  onNavigateTab: (String) -> Unit,
  modifier: Modifier = Modifier,
) {
  val extended = VivaGoaTheme.extendedColors

  Surface(
    modifier =
      modifier
        .fillMaxWidth()
        .shadow(
          elevation = 10.dp,
          ambientColor = extended.softShadow,
          spotColor = extended.softShadow,
        ),
    color = MaterialTheme.colorScheme.surface,
  ) {
    Column(modifier = Modifier.windowInsetsPadding(WindowInsets.navigationBars)) {
      HorizontalDivider(thickness = 0.75.dp, color = extended.subtleBorder)
      Row(
        modifier = Modifier.fillMaxWidth().height(68.dp).padding(horizontal = 6.dp),
        horizontalArrangement = Arrangement.SpaceAround,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        vivaGoaBottomTabs.forEach { tab ->
          val selected = currentRoute == tab.route
          if (tab.isCreateButton) {
            Box(
              modifier = Modifier.weight(1f),
              contentAlignment = Alignment.Center,
            ) {
              FloatingActionButton(
                onClick = { onNavigateTab(tab.route) },
                shape = CircleShape,
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary,
                elevation = FloatingActionButtonDefaults.elevation(defaultElevation = 4.dp),
                modifier = Modifier.size(48.dp).testTag(tab.testTag),
              ) {
                Icon(
                  imageVector = tab.selectedIcon,
                  contentDescription = stringResource(tab.labelRes),
                  modifier = Modifier.size(26.dp),
                )
              }
            }
          } else {
            val label = stringResource(tab.labelRes)
            val interactionSource = remember { MutableInteractionSource() }
            Column(
              modifier =
                Modifier.weight(1f)
                  .minimumInteractiveComponentSize()
                  .clip(MaterialTheme.shapes.small)
                  .clickable(
                    interactionSource = interactionSource,
                    indication = ripple(bounded = true),
                    onClick = { onNavigateTab(tab.route) },
                  )
                  .padding(vertical = 6.dp)
                  .testTag(tab.testTag),
              horizontalAlignment = Alignment.CenterHorizontally,
              verticalArrangement = Arrangement.Center,
            ) {
              Box(contentAlignment = Alignment.TopEnd) {
                Icon(
                  imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                  contentDescription = label,
                  tint =
                    if (selected) MaterialTheme.colorScheme.primary
                    else MaterialTheme.colorScheme.onSurfaceVariant,
                  modifier = Modifier.size(24.dp),
                )
                if (tab.route == AppRoutes.NOTIFICATIONS && unreadNotifications > 0) {
                  Box(
                    modifier =
                      Modifier.offset(x = 2.dp, y = (-1).dp)
                        .size(8.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.error)
                  )
                }
              }
              Spacer(modifier = Modifier.height(2.dp))
              Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                color =
                  if (selected) MaterialTheme.colorScheme.primary
                  else MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
              )
            }
          }
        }
      }
    }
  }
}

@Composable
fun VivaGoaNavigationRail(
  currentRoute: String?,
  unreadNotifications: Int,
  onNavigateTab: (String) -> Unit,
  modifier: Modifier = Modifier,
) {
  NavigationRail(
    modifier = modifier,
    containerColor = MaterialTheme.colorScheme.surface,
    header = {
      FloatingActionButton(
        onClick = { onNavigateTab(AppRoutes.CREATE_POST) },
        shape = CircleShape,
        containerColor = MaterialTheme.colorScheme.primary,
        contentColor = MaterialTheme.colorScheme.onPrimary,
        modifier = Modifier.padding(top = 8.dp).testTag("rail_create_button"),
      ) {
        Icon(
          imageVector = Icons.Rounded.Add,
          contentDescription = stringResource(R.string.nav_create),
        )
      }
    },
  ) {
    vivaGoaBottomTabs
      .filterNot { it.isCreateButton }
      .forEach { tab ->
        val selected = currentRoute == tab.route
        val label = stringResource(tab.labelRes)
        NavigationRailItem(
          selected = selected,
          onClick = { onNavigateTab(tab.route) },
          icon = {
            Box(contentAlignment = Alignment.TopEnd) {
              Icon(
                imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                contentDescription = label,
              )
              if (tab.route == AppRoutes.NOTIFICATIONS && unreadNotifications > 0) {
                Box(
                  modifier =
                    Modifier.size(8.dp)
                      .clip(CircleShape)
                      .background(MaterialTheme.colorScheme.error)
                )
              }
            }
          },
          label = { Text(label) },
          colors =
            NavigationRailItemDefaults.colors(
              selectedIconColor = MaterialTheme.colorScheme.primary,
              selectedTextColor = MaterialTheme.colorScheme.primary,
              indicatorColor = MaterialTheme.colorScheme.primaryContainer,
              unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
              unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant,
            ),
          modifier = Modifier.testTag("rail_${tab.route}"),
        )
      }
  }
}
