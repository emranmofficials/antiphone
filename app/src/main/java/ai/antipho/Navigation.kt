package ai.antipho

import androidx.compose.runtime.Composable
import ai.antipho.ui.chat.ChatScreen
import ai.antipho.ui.chat.ChatViewModel

@Composable
fun MainNavigation(viewModel: ChatViewModel? = null) {
    if (viewModel != null) {
        ChatScreen(viewModel = viewModel)
    } else {
        ChatScreen()
    }
}
