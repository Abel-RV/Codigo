package com.arv.navegacion

sealed class Screen(val route:String){
    object MainScreen : Screen("main_screen")
    object DetailScreen : Screen("detail/{id}")

    fun navigate(screen: Screen){
        when(screen){
            is Screen.MainScreen ->{}
            is Screen.DetailScreen ->{}
        }
    }
}