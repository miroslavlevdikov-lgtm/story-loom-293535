package app.storyloom.official.ui.composable.screen.onboarding

import androidx.annotation.StringRes
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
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
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import kotlinx.coroutines.launch
import app.storyloom.official.R
import app.storyloom.official.ui.theme.Border
import app.storyloom.official.ui.theme.Muted
import app.storyloom.official.ui.theme.OnSurface
import app.storyloom.official.ui.theme.Primary
import app.storyloom.official.ui.theme.SurfaceVariant
import app.storyloom.official.ui.viewmodel.STRYLOnboardingVM
import org.koin.androidx.compose.koinViewModel

data class OnboardingContent(
    @field:StringRes val titleRes: Int,
    @field:StringRes val descriptionRes: Int,
    val imageUrl: String,
)

private val onboardingPagesContent = listOf(
    OnboardingContent(
        titleRes = R.string.fttzk_page_1_title,
        descriptionRes = R.string.fttzk_page_1_description,
        imageUrl = "https://images.unsplash.com/photo-1481627834876-b7833e8f5570?w=800",
    ),
    OnboardingContent(
        titleRes = R.string.fttzk_page_2_title,
        descriptionRes = R.string.fttzk_page_2_description,
        imageUrl = "https://images.unsplash.com/photo-1466442929976-97f336a657be?w=800",
    ),
    OnboardingContent(
        titleRes = R.string.fttzk_page_3_title,
        descriptionRes = R.string.fttzk_page_3_description,
        imageUrl = "https://images.unsplash.com/photo-1524995997946-a1c2e315a42f?w=800",
    ),
    OnboardingContent(
        titleRes = R.string.fttzk_page_4_title,
        descriptionRes = R.string.fttzk_page_4_description,
        imageUrl = "https://images.unsplash.com/photo-1507842217343-583bb7270b66?w=800",
    ),
)

@Composable
fun OnboardingScreen(
    modifier: Modifier = Modifier,
    viewModel: STRYLOnboardingVM = koinViewModel(),
    onNavigateToHomeScreen: () -> Unit,
) {
    val onboardingSetState by viewModel.onboardingSetState.collectAsState()

    LaunchedEffect(onboardingSetState) {
        if (onboardingSetState) {
            onNavigateToHomeScreen()
        }
    }

    OnboardingScreenContent(
        modifier = modifier,
        onOnboardingComplete = viewModel::setOnboarded,
    )
}

@Composable
private fun OnboardingScreenContent(
    modifier: Modifier = Modifier,
    onOnboardingComplete: () -> Unit,
) {
    val pagerState = rememberPagerState(pageCount = { onboardingPagesContent.size })
    val scope = rememberCoroutineScope()

    Box(modifier = modifier.fillMaxSize()) {
        HorizontalPager(state = pagerState, modifier = Modifier.fillMaxSize()) { page ->
            val content = onboardingPagesContent[page]
            OnboardingPage(content = content)
        }

        // Bottom sheet-style panel with rounded top corners
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter)
                .clip(RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp))
                .background(SurfaceVariant)
                .padding(24.dp),
        ) {
            val content = onboardingPagesContent[pagerState.currentPage]
            Text(
                text = stringResource(content.titleRes),
                style = MaterialTheme.typography.displayLarge.copy(fontSize = 28.sp),
                color = Primary,
                fontWeight = FontWeight.ExtraBold,
            )
            Spacer(Modifier.height(10.dp))
            Text(
                text = stringResource(content.descriptionRes),
                style = MaterialTheme.typography.bodyMedium.copy(fontSize = 14.sp),
                color = Muted,
            )
            Spacer(Modifier.height(24.dp))

            // Pill-shaped page indicator
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Row(horizontalAlignment = Alignment.CenterHorizontally) {
                    repeat(onboardingPagesContent.size) { index ->
                        val isActive = index == pagerState.currentPage
                        Box(
                            modifier = Modifier
                                .padding(end = 8.dp)
                                .height(8.dp)
                                .width(if (isActive) 28.dp else 8.dp)
                                .clip(CircleShape)
                                .background(if (isActive) Primary else Border),
                        )
                    }
                }

                if (pagerState.currentPage < onboardingPagesContent.size - 1) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        OutlinedButton(onClick = onOnboardingComplete) {
                            Text(stringResource(R.string.fttzk_skip_button_title), color = Muted)
                        }
                        Spacer(Modifier.width(10.dp))
                        Button(
                            onClick = { scope.launch { pagerState.animateScrollToPage(pagerState.currentPage + 1) } },
                            colors = ButtonDefaults.buttonColors(containerColor = Primary),
                            shape = RoundedCornerShape(100.dp),
                        ) {
                            Text(stringResource(R.string.fttzk_next_button_title), color = Color.White, fontWeight = FontWeight.SemiBold)
                            Spacer(Modifier.width(6.dp))
                            Icon(
                                Icons.AutoMirrored.Rounded.ArrowForward,
                                contentDescription = null,
                                tint = Color.White,
                                modifier = Modifier.size(18.dp),
                            )
                        }
                    }
                } else {
                    Button(
                        onClick = onOnboardingComplete,
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(containerColor = Primary),
                        shape = RoundedCornerShape(100.dp),
                    ) {
                        Text(
                            stringResource(R.string.fttzk_get_started_button_title).uppercase(),
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.5.sp,
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun OnboardingPage(content: OnboardingContent) {
    Box(modifier = Modifier.fillMaxSize()) {
        AsyncImage(
            model = content.imageUrl,
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.6f)
                .align(Alignment.TopCenter),
            contentScale = ContentScale.Crop,
        )
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.6f)
                .align(Alignment.TopCenter)
                .background(Brush.verticalGradient(listOf(Color.Transparent, OnSurface.copy(alpha = 0.35f)))),
        )
    }
}
