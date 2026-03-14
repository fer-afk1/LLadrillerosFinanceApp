package models

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.outlined.Face
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector

data class SummaryCard(
    val title: String,
    val subtitle: String = "",
    val amount: Double,
    val backgroundColor: Color,
    val icon: ImageVector? = null,
    val titleColor: Color = Color.Black
)

val summaryCards = listOf(
    SummaryCard(
        title = "Actividad",
        subtitle = "de la Semana",
        amount = 0.0,
        backgroundColor = Color(0xFFDFF0E8),
        icon = Icons.Outlined.Face,
        titleColor = Color.Black
),
    SummaryCard(
        title = "Ventas",
        subtitle = "",
        amount = 280.99,
        backgroundColor = Color(0xFFF5EDE3),
        titleColor = Color.LightGray
    ),
    SummaryCard(
        title = "Ganancias",
        subtitle = "",
        amount = 280.99,
        backgroundColor = Color(0xFFE8E4F5),
        titleColor = Color.LightGray
    )
)