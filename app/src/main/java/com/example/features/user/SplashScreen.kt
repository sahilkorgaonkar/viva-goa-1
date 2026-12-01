package com.example.features.user

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.core.widgets.VivaGoaWordmark
import com.example.ui.theme.VivaGoaTheme
import com.example.ui.theme.VivaGoaWordmarkStyle

@Composable
fun SplashScreen(
  onGetStarted: () -> Unit,
  onLoginClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val extended = VivaGoaTheme.extendedColors
  var visible by remember { mutableStateOf(false) }

  LaunchedEffect(Unit) { visible = true }

  Box(modifier = modifier.fillMaxSize().background(extended.sunsetDeep)) {
    Image(
      painter = painterResource(id = R.drawable.img_splash_sunset_1795513749378),
      contentDescription = stringResource(R.string.app_name),
      contentScale = ContentScale.Crop,
      modifier = Modifier.fillMaxSize(),
    )

    Box(
      modifier =
        Modifier.fillMaxSize()
          .background(
            Brush.verticalGradient(
              colors =
                listOf(
                  extended.sunsetDeep.copy(alpha = 0.72f),
                  extended.sunsetMid.copy(alpha = 0.45f),
                  extended.sunsetDeep.copy(alpha = 0.92f),
                )
            )
          )
    )

    Column(
      modifier =
        Modifier.fillMaxSize()
          .windowInsetsPadding(WindowInsets.statusBars)
          .windowInsetsPadding(WindowInsets.navigationBars)
          .padding(horizontal = 24.dp, vertical = 28.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
      verticalArrangement = Arrangement.SpaceBetween,
    ) {
      Spacer(modifier = Modifier.height(12.dp))

      AnimatedVisibility(
        visible = visible,
        enter = fadeIn(tween(550)) + slideInVertically(tween(550)) { it / 6 },
      ) {
        Column(
          modifier = Modifier.widthIn(max = 460.dp),
          horizontalAlignment = Alignment.CenterHorizontally,
          verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
          Surface(
            shape = CircleShape,
            color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.14f),
            border = BorderStroke(1.dp, extended.marigold.copy(alpha = 0.55f)),
            modifier = Modifier.size(84.dp),
          ) {
            Image(
              painter = painterResource(id = R.drawable.viva_goa_icon_1795499702486),
              contentDescription = stringResource(R.string.app_name),
              contentScale = ContentScale.Crop,
              modifier = Modifier.fillMaxSize().clip(CircleShape),
            )
          }

          VivaGoaWordmark(
            color = MaterialTheme.colorScheme.onPrimary,
            style = VivaGoaWordmarkStyle.copy(fontSize = 54.sp, lineHeight = 60.sp),
            alignment = Alignment.CenterHorizontally,
          )

          Text(
            text = stringResource(R.string.app_tagline),
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.92f),
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 12.dp),
          )
        }
      }

      Column(
        modifier = Modifier.widthIn(max = 440.dp).fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(10.dp),
      ) {
        Button(
          onClick = onGetStarted,
          shape = RoundedCornerShape(28.dp),
          colors =
            ButtonDefaults.buttonColors(
              containerColor = MaterialTheme.colorScheme.primary,
              contentColor = MaterialTheme.colorScheme.onPrimary,
            ),
          modifier = Modifier.fillMaxWidth().height(54.dp).testTag("splash_get_started_button"),
        ) {
          Text(
            text = stringResource(R.string.splash_get_started),
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold,
          )
        }

        TextButton(
          onClick = onLoginClick,
          modifier = Modifier.fillMaxWidth().height(48.dp).testTag("splash_login_button"),
        ) {
          Text(
            text = stringResource(R.string.splash_already_account),
            style = MaterialTheme.typography.labelLarge,
            color = extended.marigold,
          )
        }
      }
    }
  }
}
