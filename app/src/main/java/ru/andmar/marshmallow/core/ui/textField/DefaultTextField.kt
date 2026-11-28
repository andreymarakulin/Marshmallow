package ru.andmar.marshmallow.core.ui.textField

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp


@Composable
fun DefaultTextField(
    value: String,
    maxLiens: Int = 1,
    label: String,
    keyboardOptions: KeyboardOptions
    = KeyboardOptions.Default,
    onValueChange: (String) -> Unit,
) {

    OutlinedTextField(
        value = value,
        maxLines = maxLiens,
        shape = RoundedCornerShape(20.dp),
        keyboardOptions = keyboardOptions,
        onValueChange = { onValueChange(it) },
        //inputTransformation = InputTransformation.maxLengthInChars(maxChar)
        label = { Text(label) },
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 10.dp)
            .padding(vertical = 5.dp)
    )
}