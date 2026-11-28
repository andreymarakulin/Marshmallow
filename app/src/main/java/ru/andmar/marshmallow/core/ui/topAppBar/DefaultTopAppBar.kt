package ru.andmar.marshmallow.core.ui.topAppBar

import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.painterResource

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DefaultTopAppBar(
    title: String,
    navIcon: Int? = null,
    navDes: String? = null,
    onNavIcon: () -> Unit = {},
    actionsIcon: Int? = null,
    actionsDes: String? = null,
    onActions: () -> Unit = {}
) {
    CenterAlignedTopAppBar(
        title = { Text(title) },
        navigationIcon = {
            if (navIcon != null) {
                IconButton(
                    onClick = onNavIcon
                ) {
                    Icon(
                        painter = painterResource(navIcon),
                        contentDescription = navDes
                    )
                }
            }
        },
        actions = {
            if (actionsIcon != null) {
                IconButton(
                    onClick = onActions
                ) {
                    Icon(
                        painter = painterResource(actionsIcon),
                        contentDescription = actionsDes
                    )
                }
            }
        }
    )
}