package com.example.bookapp.di

import android.content.Context
import androidx.room.Room
import com.example.bookapp.data.local.BookAppDatabase
import com.example.bookapp.data.local.BookDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import kotlin.jvm.java

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): BookAppDatabase {
        return Room.databaseBuilder(
            context,
            BookAppDatabase::class.java,
            "bookapp_db"
        ).build()
    }

    @Provides
    fun provideBookDao(database: BookAppDatabase): BookDao {
        return database.bookDao()
    }

}