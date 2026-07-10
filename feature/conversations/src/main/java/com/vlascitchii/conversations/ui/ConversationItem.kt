package com.vlascitchii.conversations.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.vlascitchii.conversations.model.Conversation
import com.vlascitchii.framework.common_ui.Avatar
import com.vlascitchii.framework.theme.WhatsUpPeopleTheme
import java.time.LocalDate

@Composable
fun ConversationItem(conversation: Conversation) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Avatar(
            imageUrl = conversation.avatar,
            size = 50.dp,
            contentDescription = "${conversation.name}'s avatar",
            modifier = Modifier.padding(end = 8.dp)
        )

        Column(modifier = Modifier.padding(end = 8.dp).weight(0.7f)) {
            Text(
                text = conversation.name,
                fontWeight = FontWeight.Bold,
            )

            Text(
                text = conversation.message
            )
        }

        Column(horizontalAlignment = Alignment.End,
            modifier = Modifier.weight(0.3f)) {
            Text(text = conversation.timestamp)

            if (conversation.unreadCount > 0) {
                Text(
                    text = conversation.unreadCount.toString(),
//                    color = MaterialTheme.colorScheme.primary,
                    textAlign = TextAlign.Center,
                    color = Color.Red,
                    modifier = Modifier.padding(top = 4.dp)
                        .clip(CircleShape)
                        .size(24.dp)
                        .background(MaterialTheme.colorScheme.primary)
                )
            }
        }
    }
}

@PreviewLightDark
@Composable
fun ConversationItemPreview() {
    WhatsUpPeopleTheme {
        Surface {
            ConversationItem(
                Conversation(
                    id = "1",
                    name = "Marty Mc Fly",
                    message = "Hello world!",
                    timestamp = LocalDate.now().toString(),
                    unreadCount = 4,
                    avatar = "fake avatar"
                )
            )
        }
    }
}