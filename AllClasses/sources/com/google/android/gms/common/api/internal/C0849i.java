package com.google.android.gms.common.api.internal;

import A.AbstractC0028w;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.os.SystemClock;
import android.util.Log;
import android.util.SparseIntArray;
import c5.p0;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.AbstractC0871f;
import com.google.android.gms.common.internal.AbstractC0878m;
import com.google.android.gms.common.internal.C0875j;
import com.google.android.gms.common.internal.C0884t;
import com.google.android.gms.common.internal.C0885u;
import com.google.android.gms.common.internal.C0886v;
import com.google.android.gms.common.internal.C0887w;
import com.google.android.gms.common.internal.C0889y;
import com.google.android.gms.internal.base.zau;
import com.google.android.gms.internal.common.zzi;
import com.google.android.gms.internal.common.zzj;
import com.google.android.gms.internal.common.zzx;
import com.google.android.gms.internal.common.zzy;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import r.C1592a;
import r.C1593b;
import r.C1597f;
import z2.C1987b;

/* renamed from: com.google.android.gms.common.api.internal.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0849i implements Handler.Callback {

    /* renamed from: p, reason: collision with root package name */
    public static final Status f10259p = null;

    /* renamed from: q, reason: collision with root package name */
    public static final Status f10260q = null;

    /* renamed from: r, reason: collision with root package name */
    public static final Object f10261r = null;

    /* renamed from: s, reason: collision with root package name */
    public static C0849i f10262s;

    /* renamed from: a, reason: collision with root package name */
    public long f10263a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f10264b;

    /* renamed from: c, reason: collision with root package name */
    public C0887w f10265c;

    /* renamed from: d, reason: collision with root package name */
    public C1987b f10266d;

    /* renamed from: e, reason: collision with root package name */
    public final Context f10267e;

    /* renamed from: f, reason: collision with root package name */
    public final GoogleApiAvailability f10268f;
    public final p0 g;

    /* renamed from: h, reason: collision with root package name */
    public final AtomicInteger f10269h;

    /* renamed from: i, reason: collision with root package name */
    public final AtomicInteger f10270i;
    public final ConcurrentHashMap j;

    /* renamed from: k, reason: collision with root package name */
    public F f10271k;

    /* renamed from: l, reason: collision with root package name */
    public final C1597f f10272l;

    /* renamed from: m, reason: collision with root package name */
    public final C1597f f10273m;

    /* renamed from: n, reason: collision with root package name */
    public final zau f10274n;

    /* renamed from: o, reason: collision with root package name */
    public volatile boolean f10275o;

    static {
        f10259p = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);
        f10260q = new Status(4, "The user must be signed in to make this API call.", null, null);
        f10261r = new Object();
    }

    public C0849i(Context r6, Looper r7, GoogleApiAvailability r8) {
        this.f10263a = 10000;
        this.f10264b = false;
        boolean r22 = true;
        this.f10269h = new AtomicInteger(1);
        this.f10270i = new AtomicInteger(0);
        this.j = new ConcurrentHashMap(5, 0.75f, 1);
        this.f10271k = null;
        this.f10272l = new C1597f(0);
        this.f10273m = new C1597f(0);
        this.f10275o = true;
        this.f10267e = r6;
        zau r12 = new zau(r7, this);
        this.f10274n = r12;
        this.f10268f = r8;
        this.g = new p0(r8);
        PackageManager r62 = r6.getPackageManager();
        if (G2.b.f2713e != null) goto L12;
        if (G2.b.d() == true) goto L7;
    L9:
        r22 = false;
    L10:
        G2.b.f2713e = Boolean.valueOf(r22);
        goto L12
    L7:
        if (r62.hasSystemFeature("android.hardware.type.automotive") == false) goto L9;
    L12:
        if (G2.b.f2713e.booleanValue() == false) goto L14;
        this.f10275o = false;
    L14:
        r12.sendMessage(r12.obtainMessage(6));
    }

    public static void a() {
        Object r02 = f10261r;
        monitor-enter(r02);
        C0849i r12 = f10262s;     // Catch: Throwable -> L7
        if (r12 == null) goto L9;
        r12.f10270i.incrementAndGet();     // Catch: Throwable -> L7
        zau r13 = r12.f10274n;     // Catch: Throwable -> L7
        r13.sendMessageAtFrontOfQueue(r13.obtainMessage(10));     // Catch: Throwable -> L7
    L9:
        monitor-exit(r02);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public static Status d(C0842b r42, com.google.android.gms.common.a r52) {
        return new Status(17, "API: " + r42.f10235b.f10169c + " is not available on this device. Connection failed with: " + String.valueOf(r52), r52.f10149c, r52);
    }

    public static C0849i g(Context r42) {
        Object r02 = f10261r;
        monitor-enter(r02);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (f10262s != null) goto L9;
        Looper r12 = AbstractC0878m.a().getLooper();     // Catch: Throwable -> L7
        f10262s = new C0849i(r42.getApplicationContext(), r12, GoogleApiAvailability.getInstance());     // Catch: Throwable -> L7
    L9:
        C0849i r43 = f10262s;     // Catch: Throwable -> L7
        monitor-exit(r02);     // Catch: Throwable -> L7
        return r43;
    }

    public final void b(F r32) {
        Object r02 = f10261r;
        monitor-enter(r02);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (this.f10271k == r32) goto L9;
        this.f10271k = r32;     // Catch: Throwable -> L7
        this.f10272l.clear();     // Catch: Throwable -> L7
    L9:
        this.f10272l.addAll(r32.f10182e);     // Catch: Throwable -> L7
        monitor-exit(r02);     // Catch: Throwable -> L7
    }

    public final boolean c() {
        if (this.f10264b == false) goto L5;
        return false;
    L5:
        C0886v r02 = (C0886v) C0885u.b().f10441a;
        if (r02 != null) goto L8;
    L11:
        int r03 = ((SparseIntArray) this.g.f10032b).get(203400000, -1);
        if (r03 == (-1)) goto L16;
        if (r03 == 0) goto L18;
        return false;
    L18:
        return true;
    L16:
        return true;
    L8:
        if (r02.f10443b == true) goto L11;
        return false;
    }

    public final I e(com.google.android.gms.common.api.m r42) {
        ConcurrentHashMap r02 = this.j;
        C0842b r12 = r42.getApiKey();
        I r22 = (I) r02.get(r12);
        if (r22 != null) goto L6;
        r22 = new I(this, r42);
        r02.put(r12, r22);
    L6:
        if (r22.f10189b.requiresSignIn() == false) goto L8;
        this.f10273m.add(r12);
    L8:
        r22.n();
        return r22;
    }

    public final void f(TaskCompletionSource r9, int r10, com.google.android.gms.common.api.m r11) {
        if (r10 == 0) goto L34;
        C0842b r32 = r11.getApiKey();
        if (c() == false) goto L22;
        C0886v r112 = (C0886v) C0885u.b().f10441a;
        boolean r02 = true;
        if (r112 == null) goto L24;
        if (r112.f10443b == false) goto L22;
        I r12 = (I) this.j.get(r32);
        if (r12 == null) goto L21;
        Object r22 = r12.f10189b;
        if ((r22 instanceof AbstractC0871f) == false) goto L22;
        AbstractC0871f r23 = (AbstractC0871f) r22;
        if (r23.hasConnectionInfo() == false) goto L21;
        if (r23.isConnecting() == true) goto L21;
        C0875j r113 = Q.a(r12, r23, r10);
        if (r113 == null) goto L22;
        r12.f10198m++;
        r02 = r113.f10401c;
    L21:
        r02 = r112.f10444c;
    L24:
        if (r02 == false) goto L26;
        long r42 = System.currentTimeMillis();
    L27:
        if (r02 == false) goto L29;
        long r6 = SystemClock.elapsedRealtime();
    L30:
        Q r102 = new Q(this, r10, r32, r42, r6);
    L31:
        if (r102 == null) goto L35;
        Task r92 = r9.getTask();
        zau r114 = this.f10274n;
        r114.getClass();
        r92.addOnCompleteListener(new H2.a(r114, 1), r102);
        return;
    L35:
        return;
    L29:
        r6 = 0;
        goto L30
    L26:
        r42 = 0;
    L22:
        r102 = null;
        goto L31
    }

    public final Task h(com.google.android.gms.common.api.m r42, AbstractC0859t r52, C r6, Runnable r7) {
        TaskCompletionSource r02 = new TaskCompletionSource();
        f(r02, r52.f10299c, r42);
        T r62 = new T(new e0(new U(r52, r6, r7), r02), this.f10270i.get(), r42);
        zau r43 = this.f10274n;
        r43.sendMessage(r43.obtainMessage(8, r62));
        return r02.getTask();
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message r15) {
        int r02 = r15.what;
        zau r12 = this.f10274n;
        ConcurrentHashMap r22 = this.j;
        C0889y r7 = C0889y.f10449b;
        long r42 = 300000;
        int r8 = 0;
        switch(r02) {
            case 1: goto L180;
            case 2: goto L166;
            case 3: goto L162;
            case 4: goto L153;
            case 5: goto L140;
            case 6: goto L113;
            case 7: goto L112;
            case 8: goto L153;
            case 9: goto L108;
            case 10: goto L100;
            case 11: goto L90;
            case 12: goto L87;
            case 13: goto L153;
            case 14: goto L82;
            case 15: goto L71;
            case 16: goto L50;
            case 17: goto L39;
            case 18: goto L7;
            case 19: goto L6;
            default: goto L4;
        };
    L4:
        Log.w("GoogleApiManager", "Unknown message id: " + r02);
        return false;
    L6:
        this.f10264b = false;
    L187:
        return true;
    L7:
        S r152 = (S) r15.obj;
        long r23 = r152.f10213c;
        C0884t r24 = r152.f10211a;
        int r122 = r152.f10212b;
        if (r23 != 0) goto L13;
        C0887w r153 = new C0887w(r122, Arrays.asList(new C0884t[]{r24}));
        if (this.f10266d != null) goto L12;
        this.f10266d = new C1987b(this.f10267e, null, C1987b.f17134a, r7, com.google.android.gms.common.api.l.f10309c);
    L12:
        this.f10266d.c(r153);
        goto L187
    L13:
        C0887w r03 = this.f10265c;
        if (r03 == null) goto L37;
        List r32 = r03.f10448b;
        if (r03.f10447a != r122) goto L25;
        if (r32 != null) goto L19;
    L21:
        C0887w r04 = this.f10265c;
        if (r04.f10448b != null) goto L24;
        r04.f10448b = new ArrayList();
    L24:
        r04.f10448b.add(r24);
        goto L37
    L19:
        if (r32.size() < r152.f10214d) goto L21;
    L25:
        r12.removeMessages(17);
        C0887w r05 = this.f10265c;
        if (r05 == null) goto L37;
        if (r05.f10447a > 0) goto L32;
        if (c() == true) goto L32;
    L35:
        this.f10265c = null;
    L32:
        if (this.f10266d != null) goto L34;
        this.f10266d = new C1987b(this.f10267e, null, C1987b.f17134a, r7, com.google.android.gms.common.api.l.f10309c);
    L34:
        this.f10266d.c(r05);
    L37:
        if (this.f10265c != null) goto L187;
        ArrayList r06 = new ArrayList();
        r06.add(r24);
        this.f10265c = new C0887w(r122, r06);
        r12.sendMessageDelayed(r12.obtainMessage(17), r152.f10213c);
        goto L187
    L39:
        C0887w r154 = this.f10265c;
        if (r154 == null) goto L187;
        if (r154.f10447a > 0) goto L46;
        if (c() == true) goto L46;
    L49:
        this.f10265c = null;
    L46:
        if (this.f10266d != null) goto L48;
        this.f10266d = new C1987b(this.f10267e, null, C1987b.f17134a, r7, com.google.android.gms.common.api.l.f10309c);
    L48:
        this.f10266d.c(r154);
        goto L49
    L50:
        J r155 = (J) r15.obj;
        if (r22.containsKey(r155.f10200a) == false) goto L187;
        I r07 = (I) r22.get(r155.f10200a);
        if (r07.f10196k.remove(r155) == false) goto L187;
        C0849i r13 = r07.f10199n;
        r13.f10274n.removeMessages(15, r155);
        r13.f10274n.removeMessages(16, r155);
        LinkedList r14 = r07.f10188a;
        ArrayList r25 = new ArrayList(r14.size());
        Iterator r33 = r14.iterator();
    L55:
        boolean r43 = r33.hasNext();
        com.google.android.gms.common.c r52 = r155.f10201b;
        if (r43 == false) goto L68;
        g0 r44 = (g0) r33.next();
        if ((r44 instanceof O) == false) goto L55;
        com.google.android.gms.common.c[] r6 = ((O) r44).g(r07);
        if (r6 == null) goto L55;
        int r72 = r6.length;
        int r9 = 0;
    L62:
        if (r9 >= r72) goto L55;
        if (com.google.android.gms.common.internal.I.j(r6[r9], r52) == true) goto L65;
        r9 = r9 + 1;
        goto L62
    L65:
        if (r9 < 0) goto L55;
        r25.add(r44);
        goto L55
    L68:
        int r156 = r25.size();
    L69:
        if (r8 >= r156) goto L187;
        g0 r08 = (g0) r25.get(r8);
        r14.remove(r08);
        r08.b(new com.google.android.gms.common.api.z(r52));
        r8 = r8 + 1;
        goto L69
    L71:
        J r157 = (J) r15.obj;
        if (r22.containsKey(r157.f10200a) == false) goto L187;
        I r09 = (I) r22.get(r157.f10200a);
        if (r09.f10196k.contains(r157) == false) goto L187;
        if (r09.j == true) goto L187;
        if (r09.f10189b.isConnected() == true) goto L81;
        r09.n();
        goto L187
    L81:
        r09.g();
        goto L187
    L82:
        G r158 = (G) r15.obj;
        C0842b r010 = r158.f10184a;
        boolean r16 = r22.containsKey(r010);
        TaskCompletionSource r159 = r158.f10185b;
        if (r16 == true) goto L85;
        r159.setResult(Boolean.FALSE);
        goto L187
    L85:
        r159.setResult(Boolean.valueOf(((I) r22.get(r010)).m(false)));
        goto L187
    L100:
        C1597f r1510 = this.f10273m;
        r1510.getClass();
        C1592a r011 = new C1592a(r1510);
    L102:
        if (r011.hasNext() == false) goto L106;
        I r17 = (I) r22.remove((C0842b) r011.next());
        if (r17 == null) goto L102;
        r17.r();
        goto L102
    L106:
        r1510.clear();
        goto L187
    L112:
        e((com.google.android.gms.common.api.m) r15.obj);
        goto L187
    L113:
        Context r1511 = this.f10267e;
        if ((r1511.getApplicationContext() instanceof Application) == false) goto L187;
        ComponentCallbacks2C0844d.b((Application) r1511.getApplicationContext());
        ComponentCallbacks2C0844d r1512 = ComponentCallbacks2C0844d.f10241e;
        r1512.a(new H(this));
        AtomicBoolean r012 = r1512.f10243b;
        boolean r18 = r012.get();
        AtomicBoolean r1513 = r1512.f10242a;
        if (r18 == true) goto L137;
        Boolean r19 = G2.b.f2715h;
        if (r19 != null) goto L130;
        if (Build.VERSION.SDK_INT < 28) goto L188;
        r19 = Boolean.valueOf(G2.d.v());
    L128:
        G2.b.f2715h = r19;
        goto L130
    L188:
        Object r110 = zzj.zza(Process.class, "isIsolated", new zzi[0]);     // Catch: ReflectiveOperationException -> L127
        Object[] r26 = new Object[0];     // Catch: ReflectiveOperationException -> L127
        if (r110 == null) goto L126;
        r19 = (Boolean) r110;     // Catch: ReflectiveOperationException -> L127
        goto L128
    L126:
        throw new zzy(zzx.zza("expected a non-null reference", r26));     // Catch: ReflectiveOperationException -> L127
    L127:
        r19 = Boolean.FALSE;
    L130:
        if (r19.booleanValue() == true) goto L136;
        ActivityManager.RunningAppProcessInfo r111 = new ActivityManager.RunningAppProcessInfo();
        ActivityManager.getMyMemoryState(r111);
        if (r012.getAndSet(true) == true) goto L137;
        if (r111.importance <= 100) goto L137;
        r1513.set(true);
        goto L137
    L136:
        boolean r1514 = true;
    L138:
        if (r1514 == true) goto L187;
        this.f10263a = 300000;
    L137:
        r1514 = r1513.get();
        goto L138
    L140:
        int r013 = r15.arg1;
        com.google.android.gms.common.a r1515 = (com.google.android.gms.common.a) r15.obj;
        Iterator r112 = r22.values().iterator();
    L142:
        if (r112.hasNext() == false) goto L146;
        I r27 = (I) r112.next();
        if (r27.f10194h != r013) goto L142;
    L147:
        if (r27 == null) goto L152;
        int r014 = r1515.f10148b;
        if (r014 != 13) goto L151;
        StringBuilder r015 = S0.r.v("Error resolution was canceled by the user, original error message: ", this.f10268f.getErrorString(r014), ": ");
        r015.append(r1515.f10150d);
        r27.d(new Status(17, r015.toString(), null, null));
        goto L187
    L151:
        r27.d(d(r27.f10190c, r1515));
        goto L187
    L152:
        Log.wtf("GoogleApiManager", AbstractC0028w.o("Could not find API instance ", r013, " while trying to fail enqueued calls."), new Exception());
        goto L187
    L146:
        r27 = null;
        goto L147
    L153:
        T r1516 = (T) r15.obj;
        I r016 = (I) r22.get(r1516.f10217c.getApiKey());
        if (r016 != null) goto L156;
        r016 = e(r1516.f10217c);
    L156:
        boolean r113 = r016.f10189b.requiresSignIn();
        g0 r28 = r1516.f10215a;
        if (r113 == true) goto L159;
    L161:
        r016.o(r28);
        goto L187
    L159:
        if (this.f10270i.get() == r1516.f10216b) goto L161;
        r28.a(f10259p);
        r016.r();
        goto L187
    L162:
        Iterator r1517 = r22.values().iterator();
    L164:
        if (r1517.hasNext() == false) goto L187;
        I r017 = (I) r1517.next();
        com.google.android.gms.common.internal.I.d(r017.f10199n.f10274n);
        r017.f10197l = null;
        r017.n();
        goto L164
    L166:
        h0 r1518 = (h0) r15.obj;
        Iterator r018 = ((C1593b) r1518.f10254a.keySet()).iterator();
    L167:
        C1592a r114 = (C1592a) r018;
        if (r114.hasNext() == false) goto L187;
        C0842b r115 = (C0842b) r114.next();
        I r45 = (I) r22.get(r115);
        if (r45 == null) goto L171;
        com.google.android.gms.common.api.g r53 = r45.f10189b;
        if (r53.isConnected() == true) goto L174;
        C0849i r54 = r45.f10199n;
        com.google.android.gms.common.internal.I.d(r54.f10274n);
        com.google.android.gms.common.a r62 = r45.f10197l;
        if (r62 != null) goto L177;
        com.google.android.gms.common.internal.I.d(r54.f10274n);
        r45.f10192e.add(r1518);
        r45.n();
        goto L167
    L177:
        r1518.a(r115, r62, null);
        goto L167
    L174:
        r1518.a(r115, com.google.android.gms.common.a.f10146e, r53.getEndpointPackageName());
        goto L167
    L171:
        r1518.a(r115, new com.google.android.gms.common.a(13), null);
        goto L187
    L87:
        if (r22.containsKey(r15.obj) == false) goto L187;
        ((I) r22.get(r15.obj)).m(true);
        goto L187
    L90:
        if (r22.containsKey(r15.obj) == false) goto L187;
        I r1519 = (I) r22.get(r15.obj);
        C0849i r019 = r1519.f10199n;
        com.google.android.gms.common.internal.I.d(r019.f10274n);
        boolean r116 = r1519.j;
        if (r116 == false) goto L187;
        if (r116 == false) goto L96;
        C0849i r117 = r1519.f10199n;
        zau r29 = r117.f10274n;
        C0842b r46 = r1519.f10190c;
        r29.removeMessages(11, r46);
        r117.f10274n.removeMessages(9, r46);
        r1519.j = false;
    L96:
        if (r019.f10268f.isGooglePlayServicesAvailable(r019.f10267e) != 18) goto L98;
        Status r020 = new Status(21, "Connection timed out waiting for Google Play services update to complete.", null, null);
    L99:
        r1519.d(r020);
        r1519.f10189b.disconnect("Timing out connection while resuming.");
        goto L187
    L98:
        r020 = new Status(22, "API failed to connect while resuming due to an unknown error.", null, null);
        goto L99
    L108:
        if (r22.containsKey(r15.obj) == false) goto L187;
        I r1520 = (I) r22.get(r15.obj);
        com.google.android.gms.common.internal.I.d(r1520.f10199n.f10274n);
        if (r1520.j == false) goto L187;
        r1520.n();
        goto L187
    L180:
        if (true != ((Boolean) r15.obj).booleanValue()) goto L183;
        r42 = 10000;
    L183:
        this.f10263a = r42;
        r12.removeMessages(12);
        Iterator r021 = r22.keySet().iterator();
    L185:
        if (r021.hasNext() == false) goto L187;
        r12.sendMessageDelayed(r12.obtainMessage(12, (C0842b) r021.next()), this.f10263a);
        goto L185
    }

    public final void i(com.google.android.gms.common.a r42, int r52) {
        if (this.f10268f.zah(this.f10267e, r42, r52) == true) goto L6;
        zau r02 = this.f10274n;
        r02.sendMessage(r02.obtainMessage(5, r52, 0, r42));
        return;
    }
}
