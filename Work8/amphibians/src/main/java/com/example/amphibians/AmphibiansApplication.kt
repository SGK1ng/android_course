package com.example.amphibians
import android.app.Application
import com.example.amphibians.data.AppContainer
import com.example.amphibians.data.DefaultAppContainer
class AmphibiansApplication : Application() {
    val container: AppContainer by lazy { DefaultAppContainer() }
}
