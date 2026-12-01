package com.example.features.food

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.Groups
import androidx.compose.material.icons.outlined.LocalFireDepartment
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.core.widgets.RatingStars
import com.example.core.widgets.SectionHeader
import com.example.models.RecipeItem
import com.example.ui.theme.VivaGoaTheme

@Composable
fun RecipeDetailScreen(
  recipe: RecipeItem,
  onBack: () -> Unit,
  onToggleSaved: () -> Unit,
  onTryIt: () -> Unit,
  modifier: Modifier = Modifier,
) {
  BackHandler(onBack = onBack)

  val extended = VivaGoaTheme.extendedColors
  val checkedIngredients = remember(recipe.id) { mutableStateMapOf<String, Boolean>() }

  Box(
    modifier = modifier.fillMaxSize().background(MaterialTheme.colorScheme.background),
    contentAlignment = Alignment.TopCenter,
  ) {
    LazyColumn(
      modifier = Modifier.widthIn(max = 620.dp).fillMaxSize(),
      contentPadding = PaddingValues(bottom = 32.dp),
      verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
      // Hero Image
      item {
        Image(
          painter = painterResource(id = recipe.drawableRes),
          contentDescription = recipe.title,
          contentScale = ContentScale.Crop,
          modifier = Modifier.fillMaxWidth().aspectRatio(16f / 10f),
        )
      }

      // Header Card: Title, Author, Rating, Meta Badges, Save & Try It Buttons
      item {
        Surface(
          modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
          shape = MaterialTheme.shapes.large,
          color = MaterialTheme.colorScheme.surface,
          border = BorderStroke(0.75.dp, extended.subtleBorder),
        ) {
          Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
          ) {
            Text(
              text = recipe.title,
              style = MaterialTheme.typography.headlineSmall,
              fontWeight = FontWeight.Bold,
              color = MaterialTheme.colorScheme.onSurface,
            )

            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Text(
                text = "${stringResource(R.string.recipe_by_author, recipe.authorName)} · ${recipe.authorHandle}",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary,
              )
            }

            RatingStars(
              rating = recipe.rating,
              reviewCount = recipe.reviewCount,
              starSize = 18.dp,
            )

            Text(
              text = recipe.description,
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )

            // Prep, Cook, Servings strip
            Row(
              modifier = Modifier.fillMaxWidth().padding(top = 4.dp),
              horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
              RecipeMetaChip(
                icon = Icons.Outlined.Schedule,
                label = "Prep ${recipe.prepTime}",
                modifier = Modifier.weight(1f),
              )
              RecipeMetaChip(
                icon = Icons.Outlined.LocalFireDepartment,
                label = "Cook ${recipe.cookTime}",
                modifier = Modifier.weight(1f),
              )
              RecipeMetaChip(
                icon = Icons.Outlined.Groups,
                label = recipe.servings,
                modifier = Modifier.weight(1f),
              )
            }

            // Save Recipe & Try It Buttons
            Row(
              modifier = Modifier.fillMaxWidth().padding(top = 6.dp),
              horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
              OutlinedButton(
                onClick = onToggleSaved,
                shape = RoundedCornerShape(24.dp),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary),
                modifier = Modifier.weight(1f).height(48.dp).testTag("recipe_save_btn"),
              ) {
                Icon(
                  imageVector =
                    if (recipe.isSaved) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
                  contentDescription = null,
                  tint = MaterialTheme.colorScheme.primary,
                  modifier = Modifier.size(18.dp),
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                  text =
                    stringResource(
                      if (recipe.isSaved) R.string.recipe_saved_btn else R.string.recipe_save_btn
                    ),
                  style = MaterialTheme.typography.labelLarge,
                  color = MaterialTheme.colorScheme.primary,
                )
              }

              Button(
                onClick = onTryIt,
                shape = RoundedCornerShape(24.dp),
                colors =
                  ButtonDefaults.buttonColors(
                    containerColor =
                      if (recipe.hasTried) extended.teal else MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary,
                  ),
                modifier = Modifier.weight(1f).height(48.dp).testTag("recipe_try_it_btn"),
              ) {
                Icon(
                  imageVector = Icons.Outlined.CheckCircle,
                  contentDescription = null,
                  modifier = Modifier.size(18.dp),
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                  text =
                    stringResource(
                      if (recipe.hasTried) R.string.recipe_tried_btn else R.string.recipe_try_btn
                    ) + " (${recipe.triedCount})",
                  style = MaterialTheme.typography.labelLarge,
                )
              }
            }
          }
        }
      }

      // Ingredients List
      item {
        SectionHeader(
          title = stringResource(R.string.recipe_ingredients),
          subtitle = "Tap items to check off as you prep",
        )
      }

      item {
        Surface(
          modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
          shape = MaterialTheme.shapes.large,
          color = MaterialTheme.colorScheme.surface,
          border = BorderStroke(0.75.dp, extended.subtleBorder),
        ) {
          Column(modifier = Modifier.padding(vertical = 6.dp)) {
            recipe.ingredients.forEach { ingredient ->
              val checked = checkedIngredients[ingredient.id] == true
              Row(
                modifier =
                  Modifier.fillMaxWidth()
                    .clickable { checkedIngredients[ingredient.id] = !checked }
                    .padding(horizontal = 12.dp, vertical = 6.dp)
                    .testTag("recipe_ingredient_${ingredient.id}"),
                verticalAlignment = Alignment.CenterVertically,
              ) {
                Checkbox(
                  checked = checked,
                  onCheckedChange = { checkedIngredients[ingredient.id] = it },
                  colors =
                    CheckboxDefaults.colors(
                      checkedColor = extended.teal,
                      checkmarkColor = MaterialTheme.colorScheme.onSecondary,
                    ),
                )
                Text(
                  text = ingredient.name,
                  style = MaterialTheme.typography.bodyMedium,
                  textDecoration = if (checked) TextDecoration.LineThrough else TextDecoration.None,
                  color =
                    if (checked) MaterialTheme.colorScheme.onSurfaceVariant
                    else MaterialTheme.colorScheme.onSurface,
                  modifier = Modifier.weight(1f),
                )
                Text(
                  text = ingredient.quantity,
                  style = MaterialTheme.typography.labelMedium,
                  fontWeight = FontWeight.SemiBold,
                  color = MaterialTheme.colorScheme.primary,
                  modifier = Modifier.padding(end = 6.dp),
                )
              }
            }
          }
        }
      }

      // Numbered Steps
      item {
        SectionHeader(title = stringResource(R.string.recipe_steps))
      }

      items(items = recipe.steps, key = { it.stepNumber }) { step ->
        Surface(
          modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
          shape = MaterialTheme.shapes.medium,
          color = MaterialTheme.colorScheme.surface,
          border = BorderStroke(0.75.dp, extended.subtleBorder),
        ) {
          Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.Top,
          ) {
            Box(
              modifier =
                Modifier.size(32.dp)
                  .clip(CircleShape)
                  .background(MaterialTheme.colorScheme.primary),
              contentAlignment = Alignment.Center,
            ) {
              Text(
                text = step.stepNumber.toString(),
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onPrimary,
              )
            }
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
              Text(
                text = step.title,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface,
              )
              Text(
                text = step.instruction,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
            }
          }
        }
      }
    }
  }
}

@Composable
private fun RecipeMetaChip(
  icon: androidx.compose.ui.graphics.vector.ImageVector,
  label: String,
  modifier: Modifier = Modifier,
) {
  Surface(
    modifier = modifier,
    shape = RoundedCornerShape(12.dp),
    color = MaterialTheme.colorScheme.background,
  ) {
    Row(
      modifier = Modifier.padding(horizontal = 8.dp, vertical = 8.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.Center,
    ) {
      Icon(
        imageVector = icon,
        contentDescription = null,
        tint = MaterialTheme.colorScheme.primary,
        modifier = Modifier.size(15.dp),
      )
      Spacer(modifier = Modifier.width(4.dp))
      Text(
        text = label,
        style = MaterialTheme.typography.labelSmall,
        fontWeight = FontWeight.SemiBold,
        color = MaterialTheme.colorScheme.onSurface,
        maxLines = 1,
      )
    }
  }
}
