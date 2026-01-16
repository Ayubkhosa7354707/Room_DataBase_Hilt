package com.ayub.khosa.roomdbapplication.di

import android.app.Application
import android.content.Context
import androidx.room.Room
import com.ayub.khosa.roomdbapplication.data.UserRepository
import com.ayub.khosa.roomdbapplication.data.local.UserDao
import com.ayub.khosa.roomdbapplication.data.local.UserDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@InstallIn(SingletonComponent::class)
@Module
object AppModule {

    @Provides
    @Singleton
    fun provideUserDao(db: UserDatabase): UserDao = db.userDao()

    @Provides
    @Singleton
    fun provideUserDatabase( @ApplicationContext appContext: Context): UserDatabase =
        Room.databaseBuilder(appContext,
            UserDatabase::class.java,
            "user_db.db").build()

    @Provides
    fun provideUserRepository(userDao: UserDao) = UserRepository(userDao)

}