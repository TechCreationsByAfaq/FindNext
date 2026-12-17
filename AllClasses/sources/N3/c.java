package N3;

import android.util.Log;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Random;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashSet f4138a;

    /* renamed from: b, reason: collision with root package name */
    public final HttpURLConnection f4139b;

    /* renamed from: c, reason: collision with root package name */
    public final k f4140c;

    /* renamed from: d, reason: collision with root package name */
    public final e f4141d;

    /* renamed from: e, reason: collision with root package name */
    public final m f4142e;

    /* renamed from: f, reason: collision with root package name */
    public final ScheduledExecutorService f4143f;
    public final Random g;

    /* renamed from: h, reason: collision with root package name */
    public final G2.a f4144h;

    /* renamed from: i, reason: collision with root package name */
    public final p f4145i;
    public boolean j;

    public c(HttpURLConnection r12, k r22, e r32, LinkedHashSet r42, m r52, ScheduledExecutorService r6, p r7) {
        this.f4139b = r12;
        this.f4140c = r22;
        this.f4141d = r32;
        this.f4138a = r42;
        this.f4142e = r52;
        this.f4143f = r6;
        this.g = new Random();
        this.j = false;
        this.f4145i = r7;
        this.f4144h = G2.a.f2708a;
    }

    public final void a(int r32, long r42) {
        if (r32 != 0) goto L5;
        new M3.f("Unable to fetch the latest version of the template.");
        d();
        return;
    L5:
        int r02 = this.g.nextInt(4);
        this.f4143f.schedule(new b(this, r32, r42), r02, TimeUnit.SECONDS);
    }

    public final void b(InputStream r7) {
        BufferedReader r02 = new BufferedReader(new InputStreamReader(r7, "utf-8"));
        String r72 = "";
    L3:
        String r12 = r02.readLine();
        if (r12 == null) goto L43;
        r72 = S0.r.q(r72, r12);
        if (r12.contains("}") == false) goto L3;
        int r13 = r72.indexOf(123);
        int r22 = r72.lastIndexOf(125);
        String r32 = "";
        if (r13 < 0) goto L14;
        if (r22 < 0) goto L14;
        if (r13 >= r22) goto L14;
        r32 = r72.substring(r13, r22 + 1);
    L14:
        r72 = r32;
        if (r72.isEmpty() == true) goto L3;
        JSONObject r14 = new JSONObject(r72);     // Catch: JSONException -> L22
        if (r14.has("featureDisabled") == true) goto L20;
    L24:
        monitor-enter(this);     // Catch: JSONException -> L22
        boolean r73 = this.f4138a.isEmpty();     // Catch: Throwable -> L38
        monitor-exit(this);     // Catch: JSONException -> L22
        if (r73 == true) goto L43;
        if (r14.has("latestTemplateVersionNumber") == false) goto L35;
        long r23 = this.f4140c.g.f4213a.getLong("last_template_version", 0);     // Catch: JSONException -> L22
        long r42 = r14.getLong("latestTemplateVersionNumber");     // Catch: JSONException -> L22
        if (r42 <= r23) goto L35;
        a(3, r42);     // Catch: JSONException -> L22
    L35:
        if (r14.has("retryIntervalSeconds") == false) goto L42;
        e(r14.getInt("retryIntervalSeconds"));     // Catch: JSONException -> L22
    L42:
        r72 = "";
        goto L3
    L38:
        th = move-exception;
        throw th;     // Catch: JSONException -> L22
    L20:
        if (r14.getBoolean("featureDisabled") == false) goto L24;
        m r74 = this.f4142e;     // Catch: JSONException -> L22
        new M3.f("The server is temporarily unavailable. Try again in a few minutes.");     // Catch: JSONException -> L22
        r74.a();     // Catch: JSONException -> L22
    L22:
        e = move-exception;
        new M3.c("Unable to parse config update message.", e.getCause());
        d();
        Log.e("FirebaseRemoteConfig", "Unable to parse latest config update message.", e);
    L43:
        r02.close();
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0018 -> B:27:0x002d). Please report as a decompilation issue!!! */
    public final void c() {
        HttpURLConnection r22 = this.f4139b;
        if (r22 != null) goto L5;
        return;
    L5:
        InputStream r32 = null;
        r32 = r22.getInputStream();     // Catch: Throwable -> L12 IOException -> L14
        b(r32);     // Catch: Throwable -> L12 IOException -> L14
        if (r32 == null) goto L27;
        r32.close();     // Catch: IOException -> L10
    L27:
        return;
    L10:
        e = move-exception;
        Log.d("FirebaseRemoteConfig", "Exception thrown when closing connection stream. Retrying connection...", e);
    L14:
        e = move-exception;
        if (this.j == true) goto L18;
        Log.d("FirebaseRemoteConfig", "Real-time connection was closed due to an exception.", e);     // Catch: Throwable -> L12
    L18:
        if (r32 == null) goto L34;
        r32.close();     // Catch: IOException -> L10
        goto L27
    L34:
        return;
    L12:
        th = move-exception;
        if (0 != 0) goto L30;
    L26:
        throw th;
    L30:
        r32.close();     // Catch: IOException -> L24
    L24:
        e = move-exception;
        Log.d("FirebaseRemoteConfig", "Exception thrown when closing connection stream. Retrying connection...", e);
        goto L26
    }

    public final synchronized void d() {
        monitor-enter(this);
        Iterator r02 = this.f4138a.iterator();     // Catch: Throwable -> L8
    L4:
        if (r02.hasNext() == false) goto L10;
        ((m) r02.next()).a();     // Catch: Throwable -> L8
        goto L4
    L10:
        monitor-exit(this);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public final synchronized void e(int r6) {
        monitor-enter(this);
        this.f4144h.getClass();     // Catch: Throwable -> L6
        this.f4145i.f(new Date(new Date(System.currentTimeMillis()).getTime() + (r6 * 1000)));     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
