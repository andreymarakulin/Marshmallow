package ru.andmar.marshmallow.features.create

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SheetState
import androidx.compose.material3.SheetValue
import androidx.compose.material3.Text
import androidx.compose.material3.rememberBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kotlinx.coroutines.launch
import org.koin.androidx.compose.koinViewModel
import ru.andmar.marshmallow.R
import ru.andmar.marshmallow.core.ui.button.DefaultButton
import ru.andmar.marshmallow.core.ui.sheet.DefaultModalBottomSheet
import ru.andmar.marshmallow.core.ui.textField.DefaultTextField
import ru.andmar.marshmallow.core.ui.topAppBar.DefaultTopAppBar
import ru.andmar.marshmallow.features.account.domain.model.UserDetails
import ru.andmar.marshmallow.features.chat.domain.model.ChatDetails
import ru.andmar.marshmallow.features.create.ui.CreateChatScreenActions
import ru.andmar.marshmallow.features.create.ui.CreateChatUiState
import ru.andmar.marshmallow.features.create.ui.CreateChatViewModel

@Composable
fun CreateChatScreen(
    viewModel: CreateChatViewModel = koinViewModel(),
    onNavBack: () -> Unit
) {

    val createChatUiState = viewModel.createChatUiState.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            DefaultTopAppBar(
                title = "",
                navIcon = R.drawable.ic_launcher_foreground,
                onNavIcon = onNavBack
            )
        }
    ) { contentPadding ->
        CreateChatBody(
            contentPadding = contentPadding,
            createChatUiState = createChatUiState.value
        ) { viewModel.onActions(it) }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreateChatBody(
    contentPadding: PaddingValues,
    createChatUiState: CreateChatUiState,
    onActions: (CreateChatScreenActions) -> Unit
) {

    val userDetailsListSheetState = rememberBottomSheetState(initialValue = SheetValue.Hidden)
    var showUserDetailsListSheet by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()

    LazyColumn(
        contentPadding = contentPadding,
        modifier = Modifier.fillMaxSize()
    ) {
        item {
            Text(
                text = "Create new chat",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp)
            )
        }
        item {
            CreateChatForm(
                chatDetails = createChatUiState.chatDetails
            ) { onActions(CreateChatScreenActions.UpdateChatDetails(it)) }
        }
        item {
            FindUserDetailsCard(
                userName = createChatUiState.userName,
                updateUserName = { onActions(CreateChatScreenActions.UpdateUserName(it)) },
                onClick = {
                    onActions(CreateChatScreenActions.FindUserDetails)
                    showUserDetailsListSheet = true
                }
            )
        }
        item {
            AddedUserDetails(
                userDetailsList = createChatUiState.chatDetails.userDetailsList
            )
        }
        item {
            DefaultButton(
                title = "Create chat",
                enabled = createChatUiState.isAction
            ) { onActions(CreateChatScreenActions.CreateChat) }
        }
    }

    if (showUserDetailsListSheet) {
        UserDetailsListSheet(
            sheetState = userDetailsListSheetState,
            userDetailsList = createChatUiState.userDetailsList,
            onClickUserCard = { onActions(CreateChatScreenActions.UpdateUserDetailsList(it))}
        ) { scope.launch { userDetailsListSheetState.hide() }.invokeOnCompletion {
                showUserDetailsListSheet = false
            }
        }
    }
}

@Composable
fun CreateChatForm(
    chatDetails: ChatDetails,
    updateChatDetails: (ChatDetails) -> Unit
) {
    DefaultTextField(
        value = chatDetails.title,
        maxLiens = 1,
        label = "Title",
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
    ) { updateChatDetails(chatDetails.copy(title = it)) }
}

@Composable
fun FindUserDetailsCard(
    userName: String,
    updateUserName: (String) -> Unit,
    onClick: () -> Unit
) {
    Column {
        DefaultTextField(
            value = userName,
            maxLiens = 1,
            label = "User name",
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text)
        ) { updateUserName(it) }
        DefaultButton(
            title = "Find user",
            enabled = userName.isNotBlank()
        ) { onClick() }
    }
}

@Composable
fun AddedUserDetails(
    userDetailsList: List<UserDetails>
) {
    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        userDetailsList.forEach { userDetails ->
            UserDetailsCard(
                userDetails = userDetails
            ) { }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UserDetailsListSheet(
    sheetState: SheetState,
    userDetailsList: List<UserDetails>,
    onClickUserCard: (UserDetails) -> Unit,
    onDismiss: () -> Unit
) {
    DefaultModalBottomSheet(
        sheetState = sheetState,
        onDismiss = onDismiss
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize()
        ) {
            items(userDetailsList) { userDetails ->
                UserDetailsCard(
                    modifier = Modifier.animateItem(),
                    userDetails = userDetails
                ) { onClickUserCard(userDetails) }
            }
        }
    }
}

@Composable
fun UserDetailsCard(
    modifier: Modifier = Modifier,
    userDetails: UserDetails,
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
            text = userDetails.uid,
            fontSize = 19.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(10.dp)
        )
    }
}

@Composable
@Preview(showBackground = true)
fun PreviewFindUserDetailsCard() {
    FindUserDetailsCard(
        userName = "test",
        updateUserName = {},
        onClick = {}
    )
}