package com.example.campusnotedaily.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.campusnotedaily.ui.screens.EditScreen
import com.example.campusnotedaily.ui.screens.HomeScreen
import com.example.campusnotedaily.viewmodel.HomeViewModel

@Composable
fun AppNavHost(nav: NavHostController) {
    // 全局唯一共享实例，首页、编辑页共用同一份笔记数据
    val sharedHomeVm: HomeViewModel = viewModel()

    NavHost(
        navController = nav,
        startDestination = Screens.Home.route
    ) {
        composable(Screens.Home.route) {
            // 双参数：导航 + 共享VM，和HomeScreen定义对应
            HomeScreen(nav, sharedHomeVm)
        }

        composable(
            Screens.Edit.route,
            arguments = Screens.Edit.arguments
        ) { backStack ->
            val noteId = backStack.arguments?.getInt("noteId") ?: 0
            // 编辑页传入同一个VM，新增笔记互通
            EditScreen(nav, noteId, sharedHomeVm)
        }
    }
}