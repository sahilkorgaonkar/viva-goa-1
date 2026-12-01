package com.example.features.user

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ui.theme.VivaGoaTheme
import kotlinx.coroutines.launch

private data class OnboardingPageData(
  @DrawableRes val imageRes: Int,
  @StringRes val titleRes: Int,
  @StringRes val descRes: Int,
  val badge: String,
)

private val onboardingPages =
  listOf(
    OnboardingPageData(
      imageRes = R.drawable.img_onboard_discover_1795513749413,
      titleRes = R.string.onboarding_title_1,
      descRes = R.string.onboarding_desc_1,
      badge = "HERITAGE & FOOD",
    ),
    OnboardingPageData(
      imageRes = R.drawable.img_onboard_culture_1795513749376,
      titleRes = R.string.onboarding_title_2,
      descRes = R.string.onboarding_desc_2,
      badge = "TRADITIONS & STORIES",
    ),
    OnboardingPageData(
      imageRes = R.drawable.img_onboard_local_1795513750878,
      titleRes = R.string.onboarding_title_3,
      descRes = R.string.onboarding_desc_3,
      badge = "ARTISANS & COMMUNITY",
    ),
  )

@Composable
fun OnboardingScreen(
  onFinishOnboarding: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val extended = VivaGoaTheme.extendedColors
  val pagerState = rememberPagerState(pageCount = { onboardingPages.size })
  val scope = rememberCoroutineScope()
  val isLastPage = pagerState.currentPage == onboardingPages.lastIndex

  Box(
    modifier =
      modifier
        .fillMaxSize()
        .background(MaterialTheme.colorScheme.background)
        .windowInsetsPadding(WindowInsets.statusBars)
        .windowInsetsPadding(WindowInsets.navigationBars),
    contentAlignment = Alignment.Center,
  ) {
    Column(
      modifier = Modifier.widthIn(max = 560.dp).fillMaxSize().padding(horizontal = 24.dp, vertical = 16.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.End,
      ) {
        TextButton(
          onClick = onFinishOnboarding,
          modifier = Modifier.testTag("onboarding_skip_button"),
        ) {
          Text(
            text = stringResource(R.string.onboarding_skip),
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.primary,
          )
        }
      }

      HorizontalPager(
        state = pagerState,
        modifier = Modifier.weight(1f).fillMaxWidth(),
      ) { pageIndex ->
        val page = onboardingPages[pageIndex]
        Column(
          modifier = Modifier.fillMaxSize(),
          horizontalAlignment = Alignment.CenterHorizontally,
          verticalArrangement = Arrangement.Center,
        ) {
          Surface(
            modifier =
              Modifier.fillMaxWidth()
                .aspectRatio(4f / 3f)
                .shadow(
                  elevation = 8.dp,
                  shape = MaterialTheme.shapes.large,
                  ambientColor = extended.softShadow,
                  spotColor = extended.softShadow,
                ),
            shape = MaterialTheme.shapes.large,
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.dp, extended.subtleBorder),
          ) {
            Image(
              painter = painterResource(id = page.imageRes),
              contentDescription = stringResource(page.titleRes),
              contentScale = ContentScale.Crop,
              modifier = Modifier.fillMaxSize(),
            )
          }

          Spacer(modifier = Modifier.height(24.dp))

          Surface(
            shape = CircleShape,
            color = extended.tealContainer,
          ) {
            Text(
              text = page.badge,
              style = MaterialTheme.typography.labelSmall,
              fontWeight = FontWeight.Bold,
              color = extended.onTealContainer,
              modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
            )
          }

          Spacer(modifier = Modifier.height(12.dp))

          Text(
            text = stringResource(page.titleRes),
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground,
            textAlign = TextAlign.Center,
          )

          Spacer(modifier = Modifier.height(10.dp))

          Text(
            text = stringResource(page.descRes),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 8.dp),
          )
        }
      }

      Row(
        modifier = Modifier.padding(vertical = 18.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically,
      ) {
        repeat(onboardingPages.size) { index ->
          val active = index == pagerState.currentPage
          val dotWidth by animateDpAsState(targetValue = if (active) 26.dp else 8.dp, label = "dot_w")
          val dotColor by
            animateColorAsState(
              targetValue =
                if (active) MaterialTheme.colorScheme.primary
                else MaterialTheme.colorScheme.outline,
              label = "dot_color",
            )
          Box(
            modifier =
              Modifier.height(8.dp).width(dotWidth).clip(CircleShape).background(dotColor)
          )
        }
      }

      Button(
        onClick = {
          if (isLastPage) {
            onFinishOnboarding()
          } else {
            scope.launch { pagerState.animateScrollToPage(pagerState.currentPage + 1) }
          }
        },
        shape = RoundedCornerShape(28.dp),
        colors =
          ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.primary,
            contentColor = MaterialTheme.colorScheme.onPrimary,
          ),
        modifier = Modifier.fillMaxWidth().height(54.dp).testTag("onboarding_next_button"),
      ) {
        Text(
          text =
            stringResource(if (isLastPage) R.string.onboarding_finish else R.string.onboarding_next),
          style = MaterialTheme.typography.titleMedium,
          fontWeight = FontWeight.SemiBold,
        )
        Spacer(modifier = Modifier.width(8.dp))
        Icon(
          imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
          contentDescription = null,
        )
      }

      Spacer(modifier = Modifier.height(10.dp))
    }
  }
}
