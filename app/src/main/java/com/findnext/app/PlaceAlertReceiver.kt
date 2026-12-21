package com.findnext.app

import android.Manifest.permission.*
import android.annotation.SuppressLint
import android.app.*
import android.content.*
import android.content.pm.PackageManager
import android.os.Build
import com.google.android.gms.location.*
import org.json.JSONObject
import java.util.UUID

internal const val CHANNEL = "place_events"
internal const val ALERTS = "place_alerts"
internal const val LIMIT = 100
internal data class Pin(
    val name: String, val lat: Double, val lon: Double, val radius: Int,
    val id: String = UUID.randomUUID().toString(),
    val enabled: Boolean = false, val arrived: Boolean? = null, val time: Long = 0
) {
    init {
        require(name.isNotBlank() && name.length <= 60)
        require(lat in -90.0..90.0 && lon in -180.0..180.0)
        require(radius in 150..1000)
    }
    fun transition(inside: Boolean, now: Long): Pin =
        if (!enabled || arrived == inside || now < time) this
        else copy(arrived = inside, time = now)

    fun save(context: Context) {
        val data = JSONObject().put("name", name).put("lat", lat).put("lon", lon)
            .put("radius", radius).put("enabled", enabled).put("inside", arrived).put("time", time)
        context.getSharedPreferences(ALERTS, 0).edit().putString(id, data.toString()).apply()
    }
}

internal fun pins(context: Context) = context.getSharedPreferences(ALERTS, 0).all.mapNotNull { (id, raw) ->
    runCatching {
        val data = JSONObject(raw as String)
        Pin(data.getString("name"), data.getDouble("lat"), data.getDouble("lon"), data.getInt("radius"),
            id, data.getBoolean("enabled"), if (data.has("inside")) data.getBoolean("inside") else null,
            data.optLong("time"))
    }.getOrNull()
}.sortedBy { it.name.lowercase() }

internal fun Context.granted(permission: String) = checkSelfPermission(permission) == PackageManager.PERMISSION_GRANTED
internal fun Context.canMonitor() = granted(ACCESS_FINE_LOCATION) &&
    (Build.VERSION.SDK_INT < 29 || granted(ACCESS_BACKGROUND_LOCATION))
internal fun Context.ensureChannel() {
    if (Build.VERSION.SDK_INT >= 26) getSystemService(NotificationManager::class.java)
        .createNotificationChannel(NotificationChannel(CHANNEL, "Place alerts", NotificationManager.IMPORTANCE_DEFAULT))
}

@SuppressLint("MissingPermission")
internal fun register(context: Context, list: List<Pin>, done: (Boolean) -> Unit) {
    if (list.isEmpty() || !context.canMonitor()) return done(false)
    try {
        val fences = list.map {
            Geofence.Builder().setRequestId(it.id)
                .setCircularRegion(it.lat, it.lon, it.radius.toFloat())
                .setExpirationDuration(Geofence.NEVER_EXPIRE)
                .setTransitionTypes(Geofence.GEOFENCE_TRANSITION_ENTER or Geofence.GEOFENCE_TRANSITION_EXIT)
                .build()
        }
        val request = GeofencingRequest.Builder().setInitialTrigger(0).addGeofences(fences).build()
        val flags = PendingIntent.FLAG_UPDATE_CURRENT or
            (if (Build.VERSION.SDK_INT >= 31) PendingIntent.FLAG_MUTABLE else 0)
        val intent = PendingIntent.getBroadcast(context, 0,
            Intent(context, PlaceAlertReceiver::class.java).setAction("com.findnext.app.TRANSITION"), flags)
        LocationServices.getGeofencingClient(context).addGeofences(request, intent)
            .addOnCompleteListener { done(it.isSuccessful) }
    } catch (_: SecurityException) { done(false) }
}

class PlaceAlertReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val active = pins(context).filter { it.enabled }
        if (active.isEmpty()) return
        if (intent.action == Intent.ACTION_BOOT_COMPLETED || intent.action == Intent.ACTION_MY_PACKAGE_REPLACED) {
            val pending = goAsync()
            register(context, active) { ok ->
                if (!ok) {
                    val ids = active.map { it.id }.toSet()
                    pins(context).filter { it.id in ids }.forEach { it.copy(enabled = false).save(context) }
                }
                pending.finish()
            }
            return
        }
        if (intent.action != "com.findnext.app.TRANSITION") return
        val event = GeofencingEvent.fromIntent(intent) ?: return
        if (event.hasError()) {
            if (event.errorCode == GeofenceStatusCodes.GEOFENCE_NOT_AVAILABLE)
                active.forEach { it.copy(enabled = false).save(context) }
            return
        }
        if (!context.canMonitor()) return
        val inside = when (event.geofenceTransition) {
            Geofence.GEOFENCE_TRANSITION_ENTER -> true
            Geofence.GEOFENCE_TRANSITION_EXIT -> false
            else -> return
        }
        val ids = event.triggeringGeofences?.map { it.requestId } ?: return
        context.ensureChannel()
        for (pin in active.filter { it.id in ids }) {
            val updated = pin.transition(inside, System.currentTimeMillis())
            if (updated == pin) continue
            updated.save(context)
            if (Build.VERSION.SDK_INT >= 33 && !context.granted(POST_NOTIFICATIONS)) continue
            val open = PendingIntent.getActivity(context, 1,
                Intent(context, MainActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP),
                PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT)
            val notification = androidx.core.app.NotificationCompat.Builder(context, CHANNEL)
                .setSmallIcon(R.drawable.ic_findnext).setContentTitle("FindNext")
                .setContentText(if (inside) "Arrived at ${pin.name}" else "Left ${pin.name}")
                .setVisibility(androidx.core.app.NotificationCompat.VISIBILITY_PRIVATE)
                .setContentIntent(open).setAutoCancel(true).build()
            try {
                context.getSystemService(NotificationManager::class.java).notify(pin.id, 1, notification)
            } catch (_: SecurityException) { /* Permission changed during delivery. */ }
        }
    }
}