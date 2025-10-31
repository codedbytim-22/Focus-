package com.macharia.focus.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.macharia.focus.ui.screens.AddSubjectScreen
import com.macharia.focus.ui.screens.DashboardScreen
import com.macharia.focus.viewmodel.StudyViewModel

@Composable
fun AppNavHost(navController: NavHostController, viewModel: StudyViewModel) {
    NavHost(navController = navController, startDestination = Routes.DASHBOARD) {
        composable(Routes.DASHBOARD) {
            DashboardScreen(viewModel = viewModel, onAddSubject = { navController.navigate(Routes.ADD_SUBJECT) })
        }
        composable(Routes.ADD_SUBJECT) {
            AddSubjectScreen(viewModel = viewModel, onBack = { navController.popBackStack() })
        }
    }
}
