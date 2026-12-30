package com.yapita.designsystem.component.navigation

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppTopBar(title: String, navigation: @Composable () -> Unit = {}) {
    TopAppBar(title = { Text(title) }, navigationIcon = navigation)
}
