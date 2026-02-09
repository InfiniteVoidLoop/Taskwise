package com.taskwise.di

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.taskwise.data.local.dao.CategoryDao
import com.taskwise.data.local.dao.TaskDao
import com.taskwise.data.local.database.TaskDatabase
import com.taskwise.data.local.seed.DefaultCategories
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.runBlocking
import java.util.concurrent.Executors
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    @Provides
    @Singleton
    fun provideTaskDatabase(@ApplicationContext context: Context): TaskDatabase {
        lateinit var database: TaskDatabase
        database = Room.databaseBuilder(
            context,
            TaskDatabase::class.java,
            "taskwise_database"
        )
            .addCallback(
                object : RoomDatabase.Callback() {
                    override fun onCreate(db: SupportSQLiteDatabase) {
                        super.onCreate(db)
                        Executors.newSingleThreadExecutor().execute {
                            runBlocking {
                                database.categoryDao().insertAll(DefaultCategories.entities())
                            }
                        }
                    }

                    override fun onOpen(db: SupportSQLiteDatabase) {
                        super.onOpen(db)
                        Executors.newSingleThreadExecutor().execute {
                            runBlocking {
                                val count = database.categoryDao().getCategoryCount()
                                if (count == 0) {
                                    database.categoryDao().insertAll(DefaultCategories.entities())
                                }
                            }
                        }
                    }
                }
            )
            .fallbackToDestructiveMigration()
            .build()
        return database
    }

    @Provides
    @Singleton
    fun provideTaskDao(database: TaskDatabase) = database.taskDao()

    @Provides
    @Singleton
    fun provideCategoryDao(database: TaskDatabase): CategoryDao = database.categoryDao()
}
