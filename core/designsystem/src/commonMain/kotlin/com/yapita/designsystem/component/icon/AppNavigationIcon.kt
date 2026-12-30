package com.yapita.designsystem.component.icon

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

enum class AppNavigationIconType {

    Menu,
    Account,
    Search,
    Filter,
    ChevronDown,
    Close,

    // PROCESOS

    Shopping,
    Places,
    Activities,
    Rewards
}

@Composable
fun AppNavigationIcon(
    type: AppNavigationIconType,
    color: Color,
    modifier: Modifier = Modifier,
    iconSize: Dp = 24.dp
) {

    Canvas(
        modifier = modifier.size(iconSize)
    ) {

        val w = size.width
        val h = size.height
        val stroke = w * 0.065f

        fun line(
            x1: Float,
            y1: Float,
            x2: Float,
            y2: Float
        ) {

            drawLine(
                color = color,
                start = Offset(w * x1, h * y1),
                end = Offset(w * x2, h * y2),
                strokeWidth = stroke,
                cap = StrokeCap.Round
            )
        }

        fun circle(
            x: Float,
            y: Float,
            radius: Float
        ) {

            drawCircle(
                color = color,
                radius = w * radius,
                center = Offset(w * x, h * y),
                style = Stroke(stroke)
            )
        }

        fun outline(path: Path) {

            drawPath(
                path = path,
                color = color,
                style = Stroke(
                    width = stroke,
                    cap = StrokeCap.Round
                )
            )
        }

        when (type) {

            AppNavigationIconType.Menu -> {

                line(0.15f, 0.25f, 0.85f, 0.25f)
                line(0.15f, 0.50f, 0.85f, 0.50f)
                line(0.15f, 0.75f, 0.85f, 0.75f)
            }

            AppNavigationIconType.Account -> {

                circle(0.50f, 0.28f, 0.15f)

                outline(
                    Path().apply {

                        moveTo(w * 0.16f, h * 0.85f)

                        quadraticBezierTo(
                            w * 0.16f,
                            h * 0.52f,
                            w * 0.50f,
                            h * 0.52f
                        )

                        quadraticBezierTo(
                            w * 0.84f,
                            h * 0.52f,
                            w * 0.84f,
                            h * 0.85f
                        )

                        close()
                    }
                )
            }

            AppNavigationIconType.Search -> {

                circle(0.40f, 0.40f, 0.28f)

                line(0.61f, 0.61f, 0.88f, 0.88f)
            }

            AppNavigationIconType.Filter -> {

                line(0.10f, 0.25f, 0.90f, 0.25f)
                line(0.10f, 0.50f, 0.90f, 0.50f)
                line(0.10f, 0.75f, 0.90f, 0.75f)

                listOf(
                    Offset(w * 0.32f, h * 0.25f),
                    Offset(w * 0.68f, h * 0.50f),
                    Offset(w * 0.40f, h * 0.75f)
                ).forEach { center ->

                    drawCircle(
                        color = color,
                        radius = w * 0.10f,
                        center = center
                    )
                }
            }

            AppNavigationIconType.ChevronDown -> {

                line(0.25f, 0.38f, 0.50f, 0.63f)
                line(0.50f, 0.63f, 0.75f, 0.38f)
            }

            AppNavigationIconType.Close -> {

                line(0.25f, 0.25f, 0.75f, 0.75f)
                line(0.75f, 0.25f, 0.25f, 0.75f)
            }

            // ==================================
            // COMPRA - SHOPPING BAG
            // ==================================

            AppNavigationIconType.Shopping -> {

                drawRoundRect(
                    color = color,
                    topLeft = Offset(w * 0.16f, h * 0.32f),
                    size = Size(w * 0.68f, h * 0.58f),
                    cornerRadius = CornerRadius(w * 0.08f),
                    style = Stroke(stroke)
                )

                outline(
                    Path().apply {

                        moveTo(w * 0.34f, h * 0.42f)

                        lineTo(w * 0.34f, h * 0.22f)

                        quadraticBezierTo(
                            w * 0.50f,
                            h * -0.02f,
                            w * 0.66f,
                            h * 0.22f
                        )

                        lineTo(w * 0.66f, h * 0.42f)
                    }
                )
            }

            // ==================================
            // VEN - MAP PIN
            // ==================================

            AppNavigationIconType.Places -> {

                outline(
                    Path().apply {

                        moveTo(w * 0.50f, h * 0.92f)

                        cubicTo(
                            w * 0.10f, h * 0.52f,
                            w * 0.05f, h * 0.10f,
                            w * 0.50f, h * 0.08f
                        )

                        cubicTo(
                            w * 0.95f, h * 0.10f,
                            w * 0.90f, h * 0.52f,
                            w * 0.50f, h * 0.92f
                        )

                        close()
                    }
                )

                circle(0.50f, 0.35f, 0.12f)
            }

            // ==================================
            // HAZ - CALENDAR
            // ==================================

            AppNavigationIconType.Activities -> {

                drawRoundRect(
                    color = color,
                    topLeft = Offset(w * 0.12f, h * 0.20f),
                    size = Size(w * 0.76f, h * 0.70f),
                    cornerRadius = CornerRadius(w * 0.08f),
                    style = Stroke(stroke)
                )

                line(0.12f, 0.40f, 0.88f, 0.40f)

                line(0.32f, 0.10f, 0.32f, 0.30f)
                line(0.68f, 0.10f, 0.68f, 0.30f)

                line(0.33f, 0.65f, 0.46f, 0.77f)
                line(0.46f, 0.77f, 0.69f, 0.53f)
            }

            // ==================================
            // GANA - YAPITA COIN
            // ==================================

            AppNavigationIconType.Rewards -> {

                circle(0.50f, 0.50f, 0.42f)
                circle(0.50f, 0.50f, 0.32f)

                // Letra Y de Yapita

                line(0.34f, 0.30f, 0.50f, 0.50f)
                line(0.66f, 0.30f, 0.50f, 0.50f)
                line(0.50f, 0.50f, 0.50f, 0.72f)
            }
        }
    }
}