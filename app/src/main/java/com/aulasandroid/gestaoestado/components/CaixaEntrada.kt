package com.aulasandroid.gestaoestado.components

import android.R.attr.text
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.Placeholder
import androidx.compose.ui.text.input.KeyboardType
import java.lang.ProcessBuilder.Redirect.to

@Composable
fun CaixaEntrada(
    label: String,
    placeholder: String,
    keyboardType: KeyboardType,
    modifier: Modifier,
    value: String,
    corApp: Color,
    atualizarValor: (String) -> Unit
) {
    OutlinedTextField(
        label = {
            Text(
                text = label
            )
        },
        placeholder = {
            Text(
                text = placeholder
            )
        },
        keyboardOptions = KeyboardOptions(
            keyboardType = keyboardType
        ),
        modifier = modifier,
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = corApp,
            unfocusedBorderColor = corApp
        ),
        shape = CircleShape,
        value = value,
        onValueChange = { atualizarValor(it) }
    )
}