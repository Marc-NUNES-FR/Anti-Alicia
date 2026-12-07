package fr.marc.antialicia

import android.app.NotificationManager
import android.content.Context
import android.media.AudioManager
import android.net.wifi.WifiManager
import android.os.Build

class FocusController(context: Context) {

    private val appContext = context.applicationContext

    private val prefs =
        appContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    private val notificationManager =
        appContext.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

    private val audioManager =
        appContext.getSystemService(Context.AUDIO_SERVICE) as AudioManager

    val dndAccessGranted: Boolean
        get() = notificationManager.isNotificationPolicyAccessGranted

    val active: Boolean
        get() = prefs.getBoolean(KEY_ACTIVE, false)

    fun activate(): Boolean {
        if (dndAccessGranted) {
            prefs.edit()
                .putInt(KEY_PREVIOUS_FILTER, notificationManager.currentInterruptionFilter)
                .putInt(KEY_PREVIOUS_RINGER, audioManager.ringerMode)
                .putBoolean(KEY_ACTIVE, true)
                .apply()
            notificationManager.setInterruptionFilter(
                NotificationManager.INTERRUPTION_FILTER_NONE
            )
        } else {
            prefs.edit().putBoolean(KEY_ACTIVE, true).apply()
        }
        try {
            audioManager.ringerMode = AudioManager.RINGER_MODE_SILENT
        } catch (_: SecurityException) {
        }
        val wifiToggled = turnWifiOff()
        val needsPanel = !wifiToggled
        prefs.edit().putBoolean(KEY_NEEDS_PANEL, needsPanel).apply()
        return needsPanel
    }

    fun deactivate(): Boolean {
        if (dndAccessGranted) {
            val filter = prefs.getInt(
                KEY_PREVIOUS_FILTER,
                NotificationManager.INTERRUPTION_FILTER_ALL
            )
            if (filter != NotificationManager.INTERRUPTION_FILTER_UNKNOWN) {
                notificationManager.setInterruptionFilter(filter)
            }
            val ringer = prefs.getInt(KEY_PREVIOUS_RINGER, AudioManager.RINGER_MODE_NORMAL)
            try {
                audioManager.ringerMode = ringer
            } catch (_: SecurityException) {
            }
        } else {
            try {
                audioManager.ringerMode = AudioManager.RINGER_MODE_NORMAL
            } catch (_: SecurityException) {
            }
        }
        prefs.edit().putBoolean(KEY_ACTIVE, false).apply()
        return prefs.getBoolean(KEY_NEEDS_PANEL, Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q)
    }

    private fun turnWifiOff(): Boolean {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) return false
        return try {
            val wifi = appContext.getSystemService(Context.WIFI_SERVICE) as WifiManager
            val wasOn = wifi.isWifiEnabled
            if (wasOn) {
                @Suppress("DEPRECATION")
                wifi.isWifiEnabled = false
            }
            true
        } catch (_: SecurityException) {
            false
        }
    }

    private companion object {
        const val PREFS_NAME = "anti_alicia_focus"
        const val KEY_ACTIVE = "active"
        const val KEY_NEEDS_PANEL = "needs_panel"
        const val KEY_PREVIOUS_FILTER = "previous_filter"
        const val KEY_PREVIOUS_RINGER = "previous_ringer"
    }
}
