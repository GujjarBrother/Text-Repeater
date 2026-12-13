package com.example.textrepeaterapp.presentation.quickReplies

import android.annotation.SuppressLint
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import com.example.textrepeaterapp.R
import com.example.textrepeaterapp.core.utils.Color000000
import com.example.textrepeaterapp.core.utils.Color2FB042
import com.example.textrepeaterapp.core.utils.Color777777
import com.example.textrepeaterapp.core.utils.Color7C7C7C
import com.example.textrepeaterapp.core.utils.ColorF3F2F7
import com.example.textrepeaterapp.core.utils.ColorF4F2FA
import com.example.textrepeaterapp.core.utils.ColorFFFFFF
import com.example.textrepeaterapp.core.utils.TextRepeaterToolbar
import com.example.textrepeaterapp.core.utils.robotoMedium
import com.example.textrepeaterapp.core.utils.sfCompactRoundedMedium
import com.example.textrepeaterapp.domain.models.History
import kotlinx.coroutines.launch
import network.chaintech.sdpcomposemultiplatform.sdp
import network.chaintech.sdpcomposemultiplatform.ssp
import org.koin.androidx.compose.koinViewModel

@SuppressLint("LocalContextGetResourceValueCall")
@Composable
fun QuickRepliesScreen(
    onBackClickCallBack: (() -> Unit)? = null,
    onItemClickCallback: ((History, Int) -> Unit)? = null,
    quickRepliesScreenViewModel: QuickRepliesScreenViewModel = koinViewModel()
) {
    val context = LocalContext.current
    val state = quickRepliesScreenViewModel.state.collectAsState().value
    val lazyListState = rememberLazyListState()
    val pagerState = rememberPagerState {
        state.quickRepliesTabsList?.size ?: 0
    }
    val coroutineScope = rememberCoroutineScope()

    LaunchedEffect(key1 = Unit) {
        snapshotFlow {
            pagerState.currentPage
        }.collect { page ->
            val isItemVisible = lazyListState.layoutInfo.visibleItemsInfo
                .any {
                    it.index == page
                }
            if (!isItemVisible) lazyListState.animateScrollToItem(index = page)
        }
    }

    BackHandler {
        if (pagerState.currentPage > 0) {
            coroutineScope.launch {
                pagerState.animateScrollToPage(page = 0)
            }
        } else onBackClickCallBack?.invoke()
    }

    Scaffold(
        topBar = {
            TextRepeaterToolbar(
                title = stringResource(id = R.string.quick_replies_text),
                backArrow = R.drawable.back_arrow_image,
                backIconClickCallback = {
                    onBackClickCallBack?.invoke()
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues = paddingValues)
                .background(color = ColorFFFFFF)
                .padding(horizontal = 13.sdp, vertical = 12.sdp)
        ) {
            LazyRow(
                state = lazyListState,
                modifier = Modifier
                    .fillMaxWidth()
            ) {
                items(count = state.quickRepliesTabsList?.size ?: 0, itemContent = {
                    Box(
                        modifier = Modifier
                            .padding(
                                end = if (it < (state.quickRepliesTabsList?.size
                                        ?: 0) - 1
                                ) 5.sdp else 0.sdp
                            )
                            .clip(shape = RoundedCornerShape(size = 20.sdp))
                            .background(color = if (pagerState.currentPage == it) Color2FB042 else ColorF4F2FA)
                            .clickable {
                                coroutineScope.launch {
                                    pagerState.animateScrollToPage(page = it)
                                }
                            }
                            .padding(horizontal = 20.sdp, vertical = 8.sdp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = stringResource(id = state.quickRepliesTabsList?.get(it) ?: R.string.love_text),
                            color = if (pagerState.currentPage == it) ColorFFFFFF else Color777777,
                            fontFamily = robotoMedium,
                            fontWeight = FontWeight.Medium,
                            fontSize = 12.ssp
                        )
                    }
                })
            }

            HorizontalPager(
                state = pagerState,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(top = 15.sdp),
                userScrollEnabled = true
            ) {
                val (quickRepliesList, tabName) = when (it) {
                    0 -> Pair(state.loveList, R.string.love_text)
                    1 -> Pair(state.funnyList, R.string.funny_text)
                    2 -> Pair(state.goodMorningList, R.string.good_morning_text)
                    3 -> Pair(state.goodNightList, R.string.good_night_text)
                    4 -> Pair(state.motivationList, R.string.motivation_text)
                    5 -> Pair(state.friendshipList, R.string.friendship_text)
                    6 -> Pair(state.sorryList, R.string.sorry_text)
                    7 -> Pair(state.thankYouList, R.string.thank_you_text)
                    8 -> Pair(state.birthdayList, R.string.birthday_text)
                    9 -> Pair(state.islamicList, R.string.islamic_text)
                    10 -> Pair(state.dailyList, R.string.daily_text)
                    else -> Pair(emptyList(), 0)
                }
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(space = 10.sdp)
                ) {
                    items(items = quickRepliesList ?: emptyList()) { history ->
                        QuickRepliesCard(
                            history = history,
                            onItemClickCallback = {
                                onItemClickCallback?.invoke(
                                    history.copy(
                                        repeatCount = context.getString(history.repeatCount ?: 1).substring(1).toIntOrNull()
                                    ),
                                    tabName
                                )
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun QuickRepliesCard(
    history: History? = null,
    onItemClickCallback: (() -> Unit)? = null
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clip(shape = RoundedCornerShape(size = 12.sdp))
            .clickable {
                onItemClickCallback?.invoke()
            },
        colors = CardDefaults.cardColors(containerColor = ColorF3F2F7)
    ) {
        Row(
            modifier = Modifier
                .padding(horizontal = 10.sdp, vertical = 10.sdp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier
                    .weight(weight = 1F),
                verticalArrangement = Arrangement.spacedBy(space = 5.sdp)
            ) {
                Text(
                    text = stringResource(id = history?.repeatText ?: 0),
                    color = Color000000,
                    fontSize = 14.ssp,
                    fontFamily = sfCompactRoundedMedium,
                    fontWeight = FontWeight.Medium
                )
                Text(
                    text = stringResource(id = history?.repeatCount ?: 0),
                    color = Color7C7C7C,
                    fontSize = 12.ssp,
                    fontFamily = sfCompactRoundedMedium,
                    fontWeight = FontWeight.Medium
                )
            }
            Image(
                modifier = Modifier
                    .background(color = ColorFFFFFF, shape = CircleShape)
                    .padding(all = 5.sdp),
                painter = painterResource(id = R.drawable.arrow_image),
                contentDescription = null
            )
        }
    }
}