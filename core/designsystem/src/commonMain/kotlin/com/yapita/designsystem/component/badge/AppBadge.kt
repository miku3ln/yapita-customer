package com.yapita.designsystem.component.badge

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
@Composable
fun AppBadge(text: String) { Badge(containerColor = MaterialTheme.colorScheme.secondary, contentColor = MaterialTheme.colorScheme.onSecondary) { Text(text) } }
