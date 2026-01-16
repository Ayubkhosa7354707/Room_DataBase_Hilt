package com.ayub.khosa.roomdbapplication.data

import android.content.Context
import com.ayub.khosa.roomdbapplication.data.local.UserDao
import com.ayub.khosa.roomdbapplication.data.local.UserDatabase
import com.ayub.khosa.roomdbapplication.data.local.model.User
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject


class UserRepository @Inject constructor(
    private val context: Context,
) {
    private val dao: UserDao = UserDatabase.getInstance(context)?.userDao()!!

    val users: Flow<List<User>> = dao.getAllUsers()

    suspend fun insert(user: User) = dao.insertUser(user)

    suspend fun update(user: User) = dao.updateUser(user)

    suspend fun delete(user: User) = dao.deleteUser(user)
}