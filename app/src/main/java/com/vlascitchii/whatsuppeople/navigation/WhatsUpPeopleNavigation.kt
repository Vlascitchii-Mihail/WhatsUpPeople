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
import com.vlascitchii.framework.navigation_types.ScreenType

@Composable
fun WhatsUpPeopleNavigation(
    modifier: Modifier = Modifier,
    backStack: NavBackStack<NavKey> = rememberNavBackStack(ScreenType.ConversationList)
) {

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

            }
            entry<ScreenType.CreateConversation> { key: ScreenType.CreateConversation ->

            }
            entry<ScreenType.Chat> { key: ScreenType.Chat ->

            }
        }
    )
}
