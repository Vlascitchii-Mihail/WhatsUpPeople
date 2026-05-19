package com.vlascitchii.chat.ui

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.PreviewLightDark
import com.vlascitchii.framework.R
import com.vlascitchii.framework.theme.WhatsUpPeopleTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChatScreen(
    chatId: String = "",
    onBack: () -> Unit = {}
) {
    Scaffold(
        topBar = {
            TopAppBar(title = {
                Text(stringResource(R.string.chat_title, "Test Alice"))
            })
        },
        bottomBar = {
            SendMessageBox()
        }
    ) { paddingValues: PaddingValues ->
        ListOfMessages(paddingValue = paddingValues)
    }
}

@PreviewLightDark
@Composable
fun PreviewChatScreen() {
    WhatsUpPeopleTheme() {
        ChatScreen()
    }
}
