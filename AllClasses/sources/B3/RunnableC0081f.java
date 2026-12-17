package B3;

import L5.C0309n;
import android.graphics.Typeface;
import android.os.Process;
import android.os.StrictMode;
import android.util.LongSparseArray;
import android.util.SparseArray;
import c.AbstractActivityC0756l;
import c.C0741G;
import c.C0751g;
import c5.C0820h;
import c5.Z;
import c5.j0;
import c5.p0;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.protobuf.AbstractC0911k;
import com.mapbox.bindgen.Expected;
import com.mapbox.common.BatteryMonitorObserver;
import com.mapbox.common.LifecycleMonitorAndroid;
import com.mapbox.common.LifecycleState;
import com.mapbox.common.LifecycleUtils;
import com.mapbox.common.MovementInfo;
import com.mapbox.common.MovementModeObserver;
import com.mapbox.common.battery.AndroidBatteryMonitor;
import com.mapbox.common.movement.AndroidMovementMonitor;
import com.mapbox.maps.renderer.MapboxRenderThread;
import com.mapbox.maps.renderer.RenderEvent;
import com.mapbox.maps.renderer.RendererError;
import com.mapbox.maps.renderer.RendererSetupErrorListener;
import com.mapbox.maps.renderer.egl.EGLCore;
import d1.AbstractFutureC0976h;
import g0.C1118a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import l3.ThreadFactoryC1299a;
import m3.C1369d;
import m3.C1370e;
import t3.C1727o;
import t3.EnumC1726n;
import u.AbstractC1756i;
import x3.C1940a;
import x3.C1944e;
import x3.C1945f;
import x3.RunnableC1943d;
import y3.C1969h;
import y3.C1975n;

/* renamed from: B3.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0081f implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f610a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f611b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f612c;

    public /* synthetic */ RunnableC0081f(int r12, Object r22, Object r32) {
        this.f610a = r12;
        this.f611b = r22;
        this.f612c = r32;
    }

    private final void a() {
        k3.n r02 = (k3.n) this.f611b;
        E3.b r12 = (E3.b) this.f612c;
        monitor-enter(r02);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (r02.f12950b != null) goto L9;
        r02.f12949a.add(r12);     // Catch: Throwable -> L7
    L10:
        monitor-exit(r02);
        return;
    L9:
        r02.f12950b.add(r12.get());     // Catch: Throwable -> L7
        goto L10
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        char r32 = 0;
        int r42 = 1;
        switch(this.f610a) {
            case 0: goto L150;
            case 1: goto L144;
            case 2: goto L129;
            case 3: goto L123;
            case 4: goto L116;
            case 5: goto L114;
            case 6: goto L112;
            case 7: goto L110;
            case 8: goto L108;
            case 9: goto L106;
            case 10: goto L104;
            case 11: goto L102;
            case 12: goto L100;
            case 13: goto L98;
            case 14: goto L96;
            case 15: goto L94;
            case 16: goto L92;
            case 17: goto L90;
            case 18: goto L78;
            case 19: goto L76;
            case 20: goto L71;
            case 21: goto L60;
            case 22: goto L32;
            case 23: goto L6;
            default: goto L4;
        };
    L4:
        v3.C r02 = ((C1944e) this.f611b).f16898c;
        AbstractC0911k r22 = (AbstractC0911k) this.f612c;
        r02.getClass();
        r22.getClass();
        r02.f16159f = r22;
        r02.g();
        return;
    L6:
        C1944e r23 = (C1944e) this.f611b;
        Iterator r52 = ((ArrayList) this.f612c).iterator();
    L8:
        if (r52.hasNext() == false) goto L31;
        C1945f r6 = (C1945f) r52.next();
        int r7 = r6.f16906a;
        C1370e r8 = r6.f16908c;
        p0 r9 = r23.f16902h;
        r9.getClass();
        Iterator r82 = r8.iterator();
    L10:
        C1369d r10 = (C1369d) r82;
        if (((Iterator) r10.f13415b).hasNext() == false) goto L13;
        C1940a r11 = new C1940a((C1969h) r10.next(), r7);
        r9.f10032b = ((C1370e) r9.f10032b).a(r11);
        r9.f10033c = ((C1370e) r9.f10033c).a(r11);
        goto L10
    L13:
        C1370e r83 = r6.f16909d;
        Iterator r102 = r83.iterator();
    L14:
        C1369d r112 = (C1369d) r102;
        if (((Iterator) r112.f13415b).hasNext() == false) goto L17;
        r23.f16896a.f().b((C1969h) r112.next());
        goto L14
    L17:
        Iterator r84 = r83.iterator();
    L18:
        C1369d r103 = (C1369d) r84;
        if (((Iterator) r103.f13415b).hasNext() == false) goto L22;
        C1940a r113 = new C1940a((C1969h) r103.next(), r7);
        r9.f10032b = ((C1370e) r9.f10032b).d(r113);
        r9.f10033c = ((C1370e) r9.f10033c).d(r113);
        goto L18
    L22:
        if (r6.f16907b == true) goto L30;
        SparseArray r62 = r23.j;
        x3.H r85 = (x3.H) r62.get(r7);
        if (r85 == null) goto L26;
        boolean r92 = r42;
    L27:
        Object[] r114 = new Object[r42];
        r114[r32] = Integer.valueOf(r7);
        D5.b.B(r92, "Can't set limbo-free snapshot version for unknown target: %s", r114);
        C1975n r93 = r85.f16878e;
        x3.H r104 = new x3.H(r85.f16874a, r85.f16875b, r85.f16876c, r85.f16877d, r93, r93, r85.g, r85.f16880h);
        r62.put(r7, r104);
        if (C1944e.d(r85, r104, null) == false) goto L30;
        r23.f16903i.e(r104);
        goto L30
    L26:
        r92 = r32;
    L30:
        r32 = 0;
        r42 = 1;
        goto L8
    L31:
        return;
    L32:
        v3.o r33 = (v3.o) this.f611b;
        if (r33.f16228e == null) goto L35;
        boolean r43 = true;
    L36:
        D5.b.B(r43, "SyncEngine not yet initialized", new Object[0]);
        u3.e r44 = (u3.e) this.f612c;
        I2.b.z(1, "FirestoreClient", "Credential changed. Current user: %s", new Object[]{r44.f15874a});
        v3.z r34 = r33.f16228e;
        boolean r53 = r34.f16273l.equals(r44);
        r34.f16273l = r44;
        if (r53 == true) goto L56;
        HashMap r54 = r34.j;
        Iterator r63 = r54.entrySet().iterator();
    L40:
        if (r63.hasNext() == false) goto L45;
        Iterator r72 = ((List) ((Map.Entry) r63.next()).getValue()).iterator();
    L43:
        if (r72.hasNext() == false) goto L40;
        ((TaskCompletionSource) r72.next()).setException(new C1727o("'waitForPendingWrites' task is cancelled due to User change.", EnumC1726n.f15557c));
        goto L43
    L45:
        r54.clear();
        C1944e r55 = r34.f16264a;
        List r64 = r55.f16898c.b();
        r55.c(r44);
        RunnableC1943d r45 = new RunnableC1943d(r55, 0);
        x3.y r86 = r55.f16896a;
        r86.i("Start IndexManager", r45);
        r86.i("Start MutationQueue", new RunnableC1943d(r55, 1));
        List r46 = r55.f16898c.b();
        C1370e r87 = C1969h.f17071c;
        Iterator r24 = Arrays.asList(new List[]{r64, r46}).iterator();
    L47:
        if (r24.hasNext() == false) goto L55;
        Iterator r47 = ((List) r24.next()).iterator();
    L50:
        if (r47.hasNext() == false) goto L47;
        Iterator r65 = ((z3.i) r47.next()).f17149d.iterator();
    L53:
        if (r65.hasNext() == false) goto L50;
        r87 = r87.a(((z3.h) r65.next()).f17143a);
        goto L53
    L55:
        r34.b(r55.f16901f.r(r87), null);
    L56:
        L r03 = r34.f16265b;
        if (r03.f550a == false) goto L194;
        I2.b.z(1, "RemoteStore", "Restarting streams for new credential.", new Object[0]);
        r03.f();
        return;
    L194:
        return;
    L35:
        r43 = false;
        goto L36
    L60:
        Callable r25 = (Callable) this.f611b;
        C2.f r35 = (C2.f) this.f612c;
        Object r26 = r25.call();     // Catch: Exception -> L68
        l3.i r48 = (l3.i) r35.f898b;     // Catch: Exception -> L68
        r48.getClass();     // Catch: Exception -> L68
        if (r26 != null) goto L65;
        r26 = AbstractFutureC0976h.f11042l;     // Catch: Exception -> L68
    L65:
        if (AbstractFutureC0976h.f11041f.j(r48, null, r26) == false) goto L195;
        AbstractFutureC0976h.c(r48);     // Catch: Exception -> L68
        return;
    L195:
        return;
    L68:
        e = move-exception;
        r35.u(e);
        return;
    L71:
        ThreadFactoryC1299a r04 = (ThreadFactoryC1299a) this.f611b;
        Process.setThreadPriority(r04.f13080c);
        StrictMode.ThreadPolicy r05 = r04.f13081d;
        if (r05 == null) goto L74;
        StrictMode.setThreadPolicy(r05);
    L74:
        ((Runnable) this.f612c).run();
        return;
    L76:
        a();
        return;
    L78:
        k3.p r27 = (k3.p) this.f611b;
        E3.b r36 = (E3.b) this.f612c;
        if (r27.f12955b != k3.p.f12953d) goto L89;
        monitor-enter(r27);
        E3.a r49 = r27.f12954a;     // Catch: Throwable -> L85
        r27.f12954a = null;     // Catch: Throwable -> L85
        r27.f12955b = r36;     // Catch: Throwable -> L85
        monitor-exit(r27);     // Catch: Throwable -> L85
        r49.a(r36);
        return;
    L85:
        th = move-exception;
        throw th;
    L89:
        throw new IllegalStateException("provide() can be called only once.");
    L90:
        ((C0089n) this.f611b).j((Typeface) this.f612c);
        return;
    L92:
        C1118a.a((g0.c) this.f611b, (LongSparseArray) this.f612c);
        return;
    L94:
        EGLCore.b((LinkedList) this.f611b, (RendererSetupErrorListener) this.f612c);
        return;
    L96:
        EGLCore.a((HashSet) this.f611b, (RendererError) this.f612c);
        return;
    L98:
        MapboxRenderThread.e((MapboxRenderThread) this.f611b, (RenderEvent) this.f612c);
        return;
    L100:
        AndroidMovementMonitor.a((MovementModeObserver) this.f611b, (MovementInfo) this.f612c);
        return;
    L102:
        AndroidBatteryMonitor.a((BatteryMonitorObserver) this.f611b, (Expected) this.f612c);
        return;
    L104:
        LifecycleUtils.c((B5.c) this.f611b, (LifecycleState) this.f612c);
        return;
    L106:
        LifecycleMonitorAndroid.b((Map.Entry) this.f611b, (LifecycleState) this.f612c);
        return;
    L108:
        AbstractActivityC0756l r06 = (AbstractActivityC0756l) this.f611b;
        C0741G r28 = (C0741G) this.f612c;
        int r37 = AbstractActivityC0756l.f9597x;
        r06.f11906a.a(new C0751g(r28, r06));
        return;
    L110:
        ((C0309n) this.f611b).C((M5.d) this.f612c);
        return;
    L112:
        C3.s r07 = (C3.s) this.f611b;
        r07.getClass();
        ((Runnable) this.f612c).run();
        r07.f956b.release();
        return;
    L114:
        C3.q r08 = (C3.q) this.f611b;
        r08.getClass();
        r08.g = new Date().getTime();
        ((Runnable) this.f612c).run();
        return;
    L116:
        Runnable r09 = (Runnable) this.f611b;
        C3.j r29 = (C3.j) this.f612c;
        r09.run();     // Catch: Throwable -> L120
        ((C3.i) r29).f930a.release();
        return;
    L120:
        th = move-exception;
        ((C3.i) r29).f930a.release();
        throw th;
    L123:
        TaskCompletionSource r210 = (TaskCompletionSource) this.f611b;
        r210.setResult(((Callable) this.f612c).call());     // Catch: Exception -> L126
        return;
    L126:
        e = move-exception;
        r210.setException(e);
        throw new RuntimeException(e);
    L129:
        L r010 = (L) this.f611b;
        r010.getClass();
        EnumC0090o r38 = EnumC0090o.f643b;
        EnumC0090o r410 = (EnumC0090o) this.f612c;
        boolean r39 = r410.equals(r38);
        F r56 = (F) r010.g;
        if (r39 == false) goto L135;
        if (AbstractC1756i.c(r56.f530a, 2) == false) goto L135;
        return;
    L135:
        if (r410.equals(EnumC0090o.f642a) == false) goto L140;
        if (AbstractC1756i.c(r56.f530a, 3) == false) goto L140;
        return;
    L140:
        if (r010.f550a == false) goto L199;
        I2.b.z(1, "RemoteStore", "Restarting streams for network reachability change.", new Object[0]);
        r010.f();
        return;
    L199:
        return;
    L144:
        B.K r011 = (B.K) this.f611b;
        j0 r310 = (j0) this.f612c;
        boolean r411 = r310.e();
        AbstractC0082g r012 = (AbstractC0082g) r011.f296d;
        if (r411 == false) goto L147;
        int r73 = 0;
        I2.b.z(1, r012.getClass().getSimpleName(), "(%x) Stream closed.", new Object[]{Integer.valueOf(System.identityHashCode(r012))});
    L148:
        D5.b.B(r012.d(), "Can't handle server close on non-started stream!", new Object[r73]);
        r012.a(M.f563e, r310);
        return;
    L147:
        r73 = 0;
        I2.b.z(2, r012.getClass().getSimpleName(), "(%x) Stream closed with status: %s.", new Object[]{Integer.valueOf(System.identityHashCode(r012)), r310});
        goto L148
    L150:
        B.K r013 = (B.K) this.f611b;
        HashMap r311 = new HashMap();
        Z r412 = (Z) this.f612c;
        if (r412.f9920b != 0) goto L153;
        Set r57 = Collections.emptySet();
    L158:
        Iterator r58 = r57.iterator();
    L160:
        if (r58.hasNext() == false) goto L165;
        String r66 = (String) r58.next();
        if (r.f652d.contains(r66.toLowerCase(Locale.ENGLISH)) == false) goto L160;
        C0820h r74 = Z.f9917d;
        BitSet r88 = c5.W.f9911d;
        r311.put(r66, (String) r412.c(new c5.U(r66, r74)));
        goto L160
    L165:
        if (r311.isEmpty() == true) goto L200;
        AbstractC0082g r014 = (AbstractC0082g) r013.f296d;
        I2.b.z(1, r014.getClass().getSimpleName(), "(%x) Stream received headers: %s", new Object[]{Integer.valueOf(System.identityHashCode(r014)), r311});
        return;
    L200:
        return;
    L153:
        HashSet r59 = new HashSet(r412.f9920b);
        int r67 = 0;
    L155:
        if (r67 >= r412.f9920b) goto L157;
        r59.add(new String(r412.e(r67), 0));
        r67 = r67 + 1;
        goto L155
    L157:
        r57 = Collections.unmodifiableSet(r59);
        goto L158
    }
}
