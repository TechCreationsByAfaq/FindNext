package F3;

import I.v;
import android.content.SharedPreferences;
import android.net.TrafficStats;
import android.text.TextUtils;
import android.util.Log;
import c3.C0794f;
import com.google.android.gms.common.internal.I;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;
import k3.m;
import org.json.JSONException;
import org.json.JSONObject;
import u.AbstractC1756i;

/* loaded from: classes.dex */
public final class d implements e {

    /* renamed from: m, reason: collision with root package name */
    public static final Object f2259m = null;

    /* renamed from: a, reason: collision with root package name */
    public final C0794f f2260a;

    /* renamed from: b, reason: collision with root package name */
    public final H3.c f2261b;

    /* renamed from: c, reason: collision with root package name */
    public final v f2262c;

    /* renamed from: d, reason: collision with root package name */
    public final k f2263d;

    /* renamed from: e, reason: collision with root package name */
    public final m f2264e;

    /* renamed from: f, reason: collision with root package name */
    public final i f2265f;
    public final Object g;

    /* renamed from: h, reason: collision with root package name */
    public final ExecutorService f2266h;

    /* renamed from: i, reason: collision with root package name */
    public final l3.k f2267i;
    public String j;

    /* renamed from: k, reason: collision with root package name */
    public final HashSet f2268k;

    /* renamed from: l, reason: collision with root package name */
    public final ArrayList f2269l;

    static {
        f2259m = new Object();
        new AtomicInteger(1);
    }

    public d(C0794f r6, E3.b r7, ExecutorService r8, l3.k r9) {
        r6.a();
        H3.c r02 = new H3.c(r6.f9837a, r7);
        v r72 = new v(r6);
        if (W3.a.f7178a != null) goto L5;
        W3.a.f7178a = new W3.a();
    L5:
        W3.a r12 = W3.a.f7178a;
        if (k.f2277d != null) goto L8;
        k.f2277d = new k(r12);
    L8:
        k r13 = k.f2277d;
        m r22 = new m(new b(r6, 0));
        i r32 = new i();
        this.g = new Object();
        this.f2268k = new HashSet();
        this.f2269l = new ArrayList();
        this.f2260a = r6;
        this.f2261b = r02;
        this.f2262c = r72;
        this.f2263d = r13;
        this.f2264e = r22;
        this.f2265f = r32;
        this.f2266h = r8;
        this.f2267i = r9;
    }

    public final void a(j r32) {
        Object r02 = this.g;
        monitor-enter(r02);
        this.f2269l.add(r32);     // Catch: Throwable -> L7
        monitor-exit(r02);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final void b() {
        Object r02 = f2259m;
        monitor-enter(r02);
        C0794f r12 = this.f2260a;     // Catch: Throwable -> L17
        r12.a();     // Catch: Throwable -> L17
        v r13 = v.h(r12.f9837a);     // Catch: Throwable -> L17
        G3.b r22 = this.f2262c.R();     // Catch: Throwable -> L13
        int r32 = r22.f2731b;     // Catch: Throwable -> L13
        boolean r42 = true;
        if (r32 == 2) goto L10;
        if (r32 == 1) goto L10;
        r42 = false;
    L10:
        if (r42 == false) goto L15;
        String r33 = h(r22);     // Catch: Throwable -> L13
        v r43 = this.f2262c;     // Catch: Throwable -> L13
        G3.a r23 = r22.a();     // Catch: Throwable -> L13
        r23.f2722a = r33;     // Catch: Throwable -> L13
        r23.f2723b = 3;     // Catch: Throwable -> L13
        r22 = r23.a();     // Catch: Throwable -> L13
        r43.M(r22);     // Catch: Throwable -> L13
    L15:
        if (r13 == null) goto L19;
        r13.S();     // Catch: Throwable -> L17
    L19:
        monitor-exit(r02);     // Catch: Throwable -> L17
        k(r22);
        this.f2267i.execute(new c(this, 2));
        return;
    L13:
        th = move-exception;
        if (r13 == null) goto L24;
        r13.S();     // Catch: Throwable -> L17
    L24:
        throw th;     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        throw th;
    }

    public final G3.b c(G3.b r18) {
        C0794f r22 = this.f2260a;
        r22.a();
        String r32 = r22.f9839c.f9850a;
        r22.a();
        String r23 = r22.f9839c.g;
        String r42 = r18.f2733d;
        H3.c r52 = this.f2261b;
        H3.d r6 = r52.f2791c;
        if (r6.b() == false) goto L71;
        URL r7 = H3.c.a("projects/" + r23 + "/installations/" + r18.f2730a + "/authTokens:generate");
        int r10 = 0;
    L6:
        if (r10 > 1) goto L69;
        TrafficStats.setThreadStatsTag(32771);
        HttpURLConnection r12 = r52.c(r7, r32);
        r12.setRequestMethod("POST");     // Catch: Throwable -> L19 Throwable -> L63
        r12.addRequestProperty("Authorization", "FIS_v2 " + r42);     // Catch: Throwable -> L19 Throwable -> L63
        r12.setDoOutput(true);     // Catch: Throwable -> L19 Throwable -> L63
        H3.c.h(r12);     // Catch: Throwable -> L19 Throwable -> L63
        int r13 = r12.getResponseCode();     // Catch: Throwable -> L19 Throwable -> L63
        r6.d(r13);     // Catch: Throwable -> L19 Throwable -> L63
        if (r13 >= 200) goto L11;
    L13:
        boolean r14 = false;
    L15:
        if (r14 == false) goto L20;
        H3.b r24 = H3.c.f(r12);     // Catch: Throwable -> L19 Throwable -> L63
    L17:
        r12.disconnect();
        TrafficStats.clearThreadStatsTag();
    L47:
        int r33 = AbstractC1756i.e(r24.f2786c);
        if (r33 != 0) goto L50;
        k r34 = this.f2263d;
        r34.getClass();
        TimeUnit r43 = TimeUnit.MILLISECONDS;
        r34.f2278a.getClass();
        long r35 = r43.toSeconds(System.currentTimeMillis());
        G3.a r02 = r18.a();
        r02.f2724c = r24.f2784a;
        r02.f2726e = r24.f2785b;
        byte r25 = (byte) (r02.f2728h | 1);
        r02.f2727f = r35;
        r02.f2728h = (byte) (r25 | 2);
        return r02.a();
    L50:
        if (r33 != 1) goto L52;
        G3.a r03 = r18.a();
        r03.g = "BAD CONFIG";
        r03.f2723b = 5;
        return r03.a();
    L52:
        if (r33 != 2) goto L56;
        l(null);
        G3.a r04 = r18.a();
        r04.f2723b = 2;
        return r04.a();
    L56:
        throw new f("Firebase Installations Service is unavailable. Please try again later.");
    L20:
        H3.c.b(r12, null, r32, r23);     // Catch: Throwable -> L19 Throwable -> L19 Throwable -> L63
        HttpURLConnection r16 = r12;
        if (r13 == 401) goto L44;
        if (r13 == 404) goto L44;
        if (r13 == 429) goto L40;
        if (r13 < 500) goto L33;
        if (r13 < 600) goto L32;
    L33:
        Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");     // Catch: Throwable -> L72 Throwable -> L41
        if (((byte) (0 | 1)) != 1) goto L38;
        H3.b r9 = new H3.b(null, 0, 2);     // Catch: Throwable -> L72 Throwable -> L41
    L36:
        r16.disconnect();
        TrafficStats.clearThreadStatsTag();
        r24 = r9;
        goto L47
    L38:
        throw new IllegalStateException("Missing required properties: tokenExpirationTimestamp");     // Catch: Throwable -> L72 Throwable -> L72 Throwable -> L41
    L40:
        throw new f("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");     // Catch: Throwable -> L72 Throwable -> L72 Throwable -> L41
    L44:
        if (((byte) (0 | 1)) != 1) goto L62;
        r9 = new H3.b(null, 0, 3);     // Catch: Throwable -> L72 Throwable -> L72 Throwable -> L41
        goto L36
    L62:
        throw new IllegalStateException("Missing required properties: tokenExpirationTimestamp");     // Catch: Throwable -> L72 Throwable -> L72 Throwable -> L41
    L41:
        th = th;
    L65:
        r16.disconnect();
        TrafficStats.clearThreadStatsTag();
        throw th;
    L32:
        r16.disconnect();
        TrafficStats.clearThreadStatsTag();
        r10 = r10 + 1;
        goto L6
    L11:
        if (r13 >= 300) goto L13;
        r14 = true;
    L63:
        th = th;
        r16 = r12;
    L19:
        r16 = r12;
        goto L32
    L69:
        throw new f("Firebase Installations Service is unavailable. Please try again later.");
    L71:
        throw new f("Firebase Installations Service is unavailable. Please try again later.");
    }

    public final Task d() {
        g();
        monitor-enter(this);
        String r02 = this.j;     // Catch: Throwable -> L11
        monitor-exit(this);
        if (r02 != null) goto L8;
        TaskCompletionSource r03 = new TaskCompletionSource();
        a(new h(r03));
        Task r04 = r03.getTask();
        this.f2266h.execute(new c(this, 0));
        return r04;
    L8:
        return Tasks.forResult(r02);
    L11:
        th = move-exception;
        throw th;
    }

    public final Task e() {
        g();
        TaskCompletionSource r02 = new TaskCompletionSource();
        a(new g(this.f2263d, r02));
        Task r03 = r02.getTask();
        c r12 = new c(this, 1);
        this.f2266h.execute(r12);
        return r03;
    }

    public final void f(G3.b r42) {
        Object r02 = f2259m;
        monitor-enter(r02);
        C0794f r12 = this.f2260a;     // Catch: Throwable -> L8
        r12.a();     // Catch: Throwable -> L8
        v r13 = v.h(r12.f9837a);     // Catch: Throwable -> L8
        this.f2262c.M(r42);     // Catch: Throwable -> L12
        if (r13 == null) goto L10;
        r13.S();     // Catch: Throwable -> L8
    L10:
        monitor-exit(r02);     // Catch: Throwable -> L8
        return;
    L12:
        th = move-exception;
        if (r13 == null) goto L15;
        r13.S();     // Catch: Throwable -> L8
    L15:
        throw th;     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        throw th;
    }

    public final void g() {
        C0794f r02 = this.f2260a;
        r02.a();
        I.f(r02.f9839c.f9851b, "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        r02.a();
        I.f(r02.f9839c.g, "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        r02.a();
        I.f(r02.f9839c.f9850a, "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        r02.a();
        String r12 = r02.f9839c.f9851b;
        Pattern r42 = k.f2276c;
        I.a("Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.", r12.contains(":"));
        r02.a();
        String r03 = r02.f9839c.f9850a;
        I.a("Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.", k.f2276c.matcher(r03).matches());
    }

    public final String h(G3.b r32) {
        C0794f r02 = this.f2260a;
        r02.a();
        if (r02.f9838b.equals("CHIME_ANDROID_SDK") == true) goto L7;
        C0794f r03 = this.f2260a;
        r03.a();
        if ("[DEFAULT]".equals(r03.f9838b) == true) goto L7;
    L24:
        this.f2265f.getClass();
        return i.a();
    L7:
        if (r32.f2731b != 1) goto L24;
        G3.c r33 = (G3.c) this.f2264e.get();
        SharedPreferences r04 = r33.f2737a;
        monitor-enter(r04);
        String r12 = r33.a();     // Catch: Throwable -> L14
        if (r12 == null) goto L16;
        monitor-exit(r04);     // Catch: Throwable -> L14
    L19:
        if (TextUtils.isEmpty(r12) == false) goto L27;
        this.f2265f.getClass();
        return i.a();
    L27:
        return r12;
    L16:
        r12 = r33.b();     // Catch: Throwable -> L14
        monitor-exit(r04);     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [H3.c] */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [H3.a] */
    public final G3.b i(G3.b r23) {
        String r22 = r23.f2730a;
        String r52 = null;
        if (r22 != null) goto L5;
    L28:
        H3.c r24 = this.f2261b;
        C0794f r6 = this.f2260a;
        r6.a();
        String r62 = r6.f9839c.f9850a;
        String r7 = r23.f2730a;
        C0794f r8 = this.f2260a;
        r8.a();
        String r82 = r8.f9839c.g;
        C0794f r9 = this.f2260a;
        r9.a();
        String r92 = r9.f9839c.f9851b;
        H3.d r10 = r24.f2791c;
        if (r10.b() == false) goto L79;
        URL r11 = H3.c.a("projects/" + r82 + "/installations");
        int r13 = 0;
        H3.a r25 = r24;
    L32:
        if (r13 > 1) goto L77;
        TrafficStats.setThreadStatsTag(32769);
        HttpURLConnection r15 = r25.c(r11, r62);
        r15.setRequestMethod("POST");     // Catch: Throwable -> L37 Throwable -> L81
        r15.setDoOutput(true);     // Catch: Throwable -> L37 Throwable -> L81
        if (r52 == null) goto L39;
        r15.addRequestProperty("x-goog-fis-android-iid-migration-auth", r52);     // Catch: Throwable -> L37 Throwable -> L81
    L39:
        H3.c.g(r15, r7, r92);     // Catch: Throwable -> L37 Throwable -> L81
        int r42 = r15.getResponseCode();     // Catch: Throwable -> L37 Throwable -> L81
        r10.d(r42);     // Catch: Throwable -> L37 Throwable -> L81
        if (r42 >= 200) goto L43;
    L45:
        boolean r32 = false;
    L46:
        if (r32 == false) goto L85;
        H3.a r26 = H3.c.e(r15);     // Catch: Throwable -> L37 Throwable -> L49
        r15.disconnect();
        TrafficStats.clearThreadStatsTag();
        r25 = r26;
    L60:
        int r33 = AbstractC1756i.e(r25.f2783e);
        if (r33 == 0) goto L67;
        if (r33 != 1) goto L66;
        G3.a r02 = r23.a();
        r02.g = "BAD CONFIG";
        r02.f2723b = 5;
        return r02.a();
    L66:
        throw new f("Firebase Installations Service is unavailable. Please try again later.");
    L67:
        String r34 = r25.f2780b;
        String r43 = r25.f2781c;
        k r53 = this.f2263d;
        r53.getClass();
        TimeUnit r63 = TimeUnit.MILLISECONDS;
        r53.f2278a.getClass();
        long r54 = r63.toSeconds(System.currentTimeMillis());
        H3.b r27 = r25.f2782d;
        String r72 = r27.f2784a;
        long r83 = r27.f2785b;
        G3.a r03 = r23.a();
        r03.f2722a = r34;
        r03.f2723b = 4;
        r03.f2724c = r72;
        r03.f2725d = r43;
        r03.f2726e = r83;
        byte r28 = (byte) (r03.f2728h | 1);
        r03.f2727f = r54;
        r03.f2728h = (byte) (r28 | 2);
        return r03.a();
    L85:
        H3.c.b(r15, r92, r62, r82);     // Catch: Throwable -> L37 Throwable -> L49 Throwable -> L49
        if (r42 == 429) goto L71;
        if (r42 >= 500) goto L56;
    L58:
        Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");     // Catch: Throwable -> L37 Throwable -> L49 Throwable -> L49
        H3.a r35 = new H3.a(null, null, null, null, 2);     // Catch: Throwable -> L37 Throwable -> L49 Throwable -> L49
        r15.disconnect();
        TrafficStats.clearThreadStatsTag();
        r25 = r35;
        goto L60
    L56:
        if (r42 >= 600) goto L58;
        r15.disconnect();
        TrafficStats.clearThreadStatsTag();
    L75:
        r13 = r13 + 1;
        r25 = r25;
        goto L32
    L71:
        throw new f("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");     // Catch: Throwable -> L37 Throwable -> L81 Throwable -> L81
    L43:
        if (r42 >= 300) goto L45;
        r32 = true;
    L37:
        th = move-exception;
        r15.disconnect();
        TrafficStats.clearThreadStatsTag();
        throw th;
    L74:
        r15.disconnect();
        TrafficStats.clearThreadStatsTag();
        goto L75
    L77:
        throw new f("Firebase Installations Service is unavailable. Please try again later.");
    L79:
        throw new f("Firebase Installations Service is unavailable. Please try again later.");
    L5:
        if (r22.length() != 11) goto L28;
        G3.c r29 = (G3.c) this.f2264e.get();
        SharedPreferences r64 = r29.f2737a;
        monitor-enter(r64);
        String[] r73 = G3.c.f2736c;     // Catch: Throwable -> L21
        int r84 = 0;
    L9:
        if (r84 >= 4) goto L24;
        String r93 = r73[r84];     // Catch: Throwable -> L21
        String r94 = r29.f2737a.getString("|T|" + r29.f2738b + "|" + r93, null);     // Catch: Throwable -> L21
        if (r94 == null) goto L23;
        if (r94.isEmpty() == true) goto L23;
        if (r94.startsWith("{") == true) goto L88;
        r52 = r94;
    L19:
        monitor-exit(r64);     // Catch: Throwable -> L21
        goto L28
    L88:
        r52 = new JSONObject(r94).getString("token");     // Catch: JSONException -> L80 Throwable -> L21
    L23:
        r84 = r84 + 1;     // Catch: Throwable -> L21
        goto L9
    L24:
        monitor-exit(r64);     // Catch: Throwable -> L21
    L21:
        th = move-exception;
        throw th;
    }

    public final void j(Exception r42) {
        Object r02 = this.g;
        monitor-enter(r02);
        Iterator r12 = this.f2269l.iterator();     // Catch: Throwable -> L10
    L6:
        if (r12.hasNext() == false) goto L12;
        if (((j) r12.next()).b(r42) == false) goto L6;
        r12.remove();     // Catch: Throwable -> L10
        goto L6
    L12:
        monitor-exit(r02);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }

    public final void k(G3.b r42) {
        Object r02 = this.g;
        monitor-enter(r02);
        Iterator r12 = this.f2269l.iterator();     // Catch: Throwable -> L10
    L6:
        if (r12.hasNext() == false) goto L12;
        if (((j) r12.next()).a(r42) == false) goto L6;
        r12.remove();     // Catch: Throwable -> L10
        goto L6
    L12:
        monitor-exit(r02);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }

    public final synchronized void l(String r12) {
        monitor-enter(this);
        this.j = r12;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void m(G3.b r22, G3.b r32) {
        monitor-enter(this);
    L14:
        th = move-exception;
        throw th;
    L4:
        if (this.f2268k.size() != 0) goto L6;
    L18:
        monitor-exit(this);
        return;
    L6:
        if (TextUtils.equals(r22.f2730a, r32.f2730a) == true) goto L18;
        Iterator r23 = this.f2268k.iterator();     // Catch: Throwable -> L14
        if (r23.hasNext() == false) goto L18;
        if (r23.next() != null) goto L17;
        throw null;     // Catch: Throwable -> L14
    L17:
        throw new ClassCastException();     // Catch: Throwable -> L14
    }
}
