package com.example.core.widgets

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WriteReviewBottomSheet(
  onDismiss: () -> Unit,
  onSubmit: (rating: Double, comment: String) -> Unit,
  title: String = stringResource(R.string.food_detail_write_review),
  hint: String = stringResource(R.string.review_hint),
  submitLabel: String = stringResource(R.string.review_submit),
  testTagPrefix: String = "shared_review",
) {
  val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
  var selectedRating by remember { mutableIntStateOf(5) }
  var comment by remember { mutableStateOf("") }

  ModalBottomSheet(
    onDismissRequest = onDismiss,
    sheetState = sheetState,
    containerColor = MaterialTheme.colorScheme.surface,
  ) {
    Column(
      modifier =
        Modifier.fillMaxWidth()
          .navigationBarsPadding()
          .imePadding()
          .padding(horizontal = 20.dp, vertical = 12.dp),
      verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
      Text(
        text = title,
        style = MaterialTheme.typography.titleLarge,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.onSurface,
      )

      RatingStars(
        rating = selectedRating.toDouble(),
        starSize = 30.dp,
        showNumericRating = false,
        onRatingSelected = { selectedRating = it },
        testTagPrefix = "${testTagPrefix}_star",
      )

      OutlinedTextField(
        value = comment,
        onValueChange = { comment = it },
        label = { Text(hint) },
        minLines = 3,
        maxLines = 5,
        shape = MaterialTheme.shapes.medium,
        colors =
          OutlinedTextFieldDefaults.colors(
            focusedBorderColor = MaterialTheme.colorScheme.primary,
            unfocusedBorderColor = MaterialTheme.colorScheme.outline,
          ),
        modifier = Modifier.fillMaxWidth().testTag("${testTagPrefix}_input"),
      )

      Button(
        onClick = { onSubmit(selectedRating.toDouble(), comment) },
        enabled = comment.isNotBlank(),
        shape = RoundedCornerShape(24.dp),
        modifier = Modifier.fillMaxWidth().testTag("${testTagPrefix}_submit"),
      ) {
        Text(text = submitLabel)
      }

      Spacer(modifier = Modifier.height(8.dp))
    }
  }
}
