package com.vlascitchii.whatsuppeople.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.vlascitchii.chat.ChatViewModel
import com.vlascitchii.chat.mvi.ChatScreenEvent
import com.vlascitchii.chat.mvi.ChatMviHandler
import com.vlascitchii.chat.ui.ChatScreen
import com.vlascitchii.conversations.ui.ConversationListScreen
import com.vlascitchii.conversations.ConversationsViewModel
import com.vlascitchii.conversations.mvi.ConversationsMviHandler
import com.vlascitchii.conversations.mvi.ConversationsScreenEvent
import com.vlascitchii.framework.mvi.UiSingleEvent
import com.vlascitchii.framework.navigation_types.ScreenType
import org.koin.androidx.compose.koinViewModel

@Composable
fun WhatsUpPeopleNavigation(
    modifier: Modifier = Modifier,
    backStack: NavBackStack<NavKey> = rememberNavBackStack(
        ScreenType.ConversationList
    )
) {

    val navigationHandler: (UiSingleEvent) -> Unit = { navEvent: UiSingleEvent ->
        when(navEvent) {
            is ChatScreenEvent -> handleToChatScreenNavigationEvent(navEvent, backStack)
            is ConversationsScreenEvent -> handleConversationsScreenNavigation(navEvent, backStack)
        }
    }

    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator()
        ),
        modifier = modifier.fillMaxSize(),
        entryProvider = entryProvider {
            entry<ScreenType.ConversationList> { key: ScreenType.ConversationList ->
                val conversationsViewModel: ConversationsViewModel = koinViewModel<ConversationsViewModel>()
                val conversationsMviHandler: ConversationsMviHandler = ConversationsMviHandler(conversationsViewModel, navigationHandler)
                ConversationListScreen(conversationsMviHandler)
            }
            entry<ScreenType.CreateChat> { key: ScreenType.CreateChat ->

            }
            entry<ScreenType.Chat> { key: ScreenType.Chat ->
                val chatViewModel: ChatViewModel = koinViewModel<ChatViewModel>()
                val chatMviHandler: ChatMviHandler = ChatMviHandler(chatViewModel, navigationHandler)

                ChatScreen(chatUiState = chatViewModel.chatScreenUiStateFlow, chatMviHandler = chatMviHandler)
            }
        }
    )
}

private fun handleToChatScreenNavigationEvent(
    chatScreenEvent: ChatScreenEvent,
    backStack: NavBackStack<NavKey>
) {
    when(chatScreenEvent) {
        is ChatScreenEvent.PopBackScreenEvent -> backStack.removeLastOrNull()
    }
}

private fun handleConversationsScreenNavigation(
    event: ConversationsScreenEvent,
    backStack: NavBackStack<NavKey>
) {
    when(event) {
        is ConversationsScreenEvent.NavigationOnNewConversationEvent -> backStack.add(ScreenType.CreateChat)
        is ConversationsScreenEvent.NavigationOnChatEvent -> backStack.add(ScreenType.Chat(event.chatId))
    }
}
