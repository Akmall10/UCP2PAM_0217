package com.example.ternakku.ui

sealed class Screen(val route: String) {
    object Login : Screen("login")
    object Register : Screen("register")
    object Dashboard : Screen("dashboard")
    object AddEditHewan : Screen("add_edit_hewan?hewanId={hewanId}") {
        fun createRoute(hewanId: Int? = null) = if (hewanId != null) "add_edit_hewan?hewanId=$hewanId" else "add_edit_hewan?hewanId=-1"
    }
    object DetailHewan : Screen("detail_hewan/{hewanId}") {
        fun createRoute(hewanId: Int) = "detail_hewan/$hewanId"
    }
}
