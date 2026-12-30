package com.yapita.customer

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.tooling.preview.Preview

import com.yapita.customer.state.AppGlobalState
import com.yapita.customer.presentation.home.HomeScreen

import com.yapita.designsystem.theme.AppTheme

@Composable
@Preview
fun App() {

    val state by AppGlobalState.state.collectAsState()

    AppTheme(
        mode = state.themeMode
    ) {

        HomeScreen()
    }
}