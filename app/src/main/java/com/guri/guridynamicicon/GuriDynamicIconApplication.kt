package com.guri.guridynamicicon

import android.app.Application
import com.google.gson.Gson
import com.guri.guridynamicicon.iconutils.IconUtils
import com.guri.guridynamicicon.remoteconfig.RemoteConfigImpl

class GuriDynamicIconApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        getDynamicIcon()
    }

    private fun getDynamicIcon() {
        val remoteConfigImpl = RemoteConfigImpl(Gson())
        IconUtils.changeIcon(remoteConfigImpl.getIconValue(), packageManager)
    }
}