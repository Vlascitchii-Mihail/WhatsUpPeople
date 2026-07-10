@file:OptIn(ExperimentalMaterial3Api::class)

package com.vlascitchii.conversations.ui

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.rounded.Menu
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.PrimaryScrollableTabRow
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.vlascitchii.conversations.model.Conversation
import com.vlascitchii.conversations.mvi.ConversationsAction
import com.vlascitchii.conversations.mvi.ConversationsMviHandler
import com.vlascitchii.conversations.mvi.ConversationsScreenEvent
import com.vlascitchii.framework.R
import com.vlascitchii.framework.mvi.MviHandler
import com.vlascitchii.framework.theme.WhatsUpPeopleTheme

@Composable
fun ConversationListScreen(
    conversationsMviHandler: MviHandler<ConversationsAction, ConversationsScreenEvent>
) {

    val tabs = generateTabs()
    var selectedIndex: Int by remember { mutableIntStateOf(1) }
    val pagerState = rememberPagerState(initialPage = 1, pageCount = {tabs.size})

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(stringResource(R.string.conversations_list_title))
                },
                actions = {
                    IconButton(
                        onClick = {}
                    ) {
                        Icon(
                            Icons.Rounded.Menu,
                            contentDescription = "Menu")
                    }
                }
            )
        },
        bottomBar = {
            PrimaryScrollableTabRow(
                selectedTabIndex = selectedIndex,
                edgePadding = 0.dp,
                modifier = Modifier.fillMaxWidth()
            ) {
                tabs.forEachIndexed { index, tab ->
                    Tab (
                        text = { Text(stringResource(tab.title)) },
                        selected = selectedIndex == tab.index,
                        onClick = {
                            selectedIndex = index

                            // Navigate to a particular Pager
                        }
                    )
                }
            }
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { conversationsMviHandler.submitSingleNavigationEvent(
                    ConversationsScreenEvent.NavigationOnNewConversationEvent
                ) }
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Add"
                )
            }
        }
    ) { paddingValues: PaddingValues ->
        HorizontalPager(
            modifier = Modifier.padding(paddingValues),
            state = pagerState
        ) { pageIndex: Int ->
            when (pageIndex) {
                0 -> {
                    StubPager(tabs[pageIndex])
                }

                1 -> {
                    ConversationList(conversations = generateFakeConversations())
                }

                2 -> {
                    StubPager(tabs[pageIndex])
                }
                else -> StubPager(tabs[pageIndex])
            }
        }

        LaunchedEffect(selectedIndex) {
            pagerState.animateScrollToPage(selectedIndex)
        }

        pagerState.currentPage.let { currentPagerPosition: Int ->
            LaunchedEffect(currentPagerPosition) {
                selectedIndex = currentPagerPosition
            }
        }
    }
}

data class ConversationsListTab(@param:StringRes val title: Int, val index: Int)

fun generateTabs(): List<ConversationsListTab> {
    return listOf(
        // create more tabs
        ConversationsListTab(
            title = R.string.conversations_tab_status_title,
            index = 1
        ),
        ConversationsListTab(
            title = R.string.conversations_tab_chats_title,
            index = 2
        ),
        ConversationsListTab(
            title = R.string.conversations_tab_calls_title,
            index = 3
        ),
        ConversationsListTab(
            title = R.string.conversations_tab_contacts,
            index = 4
        ),
        ConversationsListTab(
            title = R.string.conversations_tab_groups,
            index = 5
        ),
        ConversationsListTab(
            title = R.string.conversations_tab_create,
            index = 6
        ),
        ConversationsListTab(
            title = R.string.conversations_tab_settings,
            index = 7
        ),
    )
}

fun generateFakeConversations(): List<Conversation> {
    return listOf(
        Conversation(
            id = "1",
            name = "John Doe",
            message = "Hey, how are you?",
            timestamp = "10:30",
            avatar = "https://i.pravatar.cc/150?u=1",
            unreadCount = 2
        ),
        Conversation(
            id = "2",
            name = "Jane Smith",
            message = "Looking forward to the party!",
            timestamp = "11:15",
            avatar = "https://i.pravatar.cc/150?u=2"
        )
    )
}

private val conversationsMviHandler: MviHandler<ConversationsAction, ConversationsScreenEvent> =
    object : MviHandler<ConversationsAction, ConversationsScreenEvent> {
        override fun submitAction(action: ConversationsAction) {
            println("Preview")
        }

        override fun submitSingleNavigationEvent(event: ConversationsScreenEvent) {
            println("Preview")
        }

    }

@Composable
fun StubPager(tab: ConversationsListTab, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            stringResource(tab.title),
            textAlign = TextAlign.Center,
            modifier = modifier.fillMaxWidth()
        )
    }
}

@Composable
@PreviewLightDark
fun ConversationListScreenPreview() {
    WhatsUpPeopleTheme {
        Surface {
            ConversationListScreen(conversationsMviHandler)
        }
    }
}