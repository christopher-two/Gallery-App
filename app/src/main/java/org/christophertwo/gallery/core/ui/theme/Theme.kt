package org.christophertwo.gallery.core.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.materialkolor.PaletteStyle
import com.materialkolor.material3.DynamicMaterialTheme

@Composable
fun GalleryTheme(
    content: @Composable () -> Unit
) {
    DynamicMaterialTheme(
        seedColor = Color(0xFF006398),
        style = PaletteStyle.Monochrome,
        content = content
    )
}
