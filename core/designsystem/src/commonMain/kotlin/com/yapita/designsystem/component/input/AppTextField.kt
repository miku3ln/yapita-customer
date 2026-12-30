package com.yapita.designsystem.component.input

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.*
@Composable
fun AppTextField(value: String, onValueChange: (String) -> Unit, label: String, modifier: Modifier = Modifier, error: String? = null, password: Boolean = false, enabled: Boolean = true) {
    OutlinedTextField(value, onValueChange, modifier, enabled = enabled, label = { Text(label) }, isError = error != null, supportingText = if (error != null) ({ Text(error) }) else null, singleLine = true, visualTransformation = if (password) PasswordVisualTransformation() else VisualTransformation.None)
}
