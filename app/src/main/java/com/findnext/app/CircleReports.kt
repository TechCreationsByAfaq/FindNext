package com.findnext.app

import android.os.SystemClock
import androidx.compose.runtime.*
import com.google.firebase.Timestamp
import com.google.firebase.firestore.*
import kotlinx.coroutines.*
import kotlinx.coroutines.tasks.await
import java.util.Date

internal class CircleClock(private val base: Long) {
    fun now() = base + SystemClock.elapsedRealtime()
    fun expiry(remaining: Long = 120000L) = Timestamp(Date(now() + minOf(remaining, 120000L)))
}

// Anchor server time to elapsed time so changing the phone clock cannot extend a report.
internal suspend fun FirebaseFirestore.circleClock(uid: String): CircleClock =
    withTimeoutOrNull(20000L) { syncCircleClock(uid) } ?: error("Time synchronization timed out")

private suspend fun FirebaseFirestore.syncCircleClock(uid: String): CircleClock {
    val ref = collection("findnextClocks").document(uid)
    val before = SystemClock.elapsedRealtime()
    ref.set(mapOf("at" to FieldValue.serverTimestamp())).await()
    val snapshot = ref.get(Source.SERVER).await()
    check(!snapshot.metadata.hasPendingWrites())
    val stamp = requireNotNull(snapshot.getTimestamp("at")).toDate().time
    val after = SystemClock.elapsedRealtime()
    check(after - before < 20000L) { "Time synchronization timed out" }
    return CircleClock(stamp - (before + after) / 2)
}

internal data class CircleReports(val rows: List<DocumentSnapshot>, val error: String?)

@Composable
internal fun rememberReports(db: FirebaseFirestore?, code: String?, uid: String?, refresh: Int = 0): CircleReports {
    val rows = remember(db, code, uid, refresh) { mutableStateMapOf<String, DocumentSnapshot>() }
    val failures = remember(db, code, uid, refresh) { mutableStateMapOf<String, String>() }
    LaunchedEffect(db, code, uid, refresh) {
        if (db == null || code == null || uid == null) return@LaunchedEffect
        val clock = try { db.circleClock(uid) }
        catch (e: CancellationException) { throw e }
        catch (_: Exception) {
            failures[""] = "Could not sync server time. Reopen the family view to retry."
            return@LaunchedEffect
        }
        val circle = db.collection("findnextCircles").document(code)
        val jobs = mutableMapOf<String, Job>()
        val versions = mutableMapOf<String, Timestamp>()
        val listener = circle.collection("signals").addSnapshotListener(MetadataChanges.INCLUDE) { snap, error ->
            if (!isActive) return@addSnapshotListener
            if (snap == null || snap.metadata.isFromCache) {
                jobs.values.forEach { it.cancel() }
                jobs.clear()
                versions.clear()
                rows.clear()
                failures.clear()
                if (error != null) failures[""] = "Could not load family locations. Check access and refresh."
                return@addSnapshotListener
            }
            val ids = snap.documents.map { it.id }.toSet()
            for (id in versions.keys - ids) {
                jobs.remove(id)?.cancel()
                versions.remove(id)
                rows.remove(id)
                failures.remove(id)
            }
            for (signal in snap.documents) {
                val id = signal.id
                val stamp = signal.getTimestamp("updatedAt") ?: continue
                if (versions[id] == stamp) continue
                versions[id] = stamp
                jobs[id]?.cancel()
                jobs[id] = launch {
                    try {
                        val row = circle.collection("locations").document(id).get(Source.SERVER).await()
                        ensureActive()
                        val until = requireNotNull(row.getTimestamp("expiresAt")).toDate().time
                        requireNotNull(row.getGeoPoint("point"))
                        failures.remove(id)
                        if (until > clock.now()) rows[id] = row else rows.remove(id)
                    } catch (e: CancellationException) { throw e }
                    catch (e: Exception) {
                        rows.remove(id)
                        // Expired reports intentionally fail with permission denied.
                        if (e !is FirebaseFirestoreException || e.code != FirebaseFirestoreException.Code.PERMISSION_DENIED)
                            failures[id] = "Could not refresh a family location."
                    }
                }
            }
        }
        try {
            while (isActive) {
                delay(1000)
                rows.values.filter { it.getTimestamp("expiresAt")!!.toDate().time <= clock.now() }
                    .forEach { rows.remove(it.id) }
            }
        } finally { listener.remove() }
    }
    return CircleReports(rows.values.toList(), failures.values.firstOrNull())
}

internal suspend fun leaveCircle(db: FirebaseFirestore, code: String, uid: String) {
    val circle = db.collection("findnextCircles").document(code)
    db.batch().apply {
        delete(db.collection("findnextMemberships").document(uid))
        for (path in listOf("members", "locations", "signals")) delete(circle.collection(path).document(uid))
    }.commit().await()
}
