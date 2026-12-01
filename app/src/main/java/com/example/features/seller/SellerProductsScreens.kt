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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.AddPhotoAlternate
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.Inventory2
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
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
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.core.widgets.EmptyState
import com.example.core.widgets.VivaGoaImage
import com.example.models.SellerCategory
import com.example.models.SellerProduct
import com.example.ui.theme.VivaGoaTheme

@Composable
fun SellerProductsListScreen(
  products: List<SellerProduct>,
  onBack: () -> Unit,
  onAddProduct: () -> Unit,
  onEditProduct: (String) -> Unit,
  onDeleteProduct: (String) -> Unit,
  modifier: Modifier = Modifier,
) {
  BackHandler(onBack = onBack)

  val extended = VivaGoaTheme.extendedColors
  var pendingDeleteProduct by remember { mutableStateOf<SellerProduct?>(null) }

  Box(
    modifier = modifier.fillMaxSize().background(MaterialTheme.colorScheme.background),
    contentAlignment = Alignment.TopCenter,
  ) {
    LazyColumn(
      modifier = Modifier.widthIn(max = 640.dp).fillMaxSize(),
      contentPadding = PaddingValues(top = 14.dp, bottom = 88.dp, start = 16.dp, end = 16.dp),
      verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
      if (products.isEmpty()) {
        item {
          EmptyState(
            icon = Icons.Outlined.Inventory2,
            title = "No products in your store",
            subtitle = "Add your Goan food items, crafts, or heritage spices to start receiving inquiries.",
            actionLabel = stringResource(R.string.seller_products_add),
            onActionClick = onAddProduct,
            testTag = "seller_empty_add_product_btn",
          )
        }
      } else {
        items(items = products, key = { it.id }) { product ->
          Surface(
            modifier = Modifier.fillMaxWidth().testTag("seller_product_card_${product.id}"),
            shape = MaterialTheme.shapes.medium,
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(0.75.dp, extended.subtleBorder),
          ) {
            Row(
              modifier = Modifier.padding(12.dp),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
              if (!product.imageUri.isNullOrBlank()) {
                VivaGoaImage(
                  imageUrl = product.imageUri,
                  contentDescription = product.name,
                  modifier = Modifier.size(72.dp).clip(RoundedCornerShape(12.dp)),
                )
              } else {
                Image(
                  painter = painterResource(product.imageDrawable),
                  contentDescription = product.name,
                  contentScale = ContentScale.Crop,
                  modifier = Modifier.size(72.dp).clip(RoundedCornerShape(12.dp)),
                )
              }

              Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp),
              ) {
                Text(
                  text = product.name,
                  style = MaterialTheme.typography.titleSmall,
                  fontWeight = FontWeight.Bold,
                  color = MaterialTheme.colorScheme.onSurface,
                  maxLines = 1,
                  overflow = TextOverflow.Ellipsis,
                )
                Text(
                  text = "${product.category.label} • Stock: ${product.stock}",
                  style = MaterialTheme.typography.bodySmall,
                  color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Surface(
                  shape = CircleShape,
                  color = extended.marigoldContainer,
                ) {
                  Text(
                    text = "₹${product.priceInr}",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = extended.onMarigoldContainer,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp),
                  )
                }
              }

              IconButton(
                onClick = { onEditProduct(product.id) },
                modifier =
                  Modifier.minimumInteractiveComponentSize()
                    .testTag("seller_edit_product_${product.id}"),
              ) {
                Icon(
                  imageVector = Icons.Outlined.Edit,
                  contentDescription = "Edit ${product.name}",
                  tint = MaterialTheme.colorScheme.primary,
                )
              }

              IconButton(
                onClick = { pendingDeleteProduct = product },
                modifier =
                  Modifier.minimumInteractiveComponentSize()
                    .testTag("seller_delete_product_${product.id}"),
              ) {
                Icon(
                  imageVector = Icons.Outlined.DeleteOutline,
                  contentDescription = "Delete ${product.name}",
                  tint = MaterialTheme.colorScheme.error,
                )
              }
            }
          }
        }
      }
    }

    FloatingActionButton(
      onClick = onAddProduct,
      containerColor = MaterialTheme.colorScheme.primary,
      contentColor = MaterialTheme.colorScheme.onPrimary,
      shape = CircleShape,
      modifier =
        Modifier.align(Alignment.BottomEnd)
          .padding(20.dp)
          .testTag("seller_fab_add_product"),
    ) {
      Icon(
        imageVector = Icons.Outlined.Add,
        contentDescription = stringResource(R.string.seller_products_add),
      )
    }
  }

  val deleteTarget = pendingDeleteProduct
  if (deleteTarget != null) {
    AlertDialog(
      onDismissRequest = { pendingDeleteProduct = null },
      title = { Text(stringResource(R.string.seller_product_delete_title)) },
      text = {
        Text(stringResource(R.string.seller_product_delete_body, deleteTarget.name))
      },
      confirmButton = {
        TextButton(
          onClick = {
            onDeleteProduct(deleteTarget.id)
            pendingDeleteProduct = null
          },
          modifier = Modifier.testTag("seller_confirm_delete_btn"),
        ) {
          Text(
            text = stringResource(R.string.seller_product_delete_confirm),
            color = MaterialTheme.colorScheme.error,
            fontWeight = FontWeight.Bold,
          )
        }
      },
      dismissButton = {
        TextButton(
          onClick = { pendingDeleteProduct = null },
          modifier = Modifier.testTag("seller_cancel_delete_btn"),
        ) {
          Text(stringResource(R.string.seller_product_cancel))
        }
      },
    )
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SellerProductFormScreen(
  existingProduct: SellerProduct?,
  onBack: () -> Unit,
  onSaveProduct: (
    id: String?,
    name: String,
    category: SellerCategory,
    priceInr: Int,
    stock: Int,
    description: String,
    imageUri: String?,
    imageDrawable: Int,
  ) -> Unit,
  modifier: Modifier = Modifier,
) {
  BackHandler(onBack = onBack)

  val extended = VivaGoaTheme.extendedColors
  var name by remember(existingProduct) { mutableStateOf(existingProduct?.name.orEmpty()) }
  var category by remember(existingProduct) {
    mutableStateOf(existingProduct?.category ?: SellerCategory.HOME_KITCHEN)
  }
  var priceText by remember(existingProduct) {
    mutableStateOf(existingProduct?.priceInr?.toString() ?: "")
  }
  var stockText by remember(existingProduct) {
    mutableStateOf(existingProduct?.stock?.toString() ?: "10")
  }
  var description by remember(existingProduct) {
    mutableStateOf(existingProduct?.description.orEmpty())
  }
  var imageUri by remember(existingProduct) { mutableStateOf(existingProduct?.imageUri) }
  val imageDrawable by remember(existingProduct) {
    mutableIntStateOf(
      existingProduct?.imageDrawable ?: R.drawable.img_onboard_local_1795513750878
    )
  }
  var errorText by remember { mutableStateOf<String?>(null) }

  val picker =
    rememberLauncherForActivityResult(ActivityResultContracts.PickVisualMedia()) { uri ->
      if (uri != null) imageUri = uri.toString()
    }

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
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(0.75.dp, extended.subtleBorder),
      ) {
        Row(
          modifier = Modifier.padding(14.dp),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
          if (!imageUri.isNullOrBlank()) {
            VivaGoaImage(
              imageUrl = imageUri.orEmpty(),
              contentDescription = name,
              modifier = Modifier.size(68.dp).clip(RoundedCornerShape(12.dp)),
            )
          } else {
            Image(
              painter = painterResource(imageDrawable),
              contentDescription = name,
              contentScale = ContentScale.Crop,
              modifier = Modifier.size(68.dp).clip(RoundedCornerShape(12.dp)),
            )
          }
          OutlinedButton(
            onClick = {
              picker.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
            },
            shape = RoundedCornerShape(20.dp),
            modifier = Modifier.testTag("product_pick_image_btn"),
          ) {
            Icon(
              imageVector = Icons.Outlined.AddPhotoAlternate,
              contentDescription = null,
              modifier = Modifier.size(18.dp),
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text("Choose Product Photo")
          }
        }
      }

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
            value = name,
            onValueChange = {
              name = it
              errorText = null
            },
            label = { Text(stringResource(R.string.seller_product_name)) },
            singleLine = true,
            shape = MaterialTheme.shapes.medium,
            colors =
              OutlinedTextFieldDefaults.colors(
                focusedBorderColor = MaterialTheme.colorScheme.primary,
                unfocusedBorderColor = MaterialTheme.colorScheme.outline,
              ),
            modifier = Modifier.fillMaxWidth().testTag("product_name_input"),
          )

          FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            SellerCategory.entries.forEach { cat ->
              FilterChip(
                selected = cat == category,
                onClick = { category = cat },
                label = { Text(cat.label) },
                colors =
                  FilterChipDefaults.filterChipColors(
                    selectedContainerColor = MaterialTheme.colorScheme.primary,
                    selectedLabelColor = MaterialTheme.colorScheme.onPrimary,
                  ),
              )
            }
          }

          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
          ) {
            OutlinedTextField(
              value = priceText,
              onValueChange = {
                priceText = it.filter { ch -> ch.isDigit() }
                errorText = null
              },
              label = { Text(stringResource(R.string.seller_product_price)) },
              singleLine = true,
              keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
              shape = MaterialTheme.shapes.medium,
              modifier = Modifier.weight(1f).testTag("product_price_input"),
            )
            OutlinedTextField(
              value = stockText,
              onValueChange = {
                stockText = it.filter { ch -> ch.isDigit() }
                errorText = null
              },
              label = { Text(stringResource(R.string.seller_product_stock)) },
              singleLine = true,
              keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
              shape = MaterialTheme.shapes.medium,
              modifier = Modifier.weight(1f).testTag("product_stock_input"),
            )
          }

          OutlinedTextField(
            value = description,
            onValueChange = { description = it },
            label = { Text(stringResource(R.string.seller_product_desc)) },
            minLines = 3,
            maxLines = 5,
            shape = MaterialTheme.shapes.medium,
            modifier = Modifier.fillMaxWidth().testTag("product_desc_input"),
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
          val price = priceText.toIntOrNull() ?: 0
          val stock = stockText.toIntOrNull() ?: 0
          if (name.isBlank() || price <= 0) {
            errorText = "Please enter a product name and a valid ₹ price."
          } else {
            onSaveProduct(
              existingProduct?.id,
              name,
              category,
              price,
              stock,
              description,
              imageUri,
              imageDrawable,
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
        modifier = Modifier.fillMaxWidth().testTag("product_save_btn"),
      ) {
        Text(
          text = stringResource(R.string.seller_product_save),
          style = MaterialTheme.typography.titleSmall,
          fontWeight = FontWeight.Bold,
        )
      }
    }
  }
}
