package com.eps.escalade.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import java.net.URLDecoder
import java.net.URLEncoder
import com.eps.escalade.ui.screens.ClassListScreen
import com.eps.escalade.ui.screens.HomeScreen
import com.eps.escalade.ui.screens.MenuScreen
import com.eps.escalade.ui.screens.ModificationScreen
import com.eps.escalade.ui.screens.ValidationTableScreen
import com.eps.escalade.viewmodel.AppViewModel

private object Routes {
    const val HOME = "home"
    const val MENU = "menu"
    const val CLASS_LIST_VALIDATION = "classlist/validation"
    const val CLASS_LIST_MODIFICATION = "classlist/modification"
    const val VALIDATION_TABLE = "table/{className}"
    const val MODIFICATION = "modif/{className}"
    // Les noms de classes contiennent des espaces/apostrophes ("Autres élèves à l'AS") :
    // on encode/décode pour un routage sûr.
    fun table(className: String) = "table/${URLEncoder.encode(className, "UTF-8")}"
    fun modif(className: String) = "modif/${URLEncoder.encode(className, "UTF-8")}"
    fun decode(value: String) = URLDecoder.decode(value, "UTF-8")
}

@Composable
fun EscaladeNavHost() {
    val navController = rememberNavController()
    val viewModel: AppViewModel = viewModel()
    val uiState by viewModel.uiState.collectAsState()

    NavHost(navController = navController, startDestination = Routes.HOME) {

        composable(Routes.HOME) {
            HomeScreen(onStart = { navController.navigate(Routes.MENU) })
        }

        composable(Routes.MENU) {
            MenuScreen(
                onBack = { navController.popBackStack() },
                onValidations = { navController.navigate(Routes.CLASS_LIST_VALIDATION) },
                onModifications = { navController.navigate(Routes.CLASS_LIST_MODIFICATION) }
            )
        }

        composable(Routes.CLASS_LIST_VALIDATION) {
            ClassListScreen(
                title = "Validations sécuritaires",
                students = uiState.students,
                onBack = { navController.popBackStack() },
                onPick = { className -> navController.navigate(Routes.table(className)) }
            )
        }

        composable(Routes.CLASS_LIST_MODIFICATION) {
            ClassListScreen(
                title = "Modifications",
                students = uiState.students,
                onBack = { navController.popBackStack() },
                onPick = { className -> navController.navigate(Routes.modif(className)) }
            )
        }

        composable(
            route = Routes.VALIDATION_TABLE,
            arguments = listOf(navArgument("className") { type = NavType.StringType })
        ) { backStackEntry ->
            val className = Routes.decode(backStackEntry.arguments?.getString("className").orEmpty())
            ValidationTableScreen(
                className = className,
                students = uiState.studentsFor(className),
                colorFor = { studentId, skill -> uiState.colorFor(studentId, skill) },
                onBack = { navController.popBackStack() },
                onSetEvaluation = viewModel::setEvaluation
            )
        }

        composable(
            route = Routes.MODIFICATION,
            arguments = listOf(navArgument("className") { type = NavType.StringType })
        ) { backStackEntry ->
            val className = Routes.decode(backStackEntry.arguments?.getString("className").orEmpty())
            ModificationScreen(
                className = className,
                students = uiState.studentsFor(className),
                onBack = { navController.popBackStack() },
                onAdd = { name -> viewModel.addStudent(className, name) },
                onRename = { student, name -> viewModel.renameStudent(student, name) },
                onDelete = viewModel::deleteStudent
            )
        }
    }
}
