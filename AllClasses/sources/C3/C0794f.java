package c3;

import android.app.Application;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Trace;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import c5.p0;
import com.google.android.gms.common.api.internal.ComponentCallbacks2C0844d;
import com.google.android.gms.common.internal.I;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.components.ComponentDiscoveryService;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.provider.FirebaseInitProvider;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import r.C1595d;
import r.C1596e;

/* renamed from: c3.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0794f {
    public static final Object j = null;

    /* renamed from: k, reason: collision with root package name */
    public static final C1596e f9836k = null;

    /* renamed from: a, reason: collision with root package name */
    public final Context f9837a;

    /* renamed from: b, reason: collision with root package name */
    public final String f9838b;

    /* renamed from: c, reason: collision with root package name */
    public final C0798j f9839c;

    /* renamed from: d, reason: collision with root package name */
    public final k3.f f9840d;

    /* renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f9841e;

    /* renamed from: f, reason: collision with root package name */
    public final AtomicBoolean f9842f;
    public final E3.b g;

    /* renamed from: h, reason: collision with root package name */
    public final CopyOnWriteArrayList f9843h;

    /* renamed from: i, reason: collision with root package name */
    public final CopyOnWriteArrayList f9844i;

    static {
        j = new Object();
        f9836k = new C1596e(0);
    }

    public C0794f(Context r10, String r11, C0798j r12) {
        AtomicBoolean r02 = new AtomicBoolean(false);
        this.f9841e = r02;
        this.f9842f = new AtomicBoolean();
        CopyOnWriteArrayList r22 = new CopyOnWriteArrayList();
        this.f9843h = r22;
        this.f9844i = new CopyOnWriteArrayList();
        this.f9837a = r10;
        I.e(r11);
        this.f9838b = r11;
        this.f9839c = r12;
        C0789a r112 = FirebaseInitProvider.f10689a;
        Trace.beginSection("Firebase");
        Trace.beginSection("ComponentDiscovery");
        L3.c r42 = new L3.c(ComponentDiscoveryService.class, 23);
        ArrayList r32 = new p0(16, r10, r42).e();
        Trace.endSection();
        Trace.beginSection("Runtime");
        l3.l r43 = l3.l.f13115a;
        ArrayList r52 = new ArrayList();
        ArrayList r6 = new ArrayList();
        r52.addAll(r32);
        r52.add(new F3.b(new FirebaseCommonRegistrar(), 2));
        r52.add(new F3.b(new ExecutorsRegistrar(), 2));
        r6.add(k3.b.b(r10, Context.class, new Class[0]));
        r6.add(k3.b.b(this, C0794f.class, new Class[0]));
        r6.add(k3.b.b(r12, C0798j.class, new Class[0]));
        W3.a r122 = new W3.a();
        if (Build.VERSION.SDK_INT < 24) goto L5;
        boolean r102 = n1.n.a(r10);
    L6:
        if (r102 == true) goto L8;
    L10:
        k3.f r103 = new k3.f(r43, r52, r6, r122);
        this.f9840d = r103;
        Trace.endSection();
        this.g = r103.h(D3.e.class);
        C0791c r104 = new C0791c(this);
        a();
        if (r02.get() == false) goto L13;
        ComponentCallbacks2C0844d.f10241e.f10242a.get();
    L13:
        r22.add(r104);
        Trace.endSection();
        return;
    L8:
        if (FirebaseInitProvider.f10690b.get() == false) goto L10;
        r6.add(k3.b.b(r112, C0789a.class, new Class[0]));
        goto L10
    L5:
        r102 = true;
        goto L6
    }

    public static ArrayList b() {
        ArrayList r02 = new ArrayList();
        Object r12 = j;
        monitor-enter(r12);
        Iterator r22 = ((C1595d) f9836k.values()).iterator();     // Catch: Throwable -> L8
    L6:
        if (r22.hasNext() == false) goto L10;
        C0794f r32 = (C0794f) r22.next();     // Catch: Throwable -> L8
        r32.a();     // Catch: Throwable -> L8
        r02.add(r32.f9838b);     // Catch: Throwable -> L8
        goto L6
    L10:
        monitor-exit(r12);     // Catch: Throwable -> L8
        Collections.sort(r02);
        return r02;
    L8:
        th = move-exception;
        throw th;
    }

    public static C0794f c() {
        Object r12 = j;
        monitor-enter(r12);
        C0794f r22 = (C0794f) f9836k.get("[DEFAULT]");     // Catch: Throwable -> L9
        if (r22 == null) goto L12;
        ((D3.e) r22.g.get()).a();     // Catch: Throwable -> L9
        monitor-exit(r12);     // Catch: Throwable -> L9
        return r22;
    L12:
        throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + G2.b.b() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    }

    public static C0794f d(String r52) {
        Object r22 = j;
        monitor-enter(r22);
        C0794f r32 = (C0794f) f9836k.get(r52.trim());     // Catch: Throwable -> L9
        if (r32 == null) goto L11;
        ((D3.e) r32.g.get()).a();     // Catch: Throwable -> L9
        monitor-exit(r22);     // Catch: Throwable -> L9
        return r32;
    L11:
        ArrayList r33 = b();     // Catch: Throwable -> L9
        if (r33.isEmpty() == false) goto L14;
        String r12 = "";
    L16:
        throw new IllegalStateException("FirebaseApp with name " + r52 + " doesn't exist. " + r12);     // Catch: Throwable -> L9
    L14:
        r12 = "Available app names: " + TextUtils.join(", ", r33);     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    }

    public static C0794f g(Context r32) {
        Object r02 = j;
        monitor-enter(r02);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (f9836k.containsKey("[DEFAULT]") == false) goto L11;
        C0794f r33 = c();     // Catch: Throwable -> L9
        monitor-exit(r02);     // Catch: Throwable -> L9
        return r33;
    L11:
        C0798j r12 = C0798j.a(r32);     // Catch: Throwable -> L9
        if (r12 != null) goto L17;
        Log.w("FirebaseApp", "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.");     // Catch: Throwable -> L9
        monitor-exit(r02);     // Catch: Throwable -> L9
        return null;
    L17:
        C0794f r34 = h(r32, r12);     // Catch: Throwable -> L9
        monitor-exit(r02);     // Catch: Throwable -> L9
        return r34;
    }

    public static C0794f h(Context r6, C0798j r7) {
        AtomicReference r12 = C0792d.f9833a;
        if ((r6.getApplicationContext() instanceof Application) == false) goto L14;
        Application r13 = (Application) r6.getApplicationContext();
        AtomicReference r22 = C0792d.f9833a;
        if (r22.get() != null) goto L14;
        C0792d r32 = new C0792d();
    L9:
        if (r22.compareAndSet(null, r32) == true) goto L10;
        if (r22.get() == null) goto L9;
    L10:
        ComponentCallbacks2C0844d.b(r13);
        ComponentCallbacks2C0844d.f10241e.a(r32);
    L14:
        if (r6.getApplicationContext() == null) goto L17;
        r6 = r6.getApplicationContext();
    L17:
        Object r14 = j;
        monitor-enter(r14);
        C1596e r23 = f9836k;     // Catch: Throwable -> L23
        I.i("FirebaseApp name [DEFAULT] already exists!", !r23.containsKey("[DEFAULT]"));     // Catch: Throwable -> L23
        I.h(r6, "Application context cannot be null.");     // Catch: Throwable -> L23
        C0794f r33 = new C0794f(r6, "[DEFAULT]", r7);     // Catch: Throwable -> L23
        r23.put("[DEFAULT]", r33);     // Catch: Throwable -> L23
        monitor-exit(r14);     // Catch: Throwable -> L23
        r33.f();
        return r33;
    L23:
        th = move-exception;
        throw th;
    }

    public final void a() {
        I.i("FirebaseApp was deleted", !this.f9842f.get());
    }

    public final String e() {
        StringBuilder r02 = new StringBuilder();
        a();
        byte[] r12 = this.f9838b.getBytes(Charset.defaultCharset());
        String r32 = null;
        if (r12 != null) goto L5;
        String r13 = null;
    L6:
        r02.append(r13);
        r02.append("+");
        a();
        byte[] r14 = this.f9839c.f9851b.getBytes(Charset.defaultCharset());
        if (r14 == null) goto L10;
        r32 = Base64.encodeToString(r14, 11);
    L10:
        r02.append(r32);
        return r02.toString();
    L5:
        r13 = Base64.encodeToString(r12, 11);
        goto L6
    }

    public final boolean equals(Object r22) {
        if ((r22 instanceof C0794f) == true) goto L6;
        return false;
    L6:
        C0794f r23 = (C0794f) r22;
        r23.a();
        return this.f9838b.equals(r23.f9838b);
    }

    public final void f() {
        int r02 = Build.VERSION.SDK_INT;
        Context r22 = this.f9837a;
        if (r02 < 24) goto L5;
        boolean r03 = n1.n.a(r22);
    L6:
        String r12 = this.f9838b;
        if (r03 == true) goto L17;
        StringBuilder r04 = new StringBuilder("Device in Direct Boot Mode: postponing initialization of Firebase APIs for app ");
        a();
        r04.append(r12);
        Log.i("FirebaseApp", r04.toString());
        AtomicReference r05 = C0793e.f9834b;
        if (r05.get() != null) goto L22;
        C0793e r13 = new C0793e(r22);
    L12:
        if (r05.compareAndSet(null, r13) == true) goto L13;
        if (r05.get() == null) goto L12;
        return;
    L13:
        r22.registerReceiver(r13, new IntentFilter("android.intent.action.USER_UNLOCKED"));
        return;
    L22:
        return;
    L17:
        StringBuilder r06 = new StringBuilder("Device unlocked: initializing all Firebase APIs for app ");
        a();
        r06.append(r12);
        Log.i("FirebaseApp", r06.toString());
        a();
        boolean r07 = "[DEFAULT]".equals(r12);
        this.f9840d.c(r07);
        ((D3.e) this.g.get()).a();
        return;
    L5:
        r03 = true;
        goto L6
    }

    public final int hashCode() {
        return this.f9838b.hashCode();
    }

    public final String toString() {
        p0 r02 = new p0(this);
        r02.b(this.f9838b, "name");
        r02.b(this.f9839c, "options");
        return r02.toString();
    }
}
