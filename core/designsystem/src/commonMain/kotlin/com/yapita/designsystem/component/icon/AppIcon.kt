package com.yapita.designsystem.component.icon

import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
@Composable
fun AppIcon(image: ImageVector, description: String?, modifier: Modifier = Modifier) { Icon(image, description, modifier) }
