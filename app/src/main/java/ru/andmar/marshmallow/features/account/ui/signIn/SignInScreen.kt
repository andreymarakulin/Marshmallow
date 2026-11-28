package ru.andmar.marshmallow.features.account.ui.signIn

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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import org.koin.androidx.compose.koinViewModel
import ru.andmar.marshmallow.core.ui.button.DefaultButton
import ru.andmar.marshmallow.core.ui.button.DefaultOutlinedButton
import ru.andmar.marshmallow.core.ui.textField.DefaultTextField
import ru.andmar.marshmallow.core.ui.textField.PasswordTextField
import ru.andmar.marshmallow.core.ui.topAppBar.DefaultTopAppBar
import ru.andmar.marshmallow.features.account.domain.model.AuthDetails
import ru.andmar.marshmallow.navigation.NavigationRoutes

@Composable
fun SignInScreen(
    viewModel: SignInViewModel = koinViewModel(),
    onNavNavigation: (NavigationRoutes) -> Unit
) {

    val signInUiState = viewModel.signInUiState.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            DefaultTopAppBar(
                title = "Sign in"
            )
        }
    ) { contentPadding ->
        SignInBody(
            contentPadding = contentPadding,
            signInUiState = signInUiState.value,
            onClickSignUp = { onNavNavigation(NavigationRoutes.SignUpScreenRoute) }
        ) { viewModel.onActions(it) }
    }
}

@Composable
fun SignInBody(
    contentPadding: PaddingValues,
    signInUiState: SignInUiState,
    onClickSignUp: () -> Unit,
    onActions: (SignInScreenActions) -> Unit
) {
    LazyColumn(
        contentPadding = contentPadding,
        modifier = Modifier.fillMaxWidth()
    ) {
        item {
            Text(
                text = "Sign in Marshmallow",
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
                authDetails = signInUiState.authDetails
            ) { onActions(SignInScreenActions.UpdateAuthDetails(it)) }
        }
        item {
            DefaultOutlinedButton(
                title = "Sign up"
            ) { onClickSignUp() }
        }
        item {
            DefaultButton(
                title = "Sign in",
                enabled = signInUiState.isAction
            ) { onActions(SignInScreenActions.SignIn) }
        }
    }
}

@Composable
fun SignInForm(
    authDetails: AuthDetails,
    updateAuthDetails: (AuthDetails) -> Unit
) {
    DefaultTextField(
        value = authDetails.email,
        maxLiens = 1,
        label = "Email",
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
    ) { updateAuthDetails(authDetails.copy(email = it)) }
    PasswordTextField(
        value = authDetails.password,
        maxLiens = 1,
        label = "Password",
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password)
    ) { updateAuthDetails(authDetails.copy(password = it)) }
}

@Composable
@Preview(showBackground = true)
fun PreviewSignInBody() {
    SignInBody(
        contentPadding = PaddingValues(),
        signInUiState = SignInUiState(),
        {}
    ) { }
}