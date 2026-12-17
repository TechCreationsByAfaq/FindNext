package com.google.android.gms.common.api.internal;

import B3.RunnableC0078c;
import android.content.Context;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseIntArray;
import c5.p0;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.C0874i;
import com.google.android.gms.common.internal.C0885u;
import com.google.android.gms.internal.base.zau;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import r.C1596e;
import z2.C1988c;

/* loaded from: classes.dex */
public final class I implements com.google.android.gms.common.api.n, com.google.android.gms.common.api.o {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedList f10188a;

    /* renamed from: b, reason: collision with root package name */
    public final com.google.android.gms.common.api.g f10189b;

    /* renamed from: c, reason: collision with root package name */
    public final C0842b f10190c;

    /* renamed from: d, reason: collision with root package name */
    public final E f10191d;

    /* renamed from: e, reason: collision with root package name */
    public final HashSet f10192e;

    /* renamed from: f, reason: collision with root package name */
    public final HashMap f10193f;

    /* renamed from: h, reason: collision with root package name */
    public final int f10194h;

    /* renamed from: i, reason: collision with root package name */
    public final Y f10195i;
    public boolean j;

    /* renamed from: k, reason: collision with root package name */
    public final ArrayList f10196k;

    /* renamed from: l, reason: collision with root package name */
    public com.google.android.gms.common.a f10197l;

    /* renamed from: m, reason: collision with root package name */
    public int f10198m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ C0849i f10199n;

    public I(C0849i r42, com.google.android.gms.common.api.m r52) {
        this.f10199n = r42;
        this.f10188a = new LinkedList();
        this.f10192e = new HashSet();
        this.f10193f = new HashMap();
        this.f10196k = new ArrayList();
        this.f10197l = null;
        this.f10198m = 0;
        com.google.android.gms.common.api.g r12 = r52.zab(r42.f10274n.getLooper(), this);
        this.f10189b = r12;
        this.f10190c = r52.getApiKey();
        this.f10191d = new E();
        this.f10194h = r52.zaa();
        if (r12.requiresSignIn() == false) goto L6;
        zau r02 = r42.f10274n;
        this.f10195i = r52.zac(r42.f10267e, r02);
        return;
    L6:
        this.f10195i = null;
    }

    public final void a(com.google.android.gms.common.a r6) {
        HashSet r02 = this.f10192e;
        Iterator r12 = r02.iterator();
    L4:
        if (r12.hasNext() == false) goto L10;
        h0 r22 = (h0) r12.next();
        if (com.google.android.gms.common.internal.I.j(r6, com.google.android.gms.common.a.f10146e) == false) goto L8;
        String r32 = this.f10189b.getEndpointPackageName();
    L9:
        r22.a(this.f10190c, r6, r32);
        goto L4
    L8:
        r32 = null;
        goto L9
    L10:
        r02.clear();
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0848h
    public final void b(int r42) {
        Looper r02 = Looper.myLooper();
        C0849i r12 = this.f10199n;
        if (r02 != r12.f10274n.getLooper()) goto L6;
        i(r42);
        return;
    L6:
        r12.f10274n.post(new I1.h(this, r42, 1));
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0848h
    public final void c() {
        Looper r02 = Looper.myLooper();
        C0849i r12 = this.f10199n;
        if (r02 != r12.f10274n.getLooper()) goto L6;
        h();
        return;
    L6:
        r12.f10274n.post(new RunnableC0078c(this, 6));
    }

    public final void d(Status r32) {
        com.google.android.gms.common.internal.I.d(this.f10199n.f10274n);
        f(r32, null, false);
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0858s
    public final void e(com.google.android.gms.common.a r22) {
        p(r22, null);
    }

    public final void f(Status r52, RuntimeException r6, boolean r7) {
        com.google.android.gms.common.internal.I.d(this.f10199n.f10274n);
        boolean r02 = true;
        if (r52 == null) goto L5;
        boolean r22 = false;
    L6:
        if (r6 == null) goto L8;
        r02 = false;
    L8:
        if (r22 == r02) goto L22;
        Iterator r03 = this.f10188a.iterator();
    L11:
        if (r03.hasNext() == false) goto L20;
        g0 r12 = (g0) r03.next();
        if (r7 == false) goto L16;
        if (r12.f10253a != 2) goto L11;
    L16:
        if (r52 == null) goto L18;
        r12.a(r52);
    L19:
        r03.remove();
        goto L11
    L18:
        r12.b(r6);
        goto L19
    L20:
        return;
    L22:
        throw new IllegalArgumentException("Status XOR exception should be null");
    L5:
        r22 = true;
        goto L6
    }

    public final void g() {
        LinkedList r12 = this.f10188a;
        ArrayList r02 = new ArrayList(r12);
        int r22 = r02.size();
        int r32 = 0;
    L3:
        if (r32 >= r22) goto L11;
        g0 r42 = (g0) r02.get(r32);
        if (this.f10189b.isConnected() == false) goto L16;
        if (k(r42) == false) goto L10;
        r12.remove(r42);
    L10:
        r32 = r32 + 1;
        goto L3
    L16:
        return;
    }

    public final void h() {
        com.google.android.gms.common.api.g r02 = this.f10189b;
        C0849i r12 = this.f10199n;
        com.google.android.gms.common.internal.I.d(r12.f10274n);
        this.f10197l = null;
        a(com.google.android.gms.common.a.f10146e);
        if (this.j == false) goto L5;
        zau r22 = r12.f10274n;
        C0842b r42 = this.f10190c;
        r22.removeMessages(11, r42);
        r12.f10274n.removeMessages(9, r42);
        this.j = false;
    L5:
        Iterator r13 = this.f10193f.values().iterator();
    L7:
        if (r13.hasNext() == false) goto L13;
        AbstractC0859t r23 = ((U) r13.next()).f10218a;
        TaskCompletionSource r32 = new TaskCompletionSource();     // Catch: RemoteException -> L11 DeadObjectException -> L12
        ((W) r23).f10222d.f10300a.accept(r02, r32);     // Catch: RemoteException -> L11 DeadObjectException -> L12
    L12:
        b(3);
        r02.disconnect("DeadObjectException thrown while calling register listener method.");
    L11:
        r13.remove();
    L13:
        g();
        j();
    }

    public final void i(int r8) {
        C0849i r02 = this.f10199n;
        com.google.android.gms.common.internal.I.d(r02.f10274n);
        this.f10197l = null;
        this.j = true;
        String r32 = this.f10189b.getLastDisconnectMessage();
        E r42 = this.f10191d;
        r42.getClass();
        StringBuilder r52 = new StringBuilder("The connection to Google Play services was lost");
        if (r8 != 1) goto L6;
        r52.append(" due to service disconnection.");
    L8:
        if (r32 == null) goto L10;
        r52.append(" Last reason for disconnect: ");
        r52.append(r32);
    L10:
        r42.a(new Status(20, r52.toString(), null, null), true);
        zau r82 = r02.f10274n;
        C0842b r22 = this.f10190c;
        r82.sendMessageDelayed(Message.obtain(r82, 9, r22), 5000);
        zau r83 = r02.f10274n;
        r83.sendMessageDelayed(Message.obtain(r83, 11, r22), 120000);
        ((SparseIntArray) r02.g.f10032b).clear();
        Iterator r84 = this.f10193f.values().iterator();
    L12:
        if (r84.hasNext() == false) goto L14;
        ((U) r84.next()).f10220c.run();
        goto L12
    L14:
        return;
    L6:
        if (r8 != 3) goto L8;
        r52.append(" due to dead object exception.");
        goto L8
    }

    public final void j() {
        C0849i r02 = this.f10199n;
        zau r12 = r02.f10274n;
        C0842b r32 = this.f10190c;
        r12.removeMessages(12, r32);
        zau r13 = r02.f10274n;
        r13.sendMessageDelayed(r13.obtainMessage(12, r32), r02.f10263a);
    }

    public final boolean k(g0 r14) {
        if ((r14 instanceof O) == true) goto L9;
        com.google.android.gms.common.api.g r02 = this.f10189b;
        r14.d(this.f10191d, r02.requiresSignIn());
        r14.c(this);     // Catch: DeadObjectException -> L7
    L8:
        return true;
    L7:
        b(1);
        r02.disconnect("DeadObjectException thrown while running ApiCallRunner.");
        goto L8
    L9:
        O r03 = (O) r14;
        com.google.android.gms.common.c[] r32 = r03.g(this);
        com.google.android.gms.common.c r42 = null;
        if (r32 != null) goto L12;
    L30:
        if (r42 != null) goto L36;
        com.google.android.gms.common.api.g r04 = this.f10189b;
        r14.d(this.f10191d, r04.requiresSignIn());
        r14.c(this);     // Catch: DeadObjectException -> L34
    L35:
        return true;
    L34:
        b(1);
        r04.disconnect("DeadObjectException thrown while running ApiCallRunner.");
        goto L35
    L36:
        Log.w("GoogleApiManager", this.f10189b.getClass().getName() + " could not execute call because it requires feature (" + r42.f10317a + ", " + r42.b() + ").");
        if (this.f10199n.f10275o == true) goto L39;
    L48:
        r03.b(new com.google.android.gms.common.api.z(r42));
        return true;
    L39:
        if (r03.f(this) == false) goto L48;
        J r05 = new J(this.f10190c, r42);
        int r142 = this.f10196k.indexOf(r05);
        if (r142 < 0) goto L43;
        J r143 = (J) this.f10196k.get(r142);
        this.f10199n.f10274n.removeMessages(15, r143);
        zau r06 = this.f10199n.f10274n;
        r06.sendMessageDelayed(Message.obtain(r06, 15, r143), 5000);
        return false;
    L43:
        this.f10196k.add(r05);
        zau r144 = this.f10199n.f10274n;
        r144.sendMessageDelayed(Message.obtain(r144, 15, r05), 5000);
        zau r145 = this.f10199n.f10274n;
        r145.sendMessageDelayed(Message.obtain(r145, 16, r05), 120000);
        com.google.android.gms.common.a r146 = new com.google.android.gms.common.a(2, null);
        if (l(r146) == true) goto L59;
        C0849i r07 = this.f10199n;
        r07.f10268f.zah(r07.f10267e, r146, this.f10194h);
        return false;
    L59:
        return false;
    L12:
        if (r32.length == 0) goto L30;
        com.google.android.gms.common.c[] r52 = this.f10189b.getAvailableFeatures();
        int r6 = 0;
        if (r52 != null) goto L17;
        r52 = new com.google.android.gms.common.c[0];
    L17:
        C1596e r7 = new C1596e(r52.length);
        int r8 = 0;
    L19:
        if (r8 >= r52.length) goto L21;
        com.google.android.gms.common.c r9 = r52[r8];
        r7.put(r9.f10317a, Long.valueOf(r9.b()));
        r8 = r8 + 1;
        goto L19
    L21:
        int r53 = r32.length;
    L22:
        if (r6 >= r53) goto L30;
        com.google.android.gms.common.c r82 = r32[r6];
        Long r92 = (Long) r7.get(r82.f10317a);
        if (r92 == null) goto L29;
        if (r92.longValue() < r82.b()) goto L29;
        r6 = r6 + 1;
    L29:
        r42 = r82;
        goto L30
    }

    public final boolean l(com.google.android.gms.common.a r42) {
        Object r02 = C0849i.f10261r;
        monitor-enter(r02);
        C0849i r12 = this.f10199n;     // Catch: Throwable -> L12
        if (r12.f10271k != null) goto L7;
    L14:
        monitor-exit(r02);     // Catch: Throwable -> L12
        return false;
    L7:
        if (r12.f10272l.contains(this.f10190c) == false) goto L14;
        this.f10199n.f10271k.c(r42, this.f10194h);     // Catch: Throwable -> L12
        monitor-exit(r02);     // Catch: Throwable -> L12
        return true;
    L12:
        th = move-exception;
        throw th;
    }

    public final boolean m(boolean r42) {
        com.google.android.gms.common.internal.I.d(this.f10199n.f10274n);
        com.google.android.gms.common.api.g r02 = this.f10189b;
        if (r02.isConnected() == true) goto L5;
        return false;
    L5:
        if (this.f10193f.isEmpty() == false) goto L18;
        E r12 = this.f10191d;
        if (((Map) r12.f10180a).isEmpty() == true) goto L9;
    L13:
        if (r42 == false) goto L19;
        j();
        return false;
    L19:
        return false;
    L9:
        if (((Map) r12.f10181b).isEmpty() == false) goto L13;
        r02.disconnect("Timing out service connection.");
        return true;
    L18:
        return false;
    }

    public final void n() {
        C0849i r02 = this.f10199n;
        com.google.android.gms.common.internal.I.d(r02.f10274n);
        com.google.android.gms.common.api.g r12 = this.f10189b;
        if (r12.isConnected() == false) goto L5;
        return;
    L5:
        if (r12.isConnecting() == false) goto L53;
        return;
    L53:
        p0 r32 = r02.g;     // Catch: IllegalStateException -> L32
        Context r42 = r02.f10267e;     // Catch: IllegalStateException -> L32
        r32.getClass();     // Catch: IllegalStateException -> L32
        com.google.android.gms.common.internal.I.g(r42);     // Catch: IllegalStateException -> L32
        int r6 = 0;
        if (r12.requiresGooglePlayServices() == false) goto L29;
        int r52 = r12.getMinApkVersion();     // Catch: IllegalStateException -> L32
        SparseIntArray r7 = (SparseIntArray) r32.f10032b;
        int r9 = r7.get(r52, -1);     // Catch: IllegalStateException -> L32
        if (r9 == (-1)) goto L16;
        r6 = r9;
        goto L29
    L16:
        int r92 = 0;
    L18:
        if (r92 >= r7.size()) goto L25;
        int r10 = r7.keyAt(r92);     // Catch: IllegalStateException -> L32
        if (r10 <= r52) goto L24;
        if (r7.get(r10) != 0) goto L24;
    L26:
        if (r6 != (-1)) goto L28;
        r6 = ((GoogleApiAvailability) r32.f10033c).isGooglePlayServicesAvailable(r42, r52);     // Catch: IllegalStateException -> L32
    L28:
        r7.put(r52, r6);     // Catch: IllegalStateException -> L32
    L24:
        r92 = r92 + 1;     // Catch: IllegalStateException -> L32
        goto L18
    L25:
        r6 = -1;
    L29:
        if (r6 == 0) goto L34;
        com.google.android.gms.common.a r03 = new com.google.android.gms.common.a(r6, null);     // Catch: IllegalStateException -> L32
        Log.w("GoogleApiManager", "The service for " + r12.getClass().getName() + " is not available: " + r03.toString());     // Catch: IllegalStateException -> L32
        p(r03, null);     // Catch: IllegalStateException -> L32
        return;
    L34:
        C.G r33 = new C.G(r02, r12, this.f10190c);
        if (r12.requiresSignIn() == false) goto L55;
        Y r04 = this.f10195i;
        com.google.android.gms.common.internal.I.g(r04);
        U2.a r43 = r04.f10230f;
        if (r43 == null) goto L39;
        r43.disconnect();
    L39:
        Integer r44 = Integer.valueOf(System.identityHashCode(r04));
        C0874i r72 = r04.f10229e;
        r72.g = r44;
        Handler r11 = r04.f10226b;
        Looper r62 = r11.getLooper();
        r04.f10230f = (U2.a) r04.f10227c.buildClient(r04.f10225a, r62, r72, r72.f10398f, r04, r04);
        r04.f10231h = r33;
        Set r45 = r04.f10228d;
        if (r45 != null) goto L42;
    L45:
        r11.post(new RunnableC0078c(r04, 8));
        goto L55
    L42:
        if (r45.isEmpty() == true) goto L45;
        U2.a r05 = r04.f10230f;
        r05.getClass();
        r05.connect(new C0885u(r05));
    L55:
        r12.connect(r33);     // Catch: SecurityException -> L48
        return;
    L48:
        e = move-exception;
        p(new com.google.android.gms.common.a(10), e);
        return;
    L32:
        e = move-exception;
        p(new com.google.android.gms.common.a(10), e);
    }

    public final void o(g0 r32) {
        com.google.android.gms.common.internal.I.d(this.f10199n.f10274n);
        boolean r02 = this.f10189b.isConnected();
        LinkedList r12 = this.f10188a;
        if (r02 == true) goto L5;
        r12.add(r32);
        com.google.android.gms.common.a r33 = this.f10197l;
        if (r33 != null) goto L13;
    L18:
        n();
        return;
    L13:
        if (r33.f10148b == 0) goto L18;
        if (r33.f10149c == null) goto L18;
        p(r33, null);
        return;
    L5:
        if (k(r32) == false) goto L8;
        j();
        return;
    L8:
        r12.add(r32);
    }

    public final void p(com.google.android.gms.common.a r7, RuntimeException r8) {
        com.google.android.gms.common.internal.I.d(this.f10199n.f10274n);
        Y r02 = this.f10195i;
        if (r02 == null) goto L7;
        U2.a r03 = r02.f10230f;
        if (r03 == null) goto L7;
        r03.disconnect();
    L7:
        com.google.android.gms.common.internal.I.d(this.f10199n.f10274n);
        this.f10197l = null;
        ((SparseIntArray) this.f10199n.g.f10032b).clear();
        a(r7);
        if ((this.f10189b instanceof C1988c) == false) goto L13;
        if (r7.f10148b == 24) goto L13;
        C0849i r12 = this.f10199n;
        r12.f10264b = true;
        zau r13 = r12.f10274n;
        r13.sendMessageDelayed(r13.obtainMessage(19), 300000);
    L13:
        if (r7.f10148b != 4) goto L17;
        d(C0849i.f10260q);
        return;
    L17:
        if (this.f10188a.isEmpty() == false) goto L20;
        this.f10197l = r7;
        return;
    L20:
        if (r8 == null) goto L24;
        com.google.android.gms.common.internal.I.d(this.f10199n.f10274n);
        f(null, r8, false);
        return;
    L24:
        if (this.f10199n.f10275o == false) goto L41;
        f(C0849i.d(this.f10190c, r7), null, true);
        if (this.f10188a.isEmpty() == false) goto L29;
        return;
    L29:
        if (l(r7) == true) goto L43;
        C0849i r82 = this.f10199n;
        int r04 = this.f10194h;
        if (r82.f10268f.zah(r82.f10267e, r7, r04) == false) goto L33;
        return;
    L33:
        if (r7.f10148b != 18) goto L36;
        this.j = true;
    L36:
        if (this.j == false) goto L39;
        C0849i r72 = this.f10199n;
        C0842b r83 = this.f10190c;
        zau r73 = r72.f10274n;
        r73.sendMessageDelayed(Message.obtain(r73, 9, r83), 5000);
        return;
    L39:
        d(C0849i.d(this.f10190c, r7));
        return;
    L43:
        return;
    L41:
        d(C0849i.d(this.f10190c, r7));
    }

    public final void q(com.google.android.gms.common.a r6) {
        com.google.android.gms.common.internal.I.d(this.f10199n.f10274n);
        com.google.android.gms.common.api.g r02 = this.f10189b;
        r02.disconnect("onSignInFailed for " + r02.getClass().getName() + " with " + String.valueOf(r6));
        p(r6, null);
    }

    public final void r() {
        com.google.android.gms.common.internal.I.d(this.f10199n.f10274n);
        Status r02 = C0849i.f10259p;
        d(r02);
        int r22 = 0;
        this.f10191d.a(r02, false);
        C0855o[] r03 = (C0855o[]) this.f10193f.keySet().toArray(new C0855o[0]);
        int r12 = r03.length;
    L3:
        if (r22 >= r12) goto L5;
        o(new e0(r03[r22], new TaskCompletionSource()));
        r22 = r22 + 1;
        goto L3
    L5:
        a(new com.google.android.gms.common.a(4));
        com.google.android.gms.common.api.g r04 = this.f10189b;
        if (r04.isConnected() == false) goto L10;
        r04.onUserSignOut(new C.y(this, 12));
        return;
    }
}
