package com.yapita.designsystem.component.dialog

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
@Composable
fun AppDialog(title: String, message: String, confirmLabel: String, dismissLabel: String, onConfirm: () -> Unit, onDismiss: () -> Unit) {
    AlertDialog(onDismissRequest = onDismiss, title = { Text(title) }, text = { Text(message) }, confirmButton = { TextButton(onClick = onConfirm) { Text(confirmLabel) } }, dismissButton = { TextButton(onClick = onDismiss) { Text(dismissLabel) } })
}
