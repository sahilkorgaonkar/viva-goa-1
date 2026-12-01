package com.example.features.user

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Public
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.core.widgets.VivaGoaWordmark
import com.example.ui.theme.VivaGoaTheme
import kotlinx.coroutines.launch

@Composable
fun AuthScreen(
  authError: String?,
  onClearError: () -> Unit,
  onLogin: (identifier: String, password: String) -> Boolean,
  onSignUp: (name: String, village: String, identifier: String, password: String) -> Boolean,
  onSocialLogin: (provider: String) -> Unit,
  onAuthSuccess: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val extended = VivaGoaTheme.extendedColors
  val snackbarHostState = remember { SnackbarHostState() }
  val scope = rememberCoroutineScope()

  var selectedTab by remember { mutableIntStateOf(0) } // 0 = Login, 1 = Sign Up
  var fullName by remember { mutableStateOf("") }
  var village by remember { mutableStateOf("") }
  var identifier by remember { mutableStateOf("maria.fernandes@vivagoa.in") }
  var password by remember { mutableStateOf("goa12345") }
  var passwordVisible by remember { mutableStateOf(false) }

  var showForgotDialog by remember { mutableStateOf(false) }
  var forgotInput by remember { mutableStateOf("") }

  Scaffold(
    modifier = modifier.fillMaxSize(),
    containerColor = MaterialTheme.colorScheme.background,
    snackbarHost = { SnackbarHost(snackbarHostState) },
  ) { innerPadding ->
    Box(
      modifier =
        Modifier.fillMaxSize()
          .padding(innerPadding)
          .windowInsetsPadding(WindowInsets.statusBars)
          .windowInsetsPadding(WindowInsets.navigationBars)
          .imePadding(),
      contentAlignment = Alignment.Center,
    ) {
      Column(
        modifier =
          Modifier.widthIn(max = 500.dp)
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
      ) {
        VivaGoaWordmark(
          color = MaterialTheme.colorScheme.primary,
          alignment = Alignment.CenterHorizontally,
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
          text = stringResource(R.string.auth_welcome_title),
          style = MaterialTheme.typography.headlineSmall,
          fontWeight = FontWeight.Bold,
          color = MaterialTheme.colorScheme.onBackground,
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
          text = stringResource(R.string.auth_welcome_subtitle),
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
          textAlign = TextAlign.Center,
        )

        Spacer(modifier = Modifier.height(20.dp))

        Surface(
          modifier =
            Modifier.fillMaxWidth()
              .shadow(
                elevation = 6.dp,
                shape = MaterialTheme.shapes.large,
                ambientColor = extended.softShadow,
                spotColor = extended.softShadow,
              ),
          shape = MaterialTheme.shapes.large,
          color = MaterialTheme.colorScheme.surface,
          border = BorderStroke(0.75.dp, extended.subtleBorder),
        ) {
          Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
          ) {
            // Segmented Tabs: Login | Sign Up
            Surface(
              shape = RoundedCornerShape(24.dp),
              color = MaterialTheme.colorScheme.background,
              modifier = Modifier.fillMaxWidth(),
            ) {
              Row(modifier = Modifier.padding(4.dp)) {
                AuthTabButton(
                  label = stringResource(R.string.auth_tab_login),
                  selected = selectedTab == 0,
                  onClick = {
                    selectedTab = 0
                    onClearError()
                  },
                  modifier = Modifier.weight(1f).testTag("auth_login_tab"),
                )
                AuthTabButton(
                  label = stringResource(R.string.auth_tab_signup),
                  selected = selectedTab == 1,
                  onClick = {
                    selectedTab = 1
                    onClearError()
                  },
                  modifier = Modifier.weight(1f).testTag("auth_signup_tab"),
                )
              }
            }

            AnimatedVisibility(visible = selectedTab == 1) {
              Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedTextField(
                  value = fullName,
                  onValueChange = {
                    fullName = it
                    onClearError()
                  },
                  label = { Text(stringResource(R.string.auth_label_name)) },
                  leadingIcon = {
                    Icon(imageVector = Icons.Outlined.Person, contentDescription = null)
                  },
                  singleLine = true,
                  shape = MaterialTheme.shapes.small,
                  colors = authFieldColors(),
                  modifier = Modifier.fillMaxWidth().testTag("auth_name_input"),
                )

                OutlinedTextField(
                  value = village,
                  onValueChange = { village = it },
                  label = { Text(stringResource(R.string.auth_label_village)) },
                  leadingIcon = {
                    Icon(imageVector = Icons.Outlined.LocationOn, contentDescription = null)
                  },
                  singleLine = true,
                  shape = MaterialTheme.shapes.small,
                  colors = authFieldColors(),
                  modifier = Modifier.fillMaxWidth().testTag("auth_village_input"),
                )
              }
            }

            OutlinedTextField(
              value = identifier,
              onValueChange = {
                identifier = it
                onClearError()
              },
              label = { Text(stringResource(R.string.auth_label_email_phone)) },
              leadingIcon = { Icon(imageVector = Icons.Outlined.Email, contentDescription = null) },
              singleLine = true,
              keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
              shape = MaterialTheme.shapes.small,
              colors = authFieldColors(),
              modifier = Modifier.fillMaxWidth().testTag("auth_identifier_input"),
            )

            OutlinedTextField(
              value = password,
              onValueChange = {
                password = it
                onClearError()
              },
              label = { Text(stringResource(R.string.auth_label_password)) },
              leadingIcon = { Icon(imageVector = Icons.Outlined.Lock, contentDescription = null) },
              trailingIcon = {
                IconButton(
                  onClick = { passwordVisible = !passwordVisible },
                  modifier =
                    Modifier.minimumInteractiveComponentSize().testTag("auth_password_toggle"),
                ) {
                  Icon(
                    imageVector =
                      if (passwordVisible) Icons.Outlined.VisibilityOff
                      else Icons.Outlined.Visibility,
                    contentDescription =
                      stringResource(
                        if (passwordVisible) R.string.auth_toggle_password_hide
                        else R.string.auth_toggle_password_show
                      ),
                  )
                }
              },
              visualTransformation =
                if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
              singleLine = true,
              keyboardOptions =
                KeyboardOptions(keyboardType = KeyboardType.Password, imeAction = ImeAction.Done),
              shape = MaterialTheme.shapes.small,
              colors = authFieldColors(),
              modifier = Modifier.fillMaxWidth().testTag("auth_password_input"),
            )

            if (!authError.isNullOrBlank()) {
              Surface(
                shape = MaterialTheme.shapes.small,
                color = MaterialTheme.colorScheme.errorContainer,
              ) {
                Text(
                  text = authError,
                  style = MaterialTheme.typography.bodySmall,
                  color = MaterialTheme.colorScheme.error,
                  modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 8.dp),
                )
              }
            }

            if (selectedTab == 0) {
              Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                TextButton(
                  onClick = {
                    forgotInput = identifier
                    showForgotDialog = true
                  },
                  modifier = Modifier.testTag("auth_forgot_password_button"),
                ) {
                  Text(
                    text = stringResource(R.string.auth_forgot_password),
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary,
                  )
                }
              }
            }

            Button(
              onClick = {
                val success =
                  if (selectedTab == 0) {
                    onLogin(identifier, password)
                  } else {
                    onSignUp(fullName, village, identifier, password)
                  }
                if (success) onAuthSuccess()
              },
              shape = RoundedCornerShape(28.dp),
              colors =
                ButtonDefaults.buttonColors(
                  containerColor = MaterialTheme.colorScheme.primary,
                  contentColor = MaterialTheme.colorScheme.onPrimary,
                ),
              modifier = Modifier.fillMaxWidth().height(52.dp).testTag("auth_submit_button"),
            ) {
              Text(
                text =
                  stringResource(
                    if (selectedTab == 0) R.string.auth_btn_login else R.string.auth_btn_signup
                  ),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
              )
            }

            Row(
              modifier = Modifier.fillMaxWidth().padding(vertical = 2.dp),
              verticalAlignment = Alignment.CenterVertically,
            ) {
              HorizontalDivider(modifier = Modifier.weight(1f), color = extended.subtleBorder)
              Text(
                text = stringResource(R.string.auth_or_continue),
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(horizontal = 10.dp),
              )
              HorizontalDivider(modifier = Modifier.weight(1f), color = extended.subtleBorder)
            }

            OutlinedButton(
              onClick = {
                onSocialLogin("Google")
                onAuthSuccess()
              },
              shape = RoundedCornerShape(28.dp),
              border = BorderStroke(1.dp, extended.subtleBorder),
              modifier = Modifier.fillMaxWidth().height(48.dp).testTag("auth_google_button"),
            ) {
              Box(
                modifier =
                  Modifier.size(22.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primaryContainer),
                contentAlignment = Alignment.Center,
              ) {
                Text(
                  text = "G",
                  style = MaterialTheme.typography.labelMedium,
                  fontWeight = FontWeight.Bold,
                  color = MaterialTheme.colorScheme.primary,
                )
              }
              Spacer(modifier = Modifier.width(10.dp))
              Text(
                text = stringResource(R.string.auth_google),
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurface,
              )
            }

            OutlinedButton(
              onClick = {
                onSocialLogin("Facebook")
                onAuthSuccess()
              },
              shape = RoundedCornerShape(28.dp),
              border = BorderStroke(1.dp, extended.subtleBorder),
              modifier = Modifier.fillMaxWidth().height(48.dp).testTag("auth_facebook_button"),
            ) {
              Box(
                modifier =
                  Modifier.size(22.dp)
                    .clip(CircleShape)
                    .background(extended.tealContainer),
                contentAlignment = Alignment.Center,
              ) {
                Icon(
                  imageVector = Icons.Outlined.Public,
                  contentDescription = null,
                  tint = extended.teal,
                  modifier = Modifier.size(14.dp),
                )
              }
              Spacer(modifier = Modifier.width(10.dp))
              Text(
                text = stringResource(R.string.auth_facebook),
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurface,
              )
            }
          }
        }
      }
    }
  }

  if (showForgotDialog) {
    val sentFormat = stringResource(R.string.auth_forgot_sent)
    AlertDialog(
      onDismissRequest = { showForgotDialog = false },
      containerColor = MaterialTheme.colorScheme.surface,
      title = {
        Text(
          text = stringResource(R.string.auth_forgot_title),
          style = MaterialTheme.typography.titleLarge,
          fontWeight = FontWeight.Bold,
        )
      },
      text = {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
          Text(
            text = stringResource(R.string.auth_forgot_message),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
          OutlinedTextField(
            value = forgotInput,
            onValueChange = { forgotInput = it },
            label = { Text(stringResource(R.string.auth_label_email_phone)) },
            singleLine = true,
            shape = MaterialTheme.shapes.small,
            colors = authFieldColors(),
            modifier = Modifier.fillMaxWidth().testTag("forgot_password_input"),
          )
        }
      },
      confirmButton = {
        Button(
          onClick = {
            val target = forgotInput.trim().ifBlank { "your account" }
            showForgotDialog = false
            scope.launch {
              snackbarHostState.showSnackbar(String.format(sentFormat, target))
            }
          },
          shape = RoundedCornerShape(24.dp),
          modifier = Modifier.testTag("forgot_password_send"),
        ) {
          Text(stringResource(R.string.auth_forgot_send))
        }
      },
      dismissButton = {
        TextButton(onClick = { showForgotDialog = false }) {
          Text(stringResource(R.string.auth_forgot_cancel))
        }
      },
    )
  }
}

@Composable
private fun AuthTabButton(
  label: String,
  selected: Boolean,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  Surface(
    onClick = onClick,
    shape = RoundedCornerShape(20.dp),
    color =
      if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.background,
    modifier = modifier.height(42.dp),
  ) {
    Box(contentAlignment = Alignment.Center) {
      Text(
        text = label,
        style = MaterialTheme.typography.labelLarge,
        fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
        color =
          if (selected) MaterialTheme.colorScheme.onPrimary
          else MaterialTheme.colorScheme.onSurfaceVariant,
      )
    }
  }
}

@Composable
private fun authFieldColors() =
  OutlinedTextFieldDefaults.colors(
    focusedBorderColor = MaterialTheme.colorScheme.primary,
    unfocusedBorderColor = VivaGoaTheme.extendedColors.subtleBorder,
    focusedLabelColor = MaterialTheme.colorScheme.primary,
    cursorColor = MaterialTheme.colorScheme.primary,
  )
