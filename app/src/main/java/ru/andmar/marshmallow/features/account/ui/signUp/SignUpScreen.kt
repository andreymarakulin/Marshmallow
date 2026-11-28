package ru.andmar.marshmallow.features.account.ui.signUp

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.koin.androidx.compose.koinViewModel
import ru.andmar.marshmallow.R
import ru.andmar.marshmallow.core.ui.button.DefaultButton
import ru.andmar.marshmallow.core.ui.textField.DefaultTextField
import ru.andmar.marshmallow.core.ui.topAppBar.DefaultTopAppBar
import ru.andmar.marshmallow.features.account.domain.model.UserDetails
import ru.andmar.marshmallow.features.account.ui.signIn.SignInForm

@Composable
fun SignUpScreen(
    viewModel: SignUpViewModel = koinViewModel(),
    onNavBack: () -> Unit
) {

    val signUpUiState = viewModel.signUpUiState.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            DefaultTopAppBar(
                title = "Sign in",
                navIcon = R.drawable.ic_launcher_foreground,
                onNavIcon = onNavBack
            )
        }
    ) { contentPadding ->
        SignUpBody(
            contentPadding = contentPadding,
            signUpUiState = signUpUiState.value
        ) { viewModel.onActions(it) }
    }
}

@Composable
fun SignUpBody(
    contentPadding: PaddingValues,
    signUpUiState: SignUpUiState,
    onActions: (SignUpScreenActions) -> Unit
) {
    LazyColumn(
        contentPadding = contentPadding
    ) {
        item {
            Text(
                text = "Sign up in Marshmallow",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp)
            )
        }
        item {
            SignInForm(
                authDetails = signUpUiState.authDetails
            ) { onActions(SignUpScreenActions.UpdateAuthDetails(it)) }
        }
        item {
            EntryUserDetailsForm(
                userDetails = signUpUiState.userDetails
            ) { onActions(SignUpScreenActions.UpdateUserDetails(it))}
        }
        item {
            DefaultButton(
                title = "Sign in",
                enabled = signUpUiState.isAction
            ) { onActions(SignUpScreenActions.SignUp) }
        }
    }
}

@Composable
fun EntryUserDetailsForm(
    userDetails: UserDetails,
    updateUserDetails: (UserDetails) -> Unit
)  {
    DefaultTextField(
        value = userDetails.name,
        maxLiens = 1,
        label = "Name",
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text)
    ) { updateUserDetails(userDetails.copy(name = it)) }
}