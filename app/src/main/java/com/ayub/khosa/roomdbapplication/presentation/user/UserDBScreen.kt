package com.ayub.khosa.roomdbapplication.presentation.user

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.navigation.compose.hiltViewModel
import com.ayub.khosa.roomdbapplication.data.UserRepository

@Composable
fun UserDBScreen() {

//    val context = LocalContext.current
//
//    val repository: UserRepository by lazy {
//        UserRepository(context.applicationContext)
//    }
//    val viewModel: UserViewModel = UserViewModel(repository)


      val viewModel: UserViewModel = hiltViewModel()

    UserScreen(viewModel)
}