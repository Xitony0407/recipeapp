package org.example.project.data.services

import com.russhwolf.settings.Settings

// Singleton
// Jetpack Compose SharedPreferences
object Preferences{
    private val settings = Settings()

    fun saveUserId(userid: Int){
        settings.putInt("userid", userid)
    }

    fun saveIsLogged(isLogged: Boolean){
        settings.putBoolean("isLogged", isLogged)
    }

    fun getUserId(): Int{
        return settings.getInt("userid", 0)
    }

    fun getIsLogged(): Boolean{
        return settings.getBoolean("isLogged", false)
    }

    fun clearPreferences(){
        settings.clear()
    }

}