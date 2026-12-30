package com.yapita.designsystem.showcase

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.yapita.designsystem.component.button.*
import com.yapita.designsystem.component.input.AppTextField
import com.yapita.designsystem.component.card.AppCard
import com.yapita.designsystem.component.feedback.*
import com.yapita.designsystem.component.badge.AppBadge
import com.yapita.designsystem.tokens.AppSpacing
@Composable
fun DesignSystemShowcase() {
    var name by remember { mutableStateOf("") }
    Surface { Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(AppSpacing.md), verticalArrangement = Arrangement.spacedBy(AppSpacing.md)) {
        Text("Yapita Design System", style = MaterialTheme.typography.headlineLarge)
        AppCard { Text("Descubre Yapita"); AppBadge("310") }
        AppTextField(name, { name = it }, "Nombre")
        AppButton("Continuar", {}, Modifier.fillMaxWidth())
        AppButton("Gana Yapitas", {}, Modifier.fillMaxWidth(), AppButtonVariant.Reward)
        AppButton("Explorar", {}, Modifier.fillMaxWidth(), AppButtonVariant.Outline)
        AppFeedback("Tarea completada", "Éxito", FeedbackType.Success)
        AppFeedback("Revisa tus datos", "Error", FeedbackType.Error)
    } }
}
