package com.vlascitchii.chat

import androidx.lifecycle.viewModelScope
import com.vlascitchii.chat.model.ChatMessage
import com.vlascitchii.chat.model.ChatRoom
import com.vlascitchii.chat.model.ChatUiState
import com.vlascitchii.chat.model.toChatMessage
import com.vlascitchii.chat.model.toChatRoom
import com.vlascitchii.chat.mvi.ChatAction
import com.vlascitchii.domain.model.DomainMessage
import com.vlascitchii.domain.usecase.DisconnectMessages
import com.vlascitchii.domain.usecase.GetInitialChatInfoUseCase
import com.vlascitchii.domain.usecase.RetrieveMessages
import com.vlascitchii.domain.usecase.SendMessage
import com.vlascitchii.framework.mvi.CommonMVIViewModel
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class ChatViewModel(
    private val retrieveMessage: RetrieveMessages,
    private val sendMessage: SendMessage,
    private val disconnectMessages: DisconnectMessages,
    private val getInitialChatInfoUseCase: GetInitialChatInfoUseCase,
    private val dispatcher: CoroutineDispatcher
) : CommonMVIViewModel<ChatAction>() {

    private var _messages: MutableStateFlow<List<ChatMessage>> =
        MutableStateFlow<List<ChatMessage>>(emptyList<ChatMessage>())
    private var _chatData = MutableStateFlow(ChatRoom())
    private var _chatScreenUiStateFlow: StateFlow<ChatUiState> = combine(
        flow = _messages,
        flow2 = _chatData
    ) { messages, chatData ->
        ChatUiState(messages, chatData)
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.Eagerly,
        initialValue = ChatUiState()
    )
    val chatScreenUiStateFlow: StateFlow<ChatUiState> = _chatScreenUiStateFlow

    private var messageCollectionJob: Job? = null

    fun loadChatInformation(id: String) {
        messageCollectionJob = viewModelScope.launch(dispatcher) {
            val chatRoom = getInitialChatInfoUseCase(id).toChatRoom()
            _chatData.value = chatRoom
            _messages.value = chatRoom.lastMessages
            loadAndUpdateMessages()
        }
    }

    fun loadAndUpdateMessages() {
        messageCollectionJob = viewModelScope.launch(dispatcher) {
            retrieveMessage()
                .map { it.toChatMessage()}
                .collect { chatMessage ->
                    _messages.value += chatMessage
                }
        }
    }

    fun onSendMessage(messageText: String) {
        viewModelScope.launch(Dispatchers.IO) {
            val message = DomainMessage(content = messageText)

            sendMessage(message)
        }
    }

    override fun onCleared() {
        messageCollectionJob?.cancel()
        viewModelScope.launch(Dispatchers.IO) {
            disconnectMessages()
        }
    }

    override fun handleAction(action: ChatAction) {
        when(action) {
            is ChatAction.LoadAndUpdateMessagesAction -> loadAndUpdateMessages()
            is ChatAction.SendMessageAction -> onSendMessage(action.messageText)
            is ChatAction.LoadChatInformationAction -> loadChatInformation(action.id)
        }
    }
}