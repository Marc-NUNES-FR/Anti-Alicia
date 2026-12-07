package fr.marc.antialicia

import android.app.PendingIntent
import android.content.Intent
import android.graphics.drawable.Icon
import android.os.Build
import android.provider.Settings
import android.service.quicksettings.Tile
import android.service.quicksettings.TileService

class FocusTileService : TileService() {

    override fun onStartListening() {
        super.onStartListening()
        refreshTile(FocusController(applicationContext))
    }

    override fun onClick() {
        super.onClick()
        val controller = FocusController(applicationContext)

        if (!controller.dndAccessGranted) {
            openDndAccessSettings()
            refreshTile(controller)
            return
        }

        if (controller.active) controller.deactivate() else controller.activate()
        refreshTile(controller)
    }

    private fun openDndAccessSettings() {
        val intent = Intent(Settings.ACTION_NOTIFICATION_POLICY_ACCESS_SETTINGS)
            .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
            val pendingIntent = PendingIntent.getActivity(
                applicationContext,
                0,
                intent,
                PendingIntent.FLAG_IMMUTABLE
            )
            startActivityAndCollapse(pendingIntent)
        } else {
            @Suppress("DEPRECATION")
            startActivityAndCollapse(intent)
        }
    }

    private fun refreshTile(controller: FocusController) {
        val tile = qsTile ?: return
        if (controller.active) {
            tile.state = Tile.STATE_ACTIVE
            tile.label = getString(R.string.tile_label_active)
            tile.subtitle = getString(R.string.tile_subtitle_active)
            tile.icon = Icon.createWithResource(this, R.drawable.ic_tile_on)
        } else {
            tile.state = Tile.STATE_INACTIVE
            tile.label = getString(R.string.tile_label)
            tile.subtitle = null
            tile.icon = Icon.createWithResource(this, R.drawable.ic_tile_off)
        }
        tile.updateTile()
    }
}
