package fr.marc.antialicia

import android.app.NotificationManager
import android.content.Context
import android.media.AudioManager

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

    fun activate() {
        prefs.edit()
            .putInt(KEY_PREVIOUS_FILTER, notificationManager.currentInterruptionFilter)
            .putInt(KEY_PREVIOUS_RINGER, audioManager.ringerMode)
            .putBoolean(KEY_ACTIVE, true)
            .apply()
        if (dndAccessGranted) {
            notificationManager.setInterruptionFilter(
                NotificationManager.INTERRUPTION_FILTER_NONE
            )
        }
        try {
            audioManager.ringerMode = AudioManager.RINGER_MODE_SILENT
        } catch (_: SecurityException) {
        }
    }

    fun deactivate() {
        if (dndAccessGranted) {
            val filter = prefs.getInt(
                KEY_PREVIOUS_FILTER,
                NotificationManager.INTERRUPTION_FILTER_ALL
            )
            if (filter != NotificationManager.INTERRUPTION_FILTER_UNKNOWN) {
                notificationManager.setInterruptionFilter(filter)
            }
        }
        val ringer = prefs.getInt(KEY_PREVIOUS_RINGER, AudioManager.RINGER_MODE_NORMAL)
        try {
            audioManager.ringerMode = ringer
        } catch (_: SecurityException) {
        }
        prefs.edit().putBoolean(KEY_ACTIVE, false).apply()
    }

    private companion object {
        const val PREFS_NAME = "anti_alicia_focus"
        const val KEY_ACTIVE = "active"
        const val KEY_PREVIOUS_FILTER = "previous_filter"
        const val KEY_PREVIOUS_RINGER = "previous_ringer"
    }
}
