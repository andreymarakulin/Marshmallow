package ru.andmar.marshmallow.features.details.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.sizeIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Card
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.koin.androidx.compose.koinViewModel
import ru.andmar.marshmallow.R
import ru.andmar.marshmallow.core.ui.textField.DefaultTextField
import ru.andmar.marshmallow.core.ui.topAppBar.DefaultTopAppBar
import ru.andmar.marshmallow.features.details.domain.model.MessageDetails

@Composable
fun ChatDetailsScreen(
    viewModel: ChatDetailsViewModel = koinViewModel(),
    onNavBack: () -> Unit
) {

    val messageDetailsListState = viewModel.messageDetailsListState.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            DefaultTopAppBar(
                title = "",
                navIcon = R.drawable.ic_launcher_foreground,
                onNavIcon = onNavBack
            )
        },
        bottomBar = {
            MessageBottomBar(
                message = "",
                modifier = Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding()   // если edge-to-edge
                    .imePadding()
            )
        }
    ) { contentPadding ->
        ChatDetailsBody(
            contentPadding = contentPadding,
            messageDetailsListState = messageDetailsListState.value
        )
    }
}

@Composable
fun ChatDetailsBody(
    contentPadding: PaddingValues,
    messageDetailsListState: MessageDetailsListState
) {

    LazyColumn(
        contentPadding = contentPadding,
        modifier = Modifier.fillMaxSize()
    ) {
        items(messageDetailsListState.messageDetailsList) { messageDetails ->
            MessageDetailsCard(
                modifier = Modifier.animateItem(),
                messageDetails = messageDetails
            ) { }
        }
    }
}

@Composable
fun MessageDetailsCard(
    modifier: Modifier,
    messageDetails: MessageDetails,
    onClick: () -> Unit
) {
    Row(
        horizontalArrangement = if (messageDetails.isMyMessage) Arrangement.End else Arrangement.Start,
        modifier = modifier
            .fillMaxWidth()
    ) { }
    Card(
        onClick = onClick,
        shape = RoundedCornerShape(20.dp),
        modifier = modifier
            .sizeIn(maxWidth = 300.dp)
            .padding(horizontal = 10.dp)
            .padding(vertical = 5.dp)
    ) {
        Text(
            text = messageDetails.message,
            modifier = Modifier.padding(10.dp)
        )
    }
}

@Composable
fun MessageBottomBar(
    modifier: Modifier,
    message: String
) {
    Box(
        modifier = modifier
    ) {
        DefaultTextField(
            value = message,
            maxLiens = 1,
            label = "",
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text)
        ) {  }
    }
}


@Composable
@Preview(showBackground = true)
fun PreviewMessageBottomBar() {
    MessageBottomBar(
        modifier = Modifier,
        message = "Write message"
    )
}