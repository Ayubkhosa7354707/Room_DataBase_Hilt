package com.ayub.khosa.roomdbapplication.data

import android.content.Context
import com.ayub.khosa.roomdbapplication.data.local.UserDao
import com.ayub.khosa.roomdbapplication.data.local.UserDatabase
import com.ayub.khosa.roomdbapplication.data.local.model.User
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject


class UserRepository @Inject constructor(private val userDao: UserDao) {
    suspend fun insertUserData(user: User) = userDao.insertUser(user)
    suspend fun updateUserData(user: User) = userDao.updateUser(user)

    suspend fun deleteUserData(user: User) = userDao.deleteUser(user)
    val users: Flow<List<User>> = userDao.getAllUsers()

}