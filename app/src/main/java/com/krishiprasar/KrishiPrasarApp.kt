package com.krishiprasar

import android.app.Application
import com.google.firebase.FirebaseApp
import com.krishiprasar.data.local.KrishiDatabase

class KrishiPrasarApp : Application() {
    val database: KrishiDatabase by lazy { KrishiDatabase.getInstance(this) }

    override fun onCreate() {
        super.onCreate()
        FirebaseApp.initializeApp(this)
    }
}
