package com.example.submissiondicodinggithub.data

import android.app.Application
import androidx.lifecycle.LiveData
import com.example.submissiondicodinggithub.data.database.DAO
import com.example.submissiondicodinggithub.data.database.UserDatabase
import com.example.submissiondicodinggithub.data.entity.FavoriteUser
import com.example.submissiondicodinggithub.ui.appExecutor

class userRepo(application: Application) {
    private val userdao: DAO
    private val AppExecutor: appExecutor = appExecutor()

    init {
        val DB = UserDatabase.getDatabase(application)
        userdao = DB.Dao()
    }

    fun getFavoriteUser(username: String): LiveData<FavoriteUser> {
        return userdao.getFavoriteUser(username)
    }

    fun getAllFav(): LiveData<List<FavoriteUser>> = userdao.getAllFav()

    fun insert(catt: FavoriteUser){
        AppExecutor.diskIO.execute{
            userdao.insert(catt)
        }
    }

    fun delete(catt: FavoriteUser){
        AppExecutor.diskIO.execute{
            userdao.delete(catt)
        }
    }
}