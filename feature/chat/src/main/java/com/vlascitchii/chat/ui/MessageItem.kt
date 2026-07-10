package com.vlascitchii.chat.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.vlascitchii.chat.model.ChatMessage
import com.vlascitchii.chat.model.MessageContent
import com.vlascitchii.framework.common_ui.Avatar
import com.vlascitchii.framework.theme.WhatsUpPeopleTheme

@Composable
fun MessageItem(chatMessage: ChatMessage) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (chatMessage.isMine) Arrangement.End
        else Arrangement.Start,
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (!chatMessage.isMine) {
            Avatar(
                modifier = Modifier.padding(end = 8.dp),
                imageUrl = chatMessage.senderAvatar,
                size = 40.dp,
                contentDescription = "${chatMessage.senderName}'s avatar"
            )
        }

        Column {
            if (!chatMessage.isMine) Text(text = chatMessage.senderName, fontWeight = FontWeight.Bold)

            when (val content = chatMessage.messageContent) {
                is MessageContent.TextMessage -> {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = if (chatMessage.isMine) MaterialTheme.colorScheme.onSurface
                        else MaterialTheme.colorScheme.onSurface
                    ) {
                        Text(
                            text = content.message,
                            modifier = Modifier.padding(8.dp).fillMaxWidth(0.8f),
                            color = if (chatMessage.isMine) MaterialTheme.colorScheme.onPrimary
                            else MaterialTheme.colorScheme.onPrimary
                        )
                    }
                }

                is MessageContent.ImageMessage -> {
                    AsyncImage(
                        model = content.imageUri,
                        contentDescription = content.contentDescription,
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape),
                        contentScale = ContentScale.Crop
                    )
                }
            }

            Text(
                text = chatMessage.timestamp,
                fontSize = 12.sp
            )
        }
    }
}

@PreviewLightDark
@Composable
fun PreviewMessageItemDark() {
    WhatsUpPeopleTheme {
        Surface {
            MessageItem(
                ChatMessage(
                    id = "1",
                    senderName = "Alice",
                    senderAvatar =
                        "https://i.pravatar.cc/300?img=1",
                    isMine = false,
                    timestamp = "10:00",
                    messageContent = MessageContent.TextMessage(
                        message = "Hi, how are you? hlib lhb hib ;lihb ihbv ;ihyb; bv; ihb ;ibv"
                    )
                )
            )
        }
    }
}

@PreviewLightDark
@Composable
fun PreviewMessageItemLight() {
    val previewChatMessage = ChatMessage(
        id = "2",
        senderName = "Lucy",
        senderAvatar =
            "https://i.pravatar.cc/300?img=2",
        isMine = true,
        timestamp = "10:01",
        messageContent = MessageContent.TextMessage(
            message = "I'm good, thank you! And you? uihwsrvihb iygbliy gliygv uiyg iygv uiygvl yvl"
        )
    )
    WhatsUpPeopleTheme {
        Surface {
            MessageItem(
                previewChatMessage
            )
        }
    }
}
