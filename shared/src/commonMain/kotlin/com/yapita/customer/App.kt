package com.yapita.customer

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.yapita.customer.presentation.home.HomeScreen

import com.yapita.designsystem.theme.AppTheme
import com.yapita.designsystem.showcase.DesignSystemShowcase

@Composable
@Preview
fun App() {

    AppTheme {

       // DesignSystemShowcase()
        HomeScreen()
    }
}