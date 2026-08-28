package satinova.cosmetics.satinovaglowcart.data.model

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Spa
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.ui.graphics.vector.ImageVector

data class Benefit(
    val icon: ImageVector,
    val text: String,
)

val productBenefits = listOf(
    Benefit(
        icon = Icons.Filled.Spa,
        text = "Dermatologically Tested",
    ),
    Benefit(
        icon = Icons.Filled.VerifiedUser,
        text = "Authenticity Guaranteed",
    ),
    Benefit(
        icon = Icons.Filled.Favorite,
        text = "Daily Self-Care Essential",
    ),
)