package N3;

import B3.RunnableC0078c;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.util.Log;
import c3.C0794f;
import c3.C0798j;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Random;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class n {

    /* renamed from: s, reason: collision with root package name */
    public static final int[] f4191s = null;

    /* renamed from: t, reason: collision with root package name */
    public static final Pattern f4192t = null;

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashSet f4193a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f4194b;

    /* renamed from: c, reason: collision with root package name */
    public int f4195c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f4196d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f4197e;

    /* renamed from: f, reason: collision with root package name */
    public HttpURLConnection f4198f;
    public c g;

    /* renamed from: h, reason: collision with root package name */
    public final ScheduledExecutorService f4199h;

    /* renamed from: i, reason: collision with root package name */
    public final k f4200i;
    public final C0794f j;

    /* renamed from: k, reason: collision with root package name */
    public final F3.e f4201k;

    /* renamed from: l, reason: collision with root package name */
    public final e f4202l;

    /* renamed from: m, reason: collision with root package name */
    public final Context f4203m;

    /* renamed from: n, reason: collision with root package name */
    public final String f4204n;

    /* renamed from: o, reason: collision with root package name */
    public final Random f4205o;

    /* renamed from: p, reason: collision with root package name */
    public final G2.a f4206p;

    /* renamed from: q, reason: collision with root package name */
    public final p f4207q;

    /* renamed from: r, reason: collision with root package name */
    public final Object f4208r;

    static {
        f4191s = new int[]{2, 4, 8, 16, 32, 64, 128, 256};
        f4192t = Pattern.compile("^[^:]+:([0-9]+):(android|ios|web):([0-9a-f]+)");
    }

    public n(C0794f r22, F3.e r32, k r42, e r52, Context r6, LinkedHashSet r7, p r8, ScheduledExecutorService r9) {
        this.f4193a = r7;
        this.f4194b = false;
        this.f4199h = r9;
        this.f4205o = new Random();
        this.f4195c = Math.max(8 - r8.c().f4209a, 1);
        this.f4206p = G2.a.f2708a;
        this.j = r22;
        this.f4200i = r42;
        this.f4201k = r32;
        this.f4202l = r52;
        this.f4203m = r6;
        this.f4204n = "firebase";
        this.f4207q = r8;
        this.f4196d = false;
        this.f4197e = false;
        this.f4208r = new Object();
    }

    public static boolean d(int r12) {
        if (r12 != 408) goto L5;
    L14:
        return true;
    L5:
        if (r12 == 429) goto L14;
        if (r12 == 502) goto L14;
        if (r12 == 503) goto L14;
        if (r12 == 504) goto L14;
        return false;
    }

    public static String f(InputStream r32) {
        StringBuilder r02 = new StringBuilder();
        BufferedReader r12 = new BufferedReader(new InputStreamReader(r32));     // Catch: IOException -> L8
    L4:
        String r33 = r12.readLine();     // Catch: IOException -> L8
        if (r33 == null) goto L13;
        r02.append(r33);     // Catch: IOException -> L8
    L13:
        return r02.toString();
    L9:
        if (r02.length() != 0) goto L13;
        return "Unable to connect to the server, access is forbidden. HTTP status code: 403";
    }

    public final synchronized boolean a() {
        monitor-enter(this);
    L12:
        th = move-exception;
        throw th;
    L4:
        if (this.f4193a.isEmpty() == false) goto L6;
    L14:
        boolean r02 = false;
    L15:
        monitor-exit(this);
        return r02;
    L6:
        if (this.f4194b == true) goto L14;
        if (this.f4196d == true) goto L14;
        if (this.f4197e == true) goto L14;
        r02 = true;
        goto L15
    }

    public final void b(InputStream r32, InputStream r42) {
        HttpURLConnection r02 = this.f4198f;
        if (r02 == null) goto L8;
        if (this.f4197e == true) goto L8;
        r02.disconnect();
    L8:
        if (r32 != null) goto L19;
    L13:
        if (r42 == null) goto L23;
        r42.close();     // Catch: IOException -> L16
        return;
    L16:
        e = move-exception;
        Log.d("FirebaseRemoteConfig", "Error closing connection stream.", e);
        return;
    L23:
        return;
    L19:
        r32.close();     // Catch: IOException -> L11
    L11:
        e = move-exception;
        Log.d("FirebaseRemoteConfig", "Error closing connection stream.", e);
        goto L13
    }

    public final String c(String r42) {
        C0794f r02 = this.j;
        r02.a();
        Matcher r03 = f4192t.matcher(r02.f9839c.f9851b);
        if (r03.matches() == false) goto L5;
        String r04 = r03.group(1);
    L7:
        return "https://firebaseremoteconfigrealtime.googleapis.com/v1/projects/" + r04 + "/namespaces/" + r42 + ":streamFetchInvalidations";
    L5:
        r04 = null;
        goto L7
    }

    public final synchronized void e(long r42) {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (a() == true) goto L7;
        monitor-exit(this);
        return;
    L7:
        int r02 = this.f4195c;     // Catch: Throwable -> L10
        if (r02 <= 0) goto L13;
        this.f4195c = r02 - 1;     // Catch: Throwable -> L10
        this.f4199h.schedule(new RunnableC0078c(this, 4), r42, TimeUnit.MILLISECONDS);     // Catch: Throwable -> L10
    L15:
        monitor-exit(this);
        return;
    L13:
        if (this.f4197e == true) goto L15;
        new M3.c("Unable to connect to the server. Check your connection and try again.");     // Catch: Throwable -> L10
        g();     // Catch: Throwable -> L10
        goto L15
    }

    public final synchronized void g() {
        monitor-enter(this);
        Iterator r02 = this.f4193a.iterator();     // Catch: Throwable -> L8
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

    public final synchronized void h() {
        monitor-enter(this);
        this.f4195c = 8;     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final synchronized void i() {
        monitor-enter(this);
        this.f4206p.getClass();     // Catch: Throwable -> L6
        Date r02 = new Date(System.currentTimeMillis());     // Catch: Throwable -> L6
        e(Math.max(0, this.f4207q.c().f4210b.getTime() - r02.getTime()));     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void j(boolean r12) {
        monitor-enter(this);
        this.f4194b = r12;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final void k(boolean r42) {
        Object r02 = this.f4208r;
        monitor-enter(r02);
        this.f4197e = r42;     // Catch: Throwable -> L13
        c r12 = this.g;     // Catch: Throwable -> L13
        if (r12 == null) goto L8;
        r12.j = r42;     // Catch: Throwable -> L13
    L8:
        if (Build.VERSION.SDK_INT < 26) goto L15;
        if (r42 == false) goto L15;
        HttpURLConnection r43 = this.f4198f;     // Catch: Throwable -> L13
        if (r43 == null) goto L15;
        r43.disconnect();     // Catch: Throwable -> L13
    L15:
        monitor-exit(r02);     // Catch: Throwable -> L13
        return;
    L13:
        th = move-exception;
        throw th;
    }

    public final void l(HttpURLConnection r7, String r8, String r9) {
        r7.setRequestMethod("POST");
        r7.setRequestProperty("X-Goog-Firebase-Installations-Auth", r9);
        C0794f r92 = this.j;
        r92.a();
        C0798j r02 = r92.f9839c;
        r7.setRequestProperty("X-Goog-Api-Key", r02.f9850a);
        Context r12 = this.f4203m;
        r7.setRequestProperty("X-Android-Package", r12.getPackageName());
        String r42 = null;
        byte[] r52 = G2.b.c(r12, r12.getPackageName());     // Catch: PackageManager.NameNotFoundException -> L9
        if (r52 != null) goto L7;
        Log.e("FirebaseRemoteConfig", "Could not get fingerprint hash for package: " + r12.getPackageName());     // Catch: PackageManager.NameNotFoundException -> L9
    L6:
        String r13 = null;
    L10:
        r7.setRequestProperty("X-Android-Cert", r13);
        r7.setRequestProperty("X-Google-GFE-Can-Retry", "yes");
        r7.setRequestProperty("X-Accept-Response-Streaming", "true");
        r7.setRequestProperty("Content-Type", "application/json");
        r7.setRequestProperty("Accept", "application/json");
        HashMap r14 = new HashMap();
        r92.a();
        Matcher r22 = f4192t.matcher(r02.f9851b);
        if (r22.matches() == false) goto L13;
        r42 = r22.group(1);
    L13:
        r14.put("project", r42);
        r14.put("namespace", this.f4204n);
        r14.put("lastKnownVersionNumber", Long.toString(this.f4200i.g.f4213a.getLong("last_template_version", 0)));
        r92.a();
        r14.put("appId", r02.f9851b);
        r14.put("sdkVersion", "23.0.1");
        r14.put("appInstanceId", r8);
        byte[] r82 = new JSONObject(r14).toString().getBytes("utf-8");
        BufferedOutputStream r93 = new BufferedOutputStream(r7.getOutputStream());
        r93.write(r82);
        r93.flush();
        r93.close();
        return;
    L7:
        r13 = G2.b.a(r52);     // Catch: PackageManager.NameNotFoundException -> L9
    L9:
        Log.i("FirebaseRemoteConfig", "No such package: " + r12.getPackageName());
        goto L6
    }

    public final synchronized c m(HttpURLConnection r10) {
        monitor-enter(this);
        m r52 = new m(this);     // Catch: Throwable -> L6
        c r8 = new c(r10, this.f4200i, this.f4202l, this.f4193a, r52, this.f4199h, this.f4207q);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r8;
    L6:
        th = move-exception;
        throw th;
    }

    public final void n(Date r9) {
        p r02 = this.f4207q;
        int r12 = r02.c().f4209a + 1;
        int r22 = 8;
        if (r12 >= 8) goto L5;
        r22 = r12;
    L5:
        r02.g(r12, new Date(r9.getTime() + ((TimeUnit.MINUTES.toMillis(f4191s[r22 - 1]) / 2) + this.f4205o.nextInt((int) r2))));
    }
}
