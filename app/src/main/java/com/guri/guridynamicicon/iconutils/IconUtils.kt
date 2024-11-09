package com.guri.guridynamicicon.iconutils

import android.content.ComponentName
import android.content.pm.PackageManager

object IconUtils {

    fun changeIcon(iconType: String, packageManager: PackageManager) {
        val pm: PackageManager = packageManager

        when (iconType) {
            "1" -> changeIconToIconOne(pm)

            "2" -> changeIconToIconTwo(pm)

            else -> changeIconToDefault(pm)
        }
    }

    private fun changeIconToDefault(pm: PackageManager) {
        pm.setComponentEnabledSetting(
            ComponentName("com.guri.guridynamicicon", "com.guri.guridynamicicon.MainActivity"),
            PackageManager.COMPONENT_ENABLED_STATE_ENABLED,
            PackageManager.DONT_KILL_APP
        )

        pm.setComponentEnabledSetting(
            ComponentName("com.guri.guridynamicicon", "com.guri.guridynamicicon.MainActivityIconTwo"),
            PackageManager.COMPONENT_ENABLED_STATE_DISABLED,
            PackageManager.DONT_KILL_APP
        )

        pm.setComponentEnabledSetting(
            ComponentName("com.guri.guridynamicicon", "com.guri.guridynamicicon.MainActivityIconOne"),
            PackageManager.COMPONENT_ENABLED_STATE_DISABLED,
            PackageManager.DONT_KILL_APP
        )
    }

    private fun changeIconToIconTwo(pm: PackageManager) {
        pm.setComponentEnabledSetting(
            ComponentName(
                "com.guri.guridynamicicon",
                "com.guri.guridynamicicon.MainActivityIconTwo"
            ),
            PackageManager.COMPONENT_ENABLED_STATE_ENABLED,
            PackageManager.DONT_KILL_APP
        )

        pm.setComponentEnabledSetting(
            ComponentName("com.guri.guridynamicicon", "com.guri.guridynamicicon.MainActivity"),
            PackageManager.COMPONENT_ENABLED_STATE_DISABLED,
            PackageManager.DONT_KILL_APP
        )

        pm.setComponentEnabledSetting(
            ComponentName("com.guri.guridynamicicon", "com.guri.guridynamicicon.MainActivityIconOne"),
            PackageManager.COMPONENT_ENABLED_STATE_DISABLED,
            PackageManager.DONT_KILL_APP
        )
    }

    private fun changeIconToIconOne(pm: PackageManager) {
        pm.setComponentEnabledSetting(
            ComponentName(
                "com.guri.guridynamicicon",
                "com.guri.guridynamicicon.MainActivityIconOne"
            ),
            PackageManager.COMPONENT_ENABLED_STATE_ENABLED,
            PackageManager.DONT_KILL_APP
        )

        pm.setComponentEnabledSetting(
            ComponentName("com.guri.guridynamicicon", "com.guri.guridynamicicon.MainActivity"),
            PackageManager.COMPONENT_ENABLED_STATE_DISABLED,
            PackageManager.DONT_KILL_APP
        )

        pm.setComponentEnabledSetting(
            ComponentName("com.guri.guridynamicicon", "com.guri.guridynamicicon.MainActivityIconTwo"),
            PackageManager.COMPONENT_ENABLED_STATE_DISABLED,
            PackageManager.DONT_KILL_APP
        )
    }
}