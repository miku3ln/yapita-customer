package com.yapita.designsystem.color

import androidx.compose.material3.lightColorScheme
import androidx.compose.material3.darkColorScheme
val LightAppColors = lightColorScheme(
    primary = BrandColors.Blue, onPrimary = BrandColors.White,
    primaryContainer = BrandColors.BlueSoft, onPrimaryContainer = BrandColors.BlueDark,
    secondary = BrandColors.Yellow, onSecondary = NeutralColors.N900,
    secondaryContainer = BrandColors.YellowSoft, onSecondaryContainer = NeutralColors.N900,
    tertiary = NeutralColors.N700, onTertiary = BrandColors.White,
    background = NeutralColors.N50, onBackground = NeutralColors.N900,
    surface = NeutralColors.N0, onSurface = NeutralColors.N900,
    surfaceVariant = NeutralColors.N200, onSurfaceVariant = NeutralColors.N700,
    outline = NeutralColors.N500, error = LightFeedback.error, onError = LightFeedback.onFeedback
)
val DarkAppColors = darkColorScheme(
    primary = BrandColors.BlueLight, onPrimary = NeutralColors.N900,
    primaryContainer = BrandColors.BlueDark, onPrimaryContainer = BrandColors.White,
    secondary = BrandColors.Yellow, onSecondary = NeutralColors.N900,
    secondaryContainer = NeutralColors.N700, onSecondaryContainer = BrandColors.Yellow,
    tertiary = NeutralColors.N400, onTertiary = NeutralColors.N900,
    background = NeutralColors.N900, onBackground = NeutralColors.N50,
    surface = NeutralColors.N800, onSurface = NeutralColors.N50,
    surfaceVariant = NeutralColors.N700, onSurfaceVariant = NeutralColors.N200,
    outline = NeutralColors.N400, error = DarkFeedback.error, onError = DarkFeedback.onFeedback
)
