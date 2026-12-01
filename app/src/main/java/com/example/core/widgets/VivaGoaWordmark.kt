package com.example.core.widgets

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import com.example.R
import com.example.ui.theme.VivaGoaWordmarkStyle

@Composable
fun VivaGoaWordmark(
  modifier: Modifier = Modifier,
  color: Color = MaterialTheme.colorScheme.primary,
  style: TextStyle = VivaGoaWordmarkStyle,
  showTagline: Boolean = false,
  taglineColor: Color = MaterialTheme.colorScheme.onSurfaceVariant,
  alignment: Alignment.Horizontal = Alignment.Start,
) {
  Column(modifier = modifier, horizontalAlignment = alignment) {
    Text(text = stringResource(R.string.app_name), style = style, color = color, maxLines = 1)
    if (showTagline) {
      Text(
        text = stringResource(R.string.app_tagline),
        style = MaterialTheme.typography.bodySmall,
        color = taglineColor,
        textAlign = if (alignment == Alignment.CenterHorizontally) TextAlign.Center else TextAlign.Start,
      )
    }
  }
}
