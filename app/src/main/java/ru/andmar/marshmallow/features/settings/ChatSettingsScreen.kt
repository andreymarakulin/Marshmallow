package ru.andmar.marshmallow.features.settings

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import ru.andmar.marshmallow.core.ui.topAppBar.DefaultTopAppBar

@Composable
fun ChatSettingsScreen() {

    Scaffold(
        topBar = {
            DefaultTopAppBar(
                title = ""
            )
        }
    ) { contentPadding ->
        ChatSettingsBody(
            contentPadding = contentPadding
        )
    }
}

@Composable
fun ChatSettingsBody(
    contentPadding: PaddingValues
) {

}