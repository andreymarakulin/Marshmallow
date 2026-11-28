package ru.andmar.marshmallow.features.edit.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.koin.compose.viewmodel.koinViewModel
import ru.andmar.marshmallow.R
import ru.andmar.marshmallow.core.ui.button.DefaultOutlinedButton
import ru.andmar.marshmallow.core.ui.topAppBar.DefaultTopAppBar
import ru.andmar.marshmallow.features.account.domain.model.UserDetails
import ru.andmar.marshmallow.features.chat.domain.model.ChatDetails

@Composable
fun EditChatScreen(
    viewModel: EditChatViewModel = koinViewModel(),
    onNavBack: () -> Unit
) {

    val chatDetailsState = viewModel.chatDetailsState.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            DefaultTopAppBar(
                title = "",
                navIcon = R.drawable.ic_launcher_foreground,
                onNavIcon = onNavBack
            )
        }
    ) { contentPadding ->
        EditChatBody(
            contentPadding = contentPadding,
            chatDetailsState = chatDetailsState.value
        )
    }
}

@Composable
fun EditChatBody(
    contentPadding: PaddingValues,
    chatDetailsState: ChatDetailsState
) {
    LazyColumn(
        contentPadding = contentPadding,
        modifier = Modifier.fillMaxSize()
    ) {
        item {
            ChatInfoCard(chatDetailsState.chatDetails)
        }
        item {
            ChatUsersForm(
                chatDetailsState.chatDetails.userDetailsList
            )
        }
        item {
            ChatActionsCard()
        }
    }
}

@Composable
fun ChatInfoCard(
    chatDetails: ChatDetails
) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(10.dp)
    ) {
        Text(
            text = chatDetails.title,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(10.dp)
        )
    }
}

@Composable
fun ChatUsersForm(
    userDetailsList: List<UserDetails>
) {

    Column(
        modifier = Modifier
            .fillMaxWidth()
    ) {
        Text(
            text = "Users",
            fontSize = 20.sp,
            modifier = Modifier.padding(10.dp)
        )
        userDetailsList.forEach { item ->
            EditChatUserDetailsCard(item)
        }
        DefaultOutlinedButton(
            title = "Add user"
        ) {}
    }
}

@Composable
fun EditChatUserDetailsCard(
    userDetails: UserDetails
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 10.dp)
            .padding(vertical = 5.dp)
    ) {
        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier
                .fillMaxWidth()
        ) {
            Text(
                text = userDetails.uid,
                modifier = Modifier.padding(10.dp)
            )
            IconButton(
                onClick = {}
            ) {
                Icon(painterResource(R.drawable.ic_launcher_foreground), null)
            }
        }
    }
}

@Composable
fun ChatActionsCard() {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 10.dp)
            .padding(vertical = 5.dp)
    ) {
        Text(
            text = "Actions",
            fontSize = 20.sp,
            modifier = Modifier.padding(10.dp)
        )
        DefaultOutlinedButton(
            title = "Edit chat name"
        ) {}
        DefaultOutlinedButton(
            title = "Delete chat"
        ) {}
    }
}

@Composable
@Preview(showBackground = true)
fun PreviewEditChatBody() {
    EditChatBody(
        contentPadding = PaddingValues(),
        chatDetailsState = ChatDetailsState(
            ChatDetails(
                title = "Test edit chat screen",
                userDetailsList = listOf(
                    UserDetails(uid = "Test"),
                    UserDetails(uid = "Test"),
                    UserDetails(uid = "Test")
                )
            )
        )
    )
}