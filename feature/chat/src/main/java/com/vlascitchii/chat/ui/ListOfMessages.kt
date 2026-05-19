package com.vlascitchii.chat.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.vlascitchii.chat.model.Message
import com.vlascitchii.chat.model.MessageContent
import com.vlascitchii.framework.theme.WhatsUpPeopleTheme

@Composable
fun ListOfMessages(
    modifier: Modifier = Modifier,
    paddingValue: PaddingValues = PaddingValues(0.dp),
    messages: List<Message> = getFakeMessages()
) {
    Box(
        modifier = modifier.fillMaxSize()
            .padding(paddingValue)
    ) {
        Row(modifier = modifier.fillMaxWidth().padding(16.dp)) {
            LazyColumn(
                modifier = modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(messages) { message: Message ->
                    MessageItem(message)
                }
            }
        }
    }
}

@PreviewLightDark
@Composable
fun PreviewListOfMessages() {
    WhatsUpPeopleTheme() {
        Surface() {
            ListOfMessages()
        }
    }
}

private fun getFakeMessages() : List<Message> {
    return listOf(
        Message(
            id = "1",
            senderName = "Alice",
            senderAvatar =
                "https://i.pravatar.cc/300?img=1",
            isMine = false,
            timestamp = "10:00",
            messageContent = MessageContent.TextMessage(
                message = "Hi, how are you?"
            )
        ),
        Message(
            id = "2",
            senderName = "Lucy",
            senderAvatar =
                "https://i.pravatar.cc/300?img=2",
            isMine = true,
            timestamp = "10:01",
            messageContent = MessageContent.TextMessage(
                message = "I'm good, thank you! And you?"
            )
        ),
    )
}