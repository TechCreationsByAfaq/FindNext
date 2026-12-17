package N3;

import android.content.SharedPreferences;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class p {

    /* renamed from: e, reason: collision with root package name */
    public static final Date f4211e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final Date f4212f = null;

    /* renamed from: a, reason: collision with root package name */
    public final SharedPreferences f4213a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f4214b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f4215c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f4216d;

    static {
        f4211e = new Date(-1);
        f4212f = new Date(-1);
    }

    public p(SharedPreferences r12) {
        this.f4213a = r12;
        this.f4214b = new Object();
        this.f4215c = new Object();
        this.f4216d = new Object();
    }

    public final o a() {
        Object r02 = this.f4215c;
        monitor-enter(r02);
        int r22 = this.f4213a.getInt("num_failed_fetches", 0);     // Catch: Throwable -> L7
        Date r32 = new Date(this.f4213a.getLong("backoff_end_time_in_millis", -1));     // Catch: Throwable -> L7
        o r12 = new o();     // Catch: Throwable -> L7
        r12.f4209a = r22;     // Catch: Throwable -> L7
        r12.f4210b = r32;     // Catch: Throwable -> L7
        monitor-exit(r02);     // Catch: Throwable -> L7
        return r12;
    L7:
        th = move-exception;
        throw th;
    }

    public final HashMap b() {
        JSONObject r12 = new JSONObject(this.f4213a.getString("customSignals", "{}"));     // Catch: JSONException -> L9
        HashMap r02 = new HashMap();     // Catch: JSONException -> L9
        Iterator<String> r22 = r12.keys();     // Catch: JSONException -> L9
    L4:
        if (r22.hasNext() == false) goto L8;
        String r32 = r22.next();     // Catch: JSONException -> L9
        r02.put(r32, r12.optString(r32));     // Catch: JSONException -> L9
        goto L4
    L8:
        return r02;
    L10:
        return new HashMap();
    }

    public final o c() {
        Object r02 = this.f4216d;
        monitor-enter(r02);
        int r22 = this.f4213a.getInt("num_failed_realtime_streams", 0);     // Catch: Throwable -> L7
        Date r32 = new Date(this.f4213a.getLong("realtime_backoff_end_time_in_millis", -1));     // Catch: Throwable -> L7
        o r12 = new o();     // Catch: Throwable -> L7
        r12.f4209a = r22;     // Catch: Throwable -> L7
        r12.f4210b = r32;     // Catch: Throwable -> L7
        monitor-exit(r02);     // Catch: Throwable -> L7
        return r12;
    L7:
        th = move-exception;
        throw th;
    }

    public final void d(int r52, Date r6) {
        Object r02 = this.f4215c;
        monitor-enter(r02);
        this.f4213a.edit().putInt("num_failed_fetches", r52).putLong("backoff_end_time_in_millis", r6.getTime()).apply();     // Catch: Throwable -> L7
        monitor-exit(r02);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final void e(String r42) {
        Object r02 = this.f4214b;
        monitor-enter(r02);
        this.f4213a.edit().putString("last_fetch_etag", r42).apply();     // Catch: Throwable -> L7
        monitor-exit(r02);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final void f(Date r6) {
        Object r02 = this.f4216d;
        monitor-enter(r02);
        this.f4213a.edit().putLong("realtime_backoff_end_time_in_millis", r6.getTime()).apply();     // Catch: Throwable -> L7
        monitor-exit(r02);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final void g(int r52, Date r6) {
        Object r02 = this.f4216d;
        monitor-enter(r02);
        this.f4213a.edit().putInt("num_failed_realtime_streams", r52).putLong("realtime_backoff_end_time_in_millis", r6.getTime()).apply();     // Catch: Throwable -> L7
        monitor-exit(r02);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final void h() {
        Object r02 = this.f4214b;
        monitor-enter(r02);
        this.f4213a.edit().putInt("last_fetch_status", 1).apply();     // Catch: Throwable -> L7
        monitor-exit(r02);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final void i() {
        Object r02 = this.f4214b;
        monitor-enter(r02);
        this.f4213a.edit().putInt("last_fetch_status", 2).apply();     // Catch: Throwable -> L7
        monitor-exit(r02);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
