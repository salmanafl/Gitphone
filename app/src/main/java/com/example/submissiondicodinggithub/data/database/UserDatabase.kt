package com.example.submissiondicodinggithub.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.submissiondicodinggithub.data.entity.FavoriteUser

@Database(entities = [FavoriteUser::class], version = 3)
abstract class UserDatabase : RoomDatabase(){
    abstract fun Dao(): DAO

    companion object {
        @Volatile
        private var INSTANCE: UserDatabase? = null

        @JvmStatic
        fun getDatabase(context: Context): UserDatabase {
            if (INSTANCE==null) {
                synchronized(UserDatabase::class.java) {
                    INSTANCE = Room.databaseBuilder(
                        context.applicationContext,
                        UserDatabase::class.java, "userdatabase"
                    )
                        .addMigrations(MIGRATION)
                        .build()
                }
            }
            return INSTANCE as UserDatabase

        }

        private val MIGRATION: Migration = object : Migration(1, 3){
            override fun migrate(db: SupportSQLiteDatabase) {

            }
        }
    }


}