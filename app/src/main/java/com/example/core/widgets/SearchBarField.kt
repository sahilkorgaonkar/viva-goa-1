package com.example.core.widgets

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.Tune
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ui.theme.VivaGoaTheme

@Composable
fun SearchBarField(
  query: String,
  onQueryChange: (String) -> Unit,
  modifier: Modifier = Modifier,
  placeholder: String = stringResource(R.string.search_hint),
  onSearch: (() -> Unit)? = null,
  onFilterClick: (() -> Unit)? = null,
  readOnly: Boolean = false,
  onClick: (() -> Unit)? = null,
  testTag: String = "search_bar_input",
) {
  val extended = VivaGoaTheme.extendedColors
  val containerShape = RoundedCornerShape(28.dp)

  Surface(
    onClick = { onClick?.invoke() },
    enabled = readOnly && onClick != null,
    modifier =
      modifier
        .fillMaxWidth()
        .heightIn(min = 52.dp)
        .shadow(
          elevation = 3.dp,
          shape = containerShape,
          ambientColor = extended.softShadow,
          spotColor = extended.softShadow,
        ),
    shape = containerShape,
    color = MaterialTheme.colorScheme.surface,
    border = BorderStroke(1.dp, extended.subtleBorder),
  ) {
    Row(
      modifier = Modifier.fillMaxWidth().padding(start = 16.dp, end = 6.dp),
      verticalAlignment = Alignment.CenterVertically,
    ) {
      Icon(
        imageVector = Icons.Outlined.Search,
        contentDescription = stringResource(R.string.cd_search_icon),
        tint = MaterialTheme.colorScheme.primary,
        modifier = Modifier.size(22.dp),
      )
      Spacer(modifier = Modifier.width(10.dp))

      Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.CenterStart) {
        if (query.isEmpty()) {
          Text(
            text = placeholder,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
          )
        }
        BasicTextField(
          value = query,
          onValueChange = onQueryChange,
          enabled = !readOnly,
          singleLine = true,
          textStyle =
            MaterialTheme.typography.bodyMedium.copy(color = MaterialTheme.colorScheme.onSurface),
          cursorBrush = SolidColor(MaterialTheme.colorScheme.primary),
          keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
          keyboardActions = KeyboardActions(onSearch = { onSearch?.invoke() }),
          modifier = Modifier.fillMaxWidth().testTag(testTag),
        )
      }

      if (query.isNotEmpty() && !readOnly) {
        IconButton(
          onClick = { onQueryChange("") },
          modifier = Modifier.minimumInteractiveComponentSize().testTag("${testTag}_clear"),
        ) {
          Icon(
            imageVector = Icons.Outlined.Close,
            contentDescription = stringResource(R.string.cd_clear_search),
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.size(20.dp),
          )
        }
      }

      if (onFilterClick != null) {
        IconButton(
          onClick = onFilterClick,
          modifier = Modifier.minimumInteractiveComponentSize().testTag("${testTag}_filter"),
        ) {
          Icon(
            imageVector = Icons.Outlined.Tune,
            contentDescription = "Filter results",
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(20.dp),
          )
        }
      }
    }
  }
}
