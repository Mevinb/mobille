package com.campus.navigator

import android.app.Application

class CampusApp : Application() {

    lateinit var appName: String
        private set
    lateinit var appVersion: String
        private set
    lateinit var universityName: String
        private set

    override fun onCreate() {
        super.onCreate()
        val ctx = applicationContext
        appName = ctx.getString(R.string.app_name)
        appVersion = ctx.getString(R.string.app_version)
        universityName = ctx.getString(R.string.university_name)
    }
}

