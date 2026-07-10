package com.vlascitchii.chat.ui

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.PreviewLightDark
import com.vlascitchii.chat.model.ChatUiState
import com.vlascitchii.chat.mvi.ChatAction
import com.vlascitchii.chat.mvi.ChatScreenEvent
import com.vlascitchii.framework.R
import com.vlascitchii.framework.mvi.MviHandler
import com.vlascitchii.framework.theme.WhatsUpPeopleTheme
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChatScreen(
    chatUiState: StateFlow<ChatUiState>,
    chatMviHandler: MviHandler<ChatAction, ChatScreenEvent>
) {
    LaunchedEffect(Unit) {
        chatMviHandler.submitAction(ChatAction.LoadChatInformationAction())
    }

    val chatUiData by chatUiState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(title = {
                Text(stringResource(R.string.chat_title, "Test Alice"))
            })
        },
        bottomBar = {
            SendMessageBox(chatMviHandler)
        }
    ) { paddingValues: PaddingValues ->
        ListOfMessages(paddingValue = paddingValues, chatMessages = chatUiData.messages)
    }
}

@PreviewLightDark
@Composable
fun PreviewChatScreen() {
    val chatUiData = MutableStateFlow(ChatUiState())
    WhatsUpPeopleTheme() {
        ChatScreen( chatUiData, chatMviHandler)
    }
}

private val chatMviHandler: MviHandler<ChatAction, ChatScreenEvent> =
    object : MviHandler<ChatAction, ChatScreenEvent> {
        override fun submitAction(action: ChatAction) {
            println("Preview")
        }

        override fun submitSingleNavigationEvent(event: ChatScreenEvent) {
            println("Preview")
        }
    }
