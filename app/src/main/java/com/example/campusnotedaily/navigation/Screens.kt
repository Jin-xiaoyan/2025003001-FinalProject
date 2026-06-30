package com.example.campusnotedaily.navigation

import androidx.navigation.NamedNavArgument
import androidx.navigation.NavType
import androidx.navigation.navArgument

sealed class Screens(val route: String) {
    object Home : Screens("home")
    object Edit : Screens("edit/{noteId}") {
        fun create(noteId: Int?) = "edit/${noteId ?: 0}"
    }

    val arguments: List<NamedNavArgument>
        get() = when (this) {
            Edit -> listOf(navArgument("noteId") { type = NavType.IntType })
            else -> emptyList()
        }
}