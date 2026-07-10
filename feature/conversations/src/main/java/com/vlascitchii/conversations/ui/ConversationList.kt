package com.vlascitchii.conversations.ui

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.PreviewLightDark
import com.vlascitchii.conversations.model.Conversation
import com.vlascitchii.framework.theme.WhatsUpPeopleTheme
import java.time.LocalDate

@Composable
fun ConversationList(conversations: List<Conversation>) {
    LazyColumn {
        items(conversations) { conversation: Conversation ->
            ConversationItem(conversation)
        }
    }
}

@PreviewLightDark
@Composable
fun PreviewConversationList() {
    val conversations = listOf<Conversation>(
        Conversation(
            id = "1",
            name = "Marty Mc Fly",
            message = "Hello world!",
            timestamp = LocalDate.now().toString(),
            unreadCount = 4,
            avatar = "fake avatar"
        ),
        Conversation(
            id = "1",
            name = "Marty Mc Fly",
            message = "Hello world!",
            timestamp = LocalDate.now().toString(),
            unreadCount = 4,
            avatar = "fake avatar"
        ),
        Conversation(
            id = "1",
            name = "Marty Mc Fly",
            message = "Hello world!",
            timestamp = LocalDate.now().toString(),
            unreadCount = 4,
            avatar = "fake avatar"
        )
    )

    WhatsUpPeopleTheme {
        Surface {
            ConversationList(conversations)
        }
    }
}
