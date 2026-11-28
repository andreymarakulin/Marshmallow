package ru.andmar.marshmallow.features.addUser.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SheetValue
import androidx.compose.material3.Text
import androidx.compose.material3.rememberBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch
import ru.andmar.marshmallow.core.ui.textField.DefaultTextField
import ru.andmar.marshmallow.core.ui.topAppBar.DefaultTopAppBar
import ru.andmar.marshmallow.features.create.FindUserDetailsCard
import ru.andmar.marshmallow.features.create.UserDetailsListSheet

@Composable
fun AddUserScreen() {

    Scaffold(
        topBar = {
            DefaultTopAppBar(
                title = ""
            )
        }
    ) { contentPadding ->
        AddUserBody(
            contentPadding = contentPadding
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddUserBody(
    contentPadding: PaddingValues
) {

    val userDetailsListSheetState = rememberBottomSheetState(initialValue = SheetValue.Hidden)
    var showUserDetailsListSheet by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()

    LazyColumn(
        contentPadding = contentPadding,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxSize()
    ) {
        item {
            Text(
                text = "Add new user",
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(20.dp)
            )
        }
        item {
            FindUserDetailsCard(
                userName = "",
                updateUserName = {},
                onClick = {}
            )
        }
    }

    if (showUserDetailsListSheet) {
        UserDetailsListSheet(
            sheetState = userDetailsListSheetState,
            userDetailsList = emptyList(), //доделать
            onClickUserCard = {}
        ) {
            scope.launch { userDetailsListSheetState.hide() }.invokeOnCompletion {
                showUserDetailsListSheet = false
            }
        }
    }
}


@Composable
@Preview(showBackground = true)
fun PreviewAddUserBody() {
    AddUserBody(
        contentPadding = PaddingValues()
    )
}