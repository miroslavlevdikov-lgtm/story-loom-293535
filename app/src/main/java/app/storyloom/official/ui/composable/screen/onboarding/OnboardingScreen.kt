package app.storyloom.official.ui.composable.screen.onboarding

import androidx.annotation.DrawableRes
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
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import kotlinx.coroutines.launch
import app.storyloom.official.R
import app.storyloom.official.ui.theme.Background
import app.storyloom.official.ui.theme.Border
import app.storyloom.official.ui.theme.Muted
import app.storyloom.official.ui.theme.OnSurface
import app.storyloom.official.ui.theme.Primary
import app.storyloom.official.ui.theme.Surface
import app.storyloom.official.ui.viewmodel.STRYLOnboardingVM
import org.koin.androidx.compose.koinViewModel

data class OnboardingContent(
    @field:StringRes val titleRes: Int,
    @field:StringRes val descriptionRes: Int,
    @field:DrawableRes val imageRes: Int,
)

private val onboardingPagesContent = listOf(
    OnboardingContent(
        titleRes = R.string.fttzk_page_1_title,
        descriptionRes = R.string.fttzk_page_1_description,
        imageRes = R.drawable.onboarding_1,
    ),
    OnboardingContent(
        titleRes = R.string.fttzk_page_2_title,
        descriptionRes = R.string.fttzk_page_2_description,
        imageRes = R.drawable.onboarding_2,
    ),
    OnboardingContent(
        titleRes = R.string.fttzk_page_3_title,
        descriptionRes = R.string.fttzk_page_3_description,
        imageRes = R.drawable.onboarding_3,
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

        // Top text overlay area with navigation
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter)
                .background(Surface.copy(alpha = 0.95f))
                .padding(24.dp),
        ) {
            val content = onboardingPagesContent[pagerState.currentPage]
            Text(
                text = stringResource(content.titleRes),
                style = MaterialTheme.typography.displayLarge.copy(fontSize = 26.sp),
                color = Primary,
                fontWeight = FontWeight.Bold,
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text = stringResource(content.descriptionRes),
                style = MaterialTheme.typography.bodyMedium.copy(fontSize = 15.sp),
                color = Muted,
            )
            Spacer(Modifier.height(20.dp))

            // Dots
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Row {
                    repeat(onboardingPagesContent.size) { index ->
                        Box(
                            modifier = Modifier
                                .padding(end = 6.dp)
                                .size(if (index == pagerState.currentPage) 10.dp else 7.dp)
                                .clip(CircleShape)
                                .background(if (index == pagerState.currentPage) Primary else Border),
                        )
                    }
                }

                if (pagerState.currentPage < onboardingPagesContent.size - 1) {
                    Row {
                        TextButton(onClick = onOnboardingComplete) {
                            Text("Skip", color = Muted)
                        }
                        Button(
                            onClick = { scope.launch { pagerState.animateScrollToPage(pagerState.currentPage + 1) } },
                            colors = ButtonDefaults.buttonColors(containerColor = Primary),
                            shape = RoundedCornerShape(100.dp),
                        ) {
                            Text(stringResource(R.string.fttzk_next_button_title), color = Color.White)
                        }
                    }
                } else {
                    Button(
                        onClick = onOnboardingComplete,
                        colors = ButtonDefaults.buttonColors(containerColor = Primary),
                        shape = RoundedCornerShape(100.dp),
                    ) {
                        Text("Get Started", color = Color.White)
                    }
                }
            }
            Spacer(Modifier.height(8.dp))
        }
    }
}

@Composable
private fun OnboardingPage(content: OnboardingContent) {
    Box(modifier = Modifier.fillMaxSize()) {
        AsyncImage(
            model = content.imageRes,
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.65f)
                .align(Alignment.BottomCenter),
            contentScale = ContentScale.Crop,
        )
    }
}
