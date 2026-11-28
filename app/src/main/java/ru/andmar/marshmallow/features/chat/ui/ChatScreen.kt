package ru.andmar.marshmallow.features.chat.ui

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.koin.compose.viewmodel.koinViewModel
import ru.andmar.marshmallow.R
import ru.andmar.marshmallow.core.ui.button.DefaultFloatingActionButton
import ru.andmar.marshmallow.core.ui.topAppBar.DefaultTopAppBar
import ru.andmar.marshmallow.features.chat.domain.model.ChatDetails
import ru.andmar.marshmallow.navigation.NavigationRoutes

@Composable
fun ChatScreen(
    viewModel: ChatViewModel = koinViewModel(),
    onNavigation: (NavigationRoutes) -> Unit
) {

    val chatDetailsListState = viewModel.chatDetailsListState.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            DefaultTopAppBar(
                title = ""
            )
        },
        floatingActionButton = {
            DefaultFloatingActionButton(
                icon = R.drawable.add
            ) { onNavigation(NavigationRoutes.CreateChatScreenRoute) }
        }
    ) { contentPadding ->
        ChatBody(
            contentPadding = contentPadding,
            chatDetailsListState = chatDetailsListState.value,
            onClickChatCard = { onNavigation(NavigationRoutes.ChatDetailsScreenRoute(it)) }
        )
    }
}

@Composable
fun ChatBody(
    contentPadding: PaddingValues,
    chatDetailsListState: ChatDetailsListState,
    onClickChatCard: (String) -> Unit
) {

    LazyColumn(
        contentPadding = contentPadding,
        modifier = Modifier.fillMaxSize()
    ) {
        items(chatDetailsListState.chatDetailsList) { chatDetails ->
            ChatDetailsCard(
                modifier = Modifier.animateItem(),
                chatDetails = chatDetails
            ) { onClickChatCard(chatDetails.id) }
        }
    }
}

@Composable
fun ChatDetailsCard(
    modifier: Modifier,
    chatDetails: ChatDetails,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        shape = RoundedCornerShape(20.dp),
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 10.dp)
            .padding(vertical = 5.dp)
    ) {
        Text(
            text = chatDetails.title,
            fontSize = 19.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(10.dp)
        )
    }
}