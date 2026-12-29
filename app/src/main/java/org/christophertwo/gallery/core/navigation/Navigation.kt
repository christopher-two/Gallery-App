package org.christophertwo.gallery.core.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import org.christophertwo.gallery.features.gallery.presentation.gallery.GalleryScreen
import org.koin.androidx.compose.koinViewModel

@Composable
fun Navigation(
    navController: NavHostController,
    modifier: Modifier = Modifier,
    startDestination: String = RoutesApp.GALLERY,
) {
    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {
        composable(RoutesApp.GALLERY) {
            GalleryScreen(
                viewModel = koinViewModel()
            )
        }
    }
}
