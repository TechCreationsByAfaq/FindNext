package M3;

import B.O;
import B3.B;
import I.v;
import N3.k;
import N3.l;
import N3.p;
import N3.q;
import android.app.Application;
import android.content.Context;
import c3.C0794f;
import com.google.android.gms.common.api.internal.ComponentCallbacks2C0844d;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.remoteconfig.internal.ConfigFetchHttpClient;
import d3.C0983c;
import java.util.Collections;
import java.util.HashMap;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class j implements P3.a {
    public static final Random j = null;

    /* renamed from: k, reason: collision with root package name */
    public static final HashMap f4054k = null;

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f4055a;

    /* renamed from: b, reason: collision with root package name */
    public final Context f4056b;

    /* renamed from: c, reason: collision with root package name */
    public final ScheduledExecutorService f4057c;

    /* renamed from: d, reason: collision with root package name */
    public final C0794f f4058d;

    /* renamed from: e, reason: collision with root package name */
    public final F3.e f4059e;

    /* renamed from: f, reason: collision with root package name */
    public final C0983c f4060f;
    public final E3.b g;

    /* renamed from: h, reason: collision with root package name */
    public final String f4061h;

    /* renamed from: i, reason: collision with root package name */
    public final HashMap f4062i;

    static {
        j = new Random();
        f4054k = new HashMap();
    }

    public j(Context r22, ScheduledExecutorService r32, C0794f r42, F3.e r52, C0983c r6, E3.b r7) {
        this.f4055a = new HashMap();
        this.f4062i = new HashMap();
        this.f4056b = r22;
        this.f4057c = r32;
        this.f4058d = r42;
        this.f4059e = r52;
        this.f4060f = r6;
        this.g = r7;
        r42.a();
        this.f4061h = r42.f9839c.f9851b;
        AtomicReference r43 = i.f4053a;
        Application r23 = (Application) r22.getApplicationContext();
        AtomicReference r44 = i.f4053a;
        if (r44.get() != null) goto L10;
        i r53 = new i();
    L6:
        if (r44.compareAndSet(null, r53) == true) goto L7;
        if (r44.get() == null) goto L6;
    L7:
        ComponentCallbacks2C0844d.b(r23);
        ComponentCallbacks2C0844d.f10241e.a(r53);
    L10:
        Tasks.call(r32, new B(this, 2));
    }

    public final synchronized b a(C0794f r20, F3.e r21, C0983c r22, Executor r23, N3.e r24, N3.e r25, N3.e r26, k r27, l r28, p r29, O r30) {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (this.f4055a.containsKey("firebase") == true) goto L13;
        r20.a();     // Catch: Throwable -> L11
        if (r20.f9838b.equals("[DEFAULT]") == false) goto L9;
        C0983c r10 = r22;
    L10:
        b r15 = new b(r10, r23, r24, r25, r26, r27, r28, e(r20, r21, r27, r25, this.f4056b, r29), r30);     // Catch: Throwable -> L11
        r25.b();     // Catch: Throwable -> L11
        r26.b();     // Catch: Throwable -> L11
        r24.b();     // Catch: Throwable -> L11
        this.f4055a.put("firebase", r15);     // Catch: Throwable -> L11
        f4054k.put("firebase", r15);     // Catch: Throwable -> L11
        goto L13
    L9:
        r10 = null;
    L13:
        b r02 = (b) this.f4055a.get("firebase");     // Catch: Throwable -> L11
        monitor-exit(this);
        return r02;
    }

    public final N3.e b(String r6) {
        String r62 = "frc_" + this.f4061h + "_firebase_" + r6 + ".json";
        ScheduledExecutorService r02 = this.f4057c;
        Context r12 = this.f4056b;
        HashMap r22 = q.f4217c;
        monitor-enter(q.class);
        HashMap r32 = q.f4217c;     // Catch: Throwable -> L7
        if (r32.containsKey(r62) == true) goto L9;
        r32.put(r62, new q(r12, r62));     // Catch: Throwable -> L7
    L9:
        q r63 = (q) r32.get(r62);     // Catch: Throwable -> L7
        monitor-exit(q.class);
        return N3.e.d(r02, r63);
    L7:
        th = move-exception;
        throw th;
    }

    public final b c() {
        monitor-enter(this);
        N3.e r7 = b("fetch");     // Catch: Throwable -> L10
        N3.e r8 = b("activate");     // Catch: Throwable -> L10
        N3.e r9 = b("defaults");     // Catch: Throwable -> L10
        p r12 = new p(this.f4056b.getSharedPreferences("frc_" + this.f4061h + "_firebase_settings", 0));     // Catch: Throwable -> L10
        l r11 = new l(this.f4057c, r8, r9);     // Catch: Throwable -> L10
        C0794f r02 = this.f4058d;     // Catch: Throwable -> L10
        E3.b r13 = this.g;     // Catch: Throwable -> L10
        r02.a();     // Catch: Throwable -> L10
        if (r02.f9838b.equals("[DEFAULT]") == false) goto L7;
        C2.f r03 = new C2.f(r13);     // Catch: Throwable -> L10
    L8:
        if (r03 == null) goto L12;
        r11.a(new g(r03));     // Catch: Throwable -> L10
    L12:
        v r04 = new v(19, false);     // Catch: Throwable -> L10
        r04.f2902b = r8;     // Catch: Throwable -> L10
        r04.f2903c = r9;     // Catch: Throwable -> L10
        O r132 = new O(7, false);     // Catch: Throwable -> L10
        r132.f320d = Collections.newSetFromMap(new ConcurrentHashMap());     // Catch: Throwable -> L10
        r132.f318b = r04;     // Catch: Throwable -> L10
        ScheduledExecutorService r6 = this.f4057c;     // Catch: Throwable -> L10
        r132.f319c = r6;     // Catch: Throwable -> L10
        b r05 = a(this.f4058d, this.f4059e, this.f4060f, r6, r7, r8, r9, d(r7, r12), r11, r12, r132);     // Catch: Throwable -> L10
        monitor-exit(this);
        return r05;
    L7:
        r03 = null;
    L10:
        th = move-exception;
        throw th;
    }

    public final synchronized k d(N3.e r21, p r22) {
        monitor-enter(this);
        F3.e r32 = this.f4059e;     // Catch: Throwable -> L8
        C0794f r23 = this.f4058d;     // Catch: Throwable -> L8
        r23.a();     // Catch: Throwable -> L8
        if (r23.f9838b.equals("[DEFAULT]") == false) goto L10;
        E3.b r24 = this.g;     // Catch: Throwable -> L8
    L7:
        E3.b r42 = r24;
        ScheduledExecutorService r52 = this.f4057c;     // Catch: Throwable -> L8
        Random r6 = j;     // Catch: Throwable -> L8
        C0794f r25 = this.f4058d;     // Catch: Throwable -> L8
        r25.a();     // Catch: Throwable -> L8
        String r15 = r25.f9839c.f9850a;     // Catch: Throwable -> L8
        C0794f r26 = this.f4058d;     // Catch: Throwable -> L8
        r26.a();     // Catch: Throwable -> L8
        String r14 = r26.f9839c.f9851b;     // Catch: Throwable -> L8
        long r16 = r22.f4213a.getLong("fetch_timeout_in_seconds", 60);     // Catch: Throwable -> L8
        long r18 = r22.f4213a.getLong("fetch_timeout_in_seconds", 60);     // Catch: Throwable -> L8
        k r11 = new k(r32, r42, r52, r6, r21, new ConfigFetchHttpClient(this.f4056b, r14, r15, r16, r18), r22, this.f4062i);     // Catch: Throwable -> L8
        monitor-exit(this);
        return r11;
    L10:
        r24 = new h(0);     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        throw th;
    }

    public final synchronized O e(C0794f r10, F3.e r11, k r12, N3.e r13, Context r14, p r15) {
        monitor-enter(this);
        O r8 = new O(r10, r11, r12, r13, r14, r15, this.f4057c);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r8;
    L6:
        th = move-exception;
        throw th;
    }
}
