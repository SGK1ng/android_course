package com.example.work9

import android.app.Application
import com.example.work9.data.AppContainer
import com.example.work9.data.AppDataContainer

class InventoryApplication : Application() {

    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        container = AppDataContainer(this)
    }
}
