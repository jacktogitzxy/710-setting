package com.zxy.t710

import android.annotation.SuppressLint
import android.app.Application
import android.content.Intent


/**
 * @author: zxy
 * @function:
 * @date: 2024-0702  15:28
 */
class App : Application() {
    companion object {
        @SuppressLint("StaticFieldLeak")
        lateinit var context: App
        var server = false
        lateinit var serverInt: Intent
        fun startServer(){
            App.context.startService(serverInt)
            server=true
        }

        fun stopService(){
            App.context.stopService(serverInt)
            server=false
        }

    }

    override fun onCreate() {
        super.onCreate()
        context = this

    }



}