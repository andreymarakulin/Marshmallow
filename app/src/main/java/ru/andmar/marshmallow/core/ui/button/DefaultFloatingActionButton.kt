package ru.andmar.marshmallow.core.ui.button

import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.painterResource
import ru.andmar.marshmallow.R

@Composable
fun DefaultFloatingActionButton(
    icon: Int,
    onClick: () -> Unit
) {
    FloatingActionButton(
        onClick = onClick
    ) { Icon(painterResource(icon), null) }
}