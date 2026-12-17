package e5;

import B3.C0092q;
import B3.RunnableC0078c;
import B3.RunnableC0079d;
import c5.AbstractC0808B;
import c5.AbstractC0817e;
import c5.AbstractC0834w;
import c5.C0813a;
import c5.C0814b;
import c5.C0824l;
import c5.C0828p;
import c5.C0830s;
import c5.C0835x;
import c5.EnumC0823k;
import c5.InterfaceC0821i;
import com.google.protobuf.AbstractC0891a;
import j5.C1233a;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public final class D implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11234a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f11235b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f11236c;

    public /* synthetic */ D(int r12, Object r22, Object r32) {
        this.f11234a = r12;
        this.f11235b = r22;
        this.f11236c = r32;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int r22 = 19;
        int r32 = 20;
        B.O r52 = null;
        K.K r53 = null;
        r53 = null;
        r52 = null;
        c5.c0 r54 = null;
        B.O r55 = null;
        boolean r6 = false;
        Object[] r62 = null;
        r62 = null;
        int r63 = 0;
        boolean r64 = false;
        r64 = false;
        boolean r65 = false;
        boolean r66 = false;
        r66 = false;
        r6 = false;
        boolean r7 = true;
        char r72 = 1;
        switch(this.f11234a) {
            case 0: goto L282;
            case 1: goto L280;
            case 2: goto L278;
            case 3: goto L276;
            case 4: goto L274;
            case 5: goto L272;
            case 6: goto L270;
            case 7: goto L268;
            case 8: goto L266;
            case 9: goto L264;
            case 10: goto L262;
            case 11: goto L260;
            case 12: goto L258;
            case 13: goto L201;
            case 14: goto L179;
            case 15: goto L153;
            case 16: goto L141;
            case 17: goto L54;
            case 18: goto L46;
            case 19: goto L44;
            case 20: goto L13;
            case 21: goto L8;
            case 22: goto L6;
            default: goto L4;
        };
    L4:
        ((G0) ((g2) this.f11235b).f11681c).f11277u.c((L3.c) this.f11236c);
        return;
    L6:
        ((G0) ((g2) this.f11235b).f11681c).f11277u.b((c5.Z) this.f11236c);
        return;
    L8:
        G0 r02 = (G0) this.f11235b;
        L1 r03 = r02.p(r02.f11271o.f11304e, false);
        if (r03 == null) goto L295;
        ((G0) this.f11235b).f11260b.execute(new D(r32, this, r03));
        return;
    L295:
        return;
    L13:
        Object r23 = ((G0) ((D) this.f11235b).f11235b).f11266i;
        monitor-enter(r23);
        D r04 = (D) this.f11235b;     // Catch: Throwable -> L28
        if (((K.K) r04.f11236c).f3186b == false) goto L18;
        r62 = 1;
    L35:
        monitor-exit(r23);     // Catch: Throwable -> L28
        if (r62 == null) goto L38;
        L1 r05 = (L1) this.f11236c;
        r05.f11334a.e(new g2(4, (G0) ((D) this.f11235b).f11235b, r05));
        ((L1) this.f11236c).f11334a.i(c5.j0.f9986f.g("Unneeded hedging"));
        return;
    L38:
        if (r53 == null) goto L40;
        G0 r06 = (G0) ((D) this.f11235b).f11235b;
        r53.o(r06.f11262d.schedule(new D(21, r06, r53), r06.g.f11664b, TimeUnit.NANOSECONDS));
    L40:
        ((G0) ((D) this.f11235b).f11235b).r((L1) this.f11236c);
        return;
    L18:
        G0 r07 = (G0) r04.f11235b;     // Catch: Throwable -> L28
        r07.f11271o = r07.f11271o.a((L1) this.f11236c);     // Catch: Throwable -> L28
        G0 r08 = (G0) ((D) this.f11235b).f11235b;     // Catch: Throwable -> L28
        if (r08.t(r08.f11271o) == false) goto L30;
        M1 r09 = ((G0) ((D) this.f11235b).f11235b).f11269m;     // Catch: Throwable -> L28
        if (r09 != null) goto L23;
    L27:
        G0 r010 = (G0) ((D) this.f11235b).f11235b;     // Catch: Throwable -> L28
        r53 = new K.K(r010.f11266i);     // Catch: Throwable -> L28
        r010.f11279w = r53;     // Catch: Throwable -> L28
        goto L35
    L23:
        if (r09.f11345d.get() > r09.f11343b) goto L26;
        r72 = 0;
    L26:
        if (r72 != 0) goto L27;
    L30:
        G0 r011 = (G0) ((D) this.f11235b).f11235b;     // Catch: Throwable -> L28
        I1 r33 = r011.f11271o;     // Catch: Throwable -> L28
        if (r33.f11306h == true) goto L34;
        r33 = new I1(r33.f11301b, r33.f11302c, r33.f11303d, r33.f11305f, r33.g, r33.f11300a, true, r33.f11304e);     // Catch: Throwable -> L28
    L34:
        r011.f11271o = r33;     // Catch: Throwable -> L28
        ((G0) ((D) this.f11235b).f11235b).f11279w = null;     // Catch: Throwable -> L28
    L28:
        th = move-exception;
        throw th;
    L44:
        ((C1071q) this.f11236c).run();
        N0 r012 = (N0) this.f11235b;
        r012.f11361n.g.f11445p.execute(new E(r012, r7 ? 1 : 0));
        return;
    L46:
        O0 r013 = (O0) this.f11236c;
        Object r24 = r013.f11376d.get();
        C0 r34 = R0.f11404m0;
        N0 r42 = (N0) this.f11235b;
        if (r24 != r34) goto L52;
        R0 r014 = r013.g;
        if (r014.f11410E != null) goto L51;
        r014.f11410E = new LinkedHashSet();
        r014.f11431c0.c(r014.f11411F, true);
    L51:
        r014.f11410E.add(r42);
        return;
    L52:
        r42.i();
        return;
    L54:
        K0 r015 = (K0) this.f11235b;
        R0 r8 = r015.f11327c;
        if (r8.f11454y != r015.f11326b) goto L304;
        c5.d0 r016 = (c5.d0) this.f11236c;
        List r9 = r016.f9947a;
        r8.f11420R.n(1, "Resolved address: {0}, config={1}", new Object[]{r9, r016.f9948b});
        R0 r017 = ((K0) this.f11235b).f11327c;
        if (r017.f11437f0 == 2) goto L60;
        r017.f11420R.n(2, "Address resolved: {0}", new Object[]{r9});
        ((K0) this.f11235b).f11327c.f11437f0 = 2;
    L60:
        c5.d0 r018 = (c5.d0) this.f11236c;
        c5.c0 r82 = r018.f9949c;
        O1 r10 = (O1) r018.f9948b.f9927a.get(Q1.g);
        C0814b r019 = ((c5.d0) this.f11236c).f9948b;
        C0813a r11 = AbstractC0808B.f9875a;
        AbstractC0808B r020 = (AbstractC0808B) r019.f9927a.get(r11);
        if (r82 == null) goto L65;
        Object r12 = r82.f9943b;
        if (r12 == null) goto L65;
        X0 r122 = (X0) r12;
    L66:
        if (r82 == null) goto L68;
        c5.j0 r13 = r82.f9942a;
    L69:
        R0 r14 = ((K0) this.f11235b).f11327c;
        if (r14.f11425W == true) goto L77;
        if (r122 == null) goto L73;
        r14.f11420R.m(2, "Service config from name resolver discarded by channel settings");
    L73:
        ((K0) this.f11235b).f11327c.getClass();
        X0 r83 = R0.f11403l0;
        if (r020 == null) goto L76;
        ((K0) this.f11235b).f11327c.f11420R.m(2, "Config selector from name resolver discarded by channel settings");
    L76:
        ((K0) this.f11235b).f11327c.f11422T.v(r83.b());
    L106:
        C0814b r021 = ((c5.d0) this.f11236c).f9948b;
        K0 r123 = (K0) this.f11235b;
        if (r123.f11325a != r123.f11327c.f11406A) goto L301;
        r021.getClass();
        I.v r124 = new I.v(r021);
        if (((C0814b) r124.f2902b).f9927a.containsKey(r11) == false) goto L111;
        IdentityHashMap r022 = new IdentityHashMap(((C0814b) r124.f2902b).f9927a);
        r022.remove(r11);
        r124.f2902b = new C0814b(r022);
    L111:
        IdentityHashMap r023 = (IdentityHashMap) r124.f2903c;
        if (r023 == null) goto L114;
        r023.remove(r11);
    L114:
        Map r024 = r83.f11556f;
        if (r024 == null) goto L117;
        r124.W(c5.M.f9896b, r024);
        r124.r();
    L117:
        C0814b r025 = r124.r();
        C0092q r112 = ((K0) this.f11235b).f11325a.f11310d;
        C0814b r125 = C0814b.f9926b;
        c5.J r126 = new c5.J(r9, r025, r83.f11555e);
        r112.getClass();
        X1 r026 = (X1) r126.f9895c;
        J0 r84 = (J0) r112.f649c;
        if (r026 == null) goto L290;
    L126:
        c5.N r56 = (c5.N) r112.f650d;
        c5.N r92 = r026.f11557a;
        if (r56 != null) goto L129;
    L130:
        r84.t(EnumC0823k.f9998a, new C1038f(0));
        ((c5.M) r112.f648b).f();
        r112.f650d = r92;
        c5.M r57 = (c5.M) r112.f648b;
        r112.f648b = r92.b(r84);
        r84.f11311e.f11420R.n(2, "Load balancer changed from {0} to {1}", new Object[]{r57.getClass().getSimpleName(), ((c5.M) r112.f648b).getClass().getSimpleName()});
    L131:
        Object r027 = r026.f11558b;
        if (r027 == null) goto L134;
        r84.f11311e.f11420R.n(1, "Load-balancing config: {0}", new Object[]{r027});
    L134:
        c5.j0 r028 = ((c5.M) r112.f648b).a(new c5.J(r126.f9893a, r126.f9894b, r027));
    L135:
        if (r10 == null) goto L302;
        boolean r029 = r028.e();
        Q1 r43 = r10.f11379a;
        if (r029 == false) goto L139;
        C1047i r030 = r43.f11396e;
        c5.q0 r25 = r030.f11688b;
        r25.d();
        r25.execute(new RunnableC0079d(r030, r32));
        return;
    L139:
        r43.f11396e.a(new RunnableC0078c(r43, r22));
        return;
    L302:
        return;
    L129:
        if (r92.a().equals(((c5.N) r112.f650d).a()) == true) goto L131;
    L290:
        g2 r031 = (g2) r112.f651e;     // Catch: C1044h -> L124
        String r93 = (String) r031.f11681c;     // Catch: C1044h -> L124
        c5.N r032 = ((c5.O) r031.f11680b).c(r93);     // Catch: C1044h -> L124
        if (r032 == null) goto L123;
        r026 = new X1(r032, null);
        goto L126
    L123:
        throw new C1044h("Trying to load '" + r93 + "' because using default policy, but it's unavailable");     // Catch: C1044h -> L124
    L124:
        e = move-exception;
        r84.t(EnumC0823k.f10000c, new C1046h1(c5.j0.f9991m.g(e.getMessage())));
        ((c5.M) r112.f648b).f();
        r112.f650d = null;
        r112.f648b = new C1041g();
        r028 = c5.j0.f9985e;
        goto L135
    L301:
        return;
    L77:
        if (r122 == null) goto L83;
        if (r020 == null) goto L82;
        r14.f11422T.v(r020);
        if (r122.b() == null) goto L95;
        ((K0) this.f11235b).f11327c.f11420R.m(1, "Method configs in service config will be discarded due to presence ofconfig-selector");
    L95:
        if (r122.equals(((K0) this.f11235b).f11327c.f11423U) == true) goto L286;
        C1056l r033 = ((K0) this.f11235b).f11327c.f11420R;
        if (r122 != R0.f11403l0) goto L99;
        String r85 = " to empty";
    L100:
        r033.n(2, "Service config changed{0}", new Object[]{r85});
        R0 r034 = ((K0) this.f11235b).f11327c;
        r034.f11423U = r122;
        r034.f11433d0.f11134b = r122.f11554d;
        goto L286
    L99:
        r85 = "";
    L286:
        ((K0) this.f11235b).f11327c.f11424V = true;     // Catch: RuntimeException -> L103
    L105:
        r83 = r122;
    L103:
        e = move-exception;
        R0.f11398g0.log(Level.WARNING, "[" + ((K0) this.f11235b).f11327c.f11432d + "] Unexpected exception from parsing service config", e);
        goto L105
    L82:
        r14.f11422T.v(r122.b());
        goto L95
    L83:
        if (r13 != null) goto L85;
        r122 = R0.f11403l0;
        r14.f11422T.v(null);
        goto L95
    L85:
        if (r14.f11424V == true) goto L92;
        r14.f11420R.m(2, "Fallback to error due to invalid first service config without default config");
        ((K0) this.f11235b).h(r82.f9942a);
        if (r10 == null) goto L298;
        boolean r035 = r82.f9942a.e();
        Q1 r44 = r10.f11379a;
        if (r035 == false) goto L91;
        C1047i r036 = r44.f11396e;
        c5.q0 r26 = r036.f11688b;
        r26.d();
        r26.execute(new RunnableC0079d(r036, r32));
        return;
    L91:
        r44.f11396e.a(new RunnableC0078c(r44, r22));
        return;
    L298:
        return;
    L92:
        r122 = r14.f11423U;
        goto L95
    L68:
        r13 = null;
    L65:
        r122 = null;
        goto L66
    L304:
        return;
    L141:
        K0 r037 = (K0) this.f11235b;
        r037.getClass();
        Logger r27 = R0.f11398g0;
        Level r35 = Level.WARNING;
        R0 r86 = r037.f11327c;
        Object r94 = r86.f11432d;
        c5.j0 r102 = (c5.j0) this.f11236c;
        r27.log(r35, "[{0}] Failed to resolve name. status={1}", new Object[]{r94, r102});
        O0 r28 = r86.f11422T;
        if (r28.f11376d.get() != R0.f11404m0) goto L145;
        r28.v(null);
    L145:
        if (r86.f11437f0 == 3) goto L147;
        r86.f11420R.n(3, "Failed to resolve name: {0}", new Object[]{r102});
        r86.f11437f0 = 3;
    L147:
        J0 r29 = r86.f11406A;
        J0 r038 = r037.f11325a;
        if (r038 != r29) goto L305;
        ((c5.M) r038.f11310d.f648b).c(r102);
        return;
    L305:
        return;
    L179:
        C1069p0 r039 = ((C1077s0) this.f11235b).f11798l;
        SocketAddress r040 = (SocketAddress) ((C0830s) r039.f11753a.get(r039.f11754b)).f10046a.get(r039.f11755c);
        C1069p0 r210 = ((C1077s0) this.f11235b).f11798l;
        r210.f11753a = (List) this.f11236c;
        r210.d();
        ((C1077s0) this.f11235b).f11799m = (List) this.f11236c;
        EnumC0823k r211 = ((C1077s0) this.f11235b).f11809w.f10006a;
        EnumC0823k r36 = EnumC0823k.f9999b;
        if (r211 != r36) goto L182;
    L183:
        C1069p0 r212 = ((C1077s0) this.f11235b).f11798l;
    L185:
        if (r63 >= r212.f11753a.size()) goto L191;
        int r45 = ((C0830s) r212.f11753a.get(r63)).f10046a.indexOf(r040);
        if (r45 != (-1)) goto L189;
        r63 = r63 + 1;
        goto L185
    L189:
        r212.f11754b = r63;
        r212.f11755c = r45;
    L194:
        C1066o0 r041 = null;
    L195:
        if (r041 == null) goto L310;
        C1077s0 r213 = (C1077s0) this.f11235b;
        if (r213.f11803q == null) goto L199;
        r213.f11804r.f(c5.j0.f9992n.g("InternalSubchannel closed transport early due to address change"));
        ((C1077s0) this.f11235b).f11803q.c();
        C1077s0 r214 = (C1077s0) this.f11235b;
        r214.f11803q = null;
        r214.f11804r = null;
    L199:
        C1077s0 r215 = (C1077s0) this.f11235b;
        r215.f11804r = r041;
        r215.f11803q = r215.f11797k.c(new RunnableC0078c(this, 11), 5, TimeUnit.SECONDS, r215.f11794f);
        return;
    L310:
        return;
    L191:
        if (((C1077s0) this.f11235b).f11809w.f10006a != r36) goto L193;
        r041 = ((C1077s0) this.f11235b).f11808v;
        ((C1077s0) this.f11235b).f11808v = null;
        ((C1077s0) this.f11235b).f11798l.d();
        C1077s0.g((C1077s0) this.f11235b, EnumC0823k.f10001d);
        goto L195
    L193:
        ((C1077s0) this.f11235b).f11807u.f(c5.j0.f9992n.g("InternalSubchannel closed pending transport due to address change"));
        C1077s0 r042 = (C1077s0) this.f11235b;
        r042.f11807u = null;
        r042.f11798l.d();
        C1077s0.h((C1077s0) this.f11235b);
        goto L194
    L182:
        if (((C1077s0) this.f11235b).f11809w.f10006a != EnumC0823k.f9998a) goto L194;
    L201:
        AbstractC0834w r216 = (AbstractC0834w) this.f11236c;
        Logger r46 = T.f11493v;
        Level r87 = Level.FINER;
        boolean r95 = r46.isLoggable(r87);
        T r103 = (T) this.f11235b;
        if (r95 == false) goto L284;
        r46.finer("Attempting DNS resolution of " + r103.f11502i);
    L284:
        C0835x r96 = r103.f11498d.a(InetSocketAddress.createUnresolved(r103.f11502i, r103.j));     // Catch: Throwable -> L214 IOException -> L216
        if (r96 == null) goto L207;
        C0830s r113 = new C0830s(r96);     // Catch: Throwable -> L214 IOException -> L216
    L208:
        List r97 = Collections.emptyList();     // Catch: Throwable -> L214 IOException -> L216
        C0814b r127 = C0814b.f9926b;     // Catch: Throwable -> L214 IOException -> L216
        c5.q0 r132 = r103.f11505m;
        if (r113 != null) goto L212;
        B.O r47 = r103.u();     // Catch: Throwable -> L214 IOException -> L216
        c5.j0 r043 = (c5.j0) r47.f318b;     // Catch: Throwable -> L228 IOException -> L230
        if (r043 == null) goto L232;
        r216.h(r043);     // Catch: Throwable -> L228 IOException -> L230
        if (((c5.j0) r47.f318b) != null) goto L226;
        r65 = true;
    L226:
        Q r044 = new Q(this, r65);
    L227:
        r132.execute(r044);
        return;
    L232:
        List r045 = (List) r47.f319c;     // Catch: Throwable -> L228 IOException -> L230
        if (r045 == null) goto L235;
        r97 = r045;
    L235:
        c5.c0 r046 = (c5.c0) r47.f320d;     // Catch: Throwable -> L228 IOException -> L230
        if (r046 == null) goto L238;
        r54 = r046;
    L238:
        List r047 = r97;
        c5.c0 r16 = r54;
        r52 = r47;
        c5.c0 r48 = r16;
    L239:
        r216.l(new c5.d0(r047, r127, r48));     // Catch: Throwable -> L214 IOException -> L216
        if (r52 != null) goto L242;
    L244:
        r044 = new Q(this, r64);
        goto L227
    L242:
        if (((c5.j0) r52.f318b) != null) goto L244;
        r64 = true;
    L230:
        e = e;
        r52 = r47;
    L245:
        r216.h(c5.j0.f9992n.g("Unable to resolve host " + r103.f11502i).f(e));     // Catch: Throwable -> L214
        if (r52 != null) goto L248;
    L250:
        r103.f11505m.execute(new Q(this, r66));
        return;
    L248:
        if (((c5.j0) r52.f318b) != null) goto L250;
        r66 = true;
    L228:
        th = th;
        r55 = r47;
    L252:
        if (r55 != null) goto L254;
    L256:
        r103.f11505m.execute(new Q(this, r6));
        throw th;
    L254:
        if (((c5.j0) r55.f318b) != null) goto L256;
        r6 = true;
        goto L256
    L212:
        if (r46.isLoggable(r87) == false) goto L218;
        r46.finer("Using proxy address " + r113);     // Catch: Throwable -> L214 IOException -> L216
    L218:
        r047 = Collections.singletonList(r113);     // Catch: Throwable -> L214 IOException -> L216
        r48 = null;
        goto L239
    L207:
        r113 = null;
    L214:
        th = th;
    L216:
        e = e;
        goto L245
    L258:
        ((N) this.f11235b).f11346a.b((c5.Z) this.f11236c);
        return;
    L260:
        ((N) this.f11235b).f11346a.c((L3.c) this.f11236c);
        return;
    L262:
        ((O) this.f11235b).f11370c.i((c5.j0) this.f11236c);
        return;
    L264:
        ((O) this.f11235b).f11370c.l((C1233a) this.f11236c);
        return;
    L266:
        ((O) this.f11235b).f11370c.j((C0828p) this.f11236c);
        return;
    L268:
        ((O) this.f11235b).f11370c.f((c5.r) this.f11236c);
        return;
    L270:
        ((O) this.f11235b).f11370c.a((InterfaceC0821i) this.f11236c);
        return;
    L272:
        v0.c.z("Channel must have been shut down", ((R0) ((K) this.f11235b).f11321h.f16851b).f11415J.get());
        return;
    L274:
        ((H) this.f11235b).f11286a.j((AbstractC0891a) this.f11236c);
        return;
    L276:
        ((H) this.f11235b).f11286a.i((c5.Z) this.f11236c);
        return;
    L278:
        ((N0) this.f11235b).f11355f.d((com.google.protobuf.D) this.f11236c);
        return;
    L280:
        AbstractC0817e r048 = ((N0) this.f11235b).f11355f;
        c5.j0 r217 = (c5.j0) this.f11236c;
        r048.a(r217.f9996b, r217.f9997c);
        return;
    L282:
        ((N0) this.f11235b).f(c5.j0.f9987h.g(((StringBuilder) this.f11236c).toString()), true);
        return;
    L153:
        if (((C1077s0) ((K.K) this.f11235b).f3188d).f11809w.f10006a == EnumC0823k.f10002e) goto L309;
        C1066o0 r049 = ((C1077s0) ((K.K) this.f11235b).f3188d).f11808v;
        K.K r218 = (K.K) this.f11235b;
        C1066o0 r37 = (C1066o0) r218.f3187c;
        if (r049 != r37) goto L158;
        ((C1077s0) r218.f3188d).f11808v = null;
        ((C1077s0) ((K.K) this.f11235b).f3188d).f11798l.d();
        C1077s0.g((C1077s0) ((K.K) this.f11235b).f3188d, EnumC0823k.f10001d);
        return;
    L158:
        C1077s0 r050 = (C1077s0) r218.f3188d;
        if (r050.f11807u == r37) goto L161;
        return;
    L161:
        if (r050.f11809w.f10006a != EnumC0823k.f9998a) goto L163;
        boolean r051 = true;
    L164:
        v0.c.y(((C1077s0) ((K.K) this.f11235b).f3188d).f11809w.f10006a, "Expected state is CONNECTING, actual state is %s", r051);
        C1069p0 r052 = ((C1077s0) ((K.K) this.f11235b).f3188d).f11798l;
        C0830s r219 = (C0830s) r052.f11753a.get(r052.f11754b);
        int r38 = r052.f11755c + 1;
        r052.f11755c = r38;
        if (r38 < r219.f10046a.size()) goto L167;
        r052.f11754b++;
        r052.f11755c = 0;
    L167:
        C1069p0 r053 = ((C1077s0) ((K.K) this.f11235b).f3188d).f11798l;
        if (r053.f11754b >= r053.f11753a.size()) goto L170;
        C1077s0.h((C1077s0) ((K.K) this.f11235b).f3188d);
        return;
    L170:
        C1077s0 r054 = (C1077s0) ((K.K) this.f11235b).f3188d;
        r054.f11807u = null;
        r054.f11798l.d();
        C1077s0 r055 = (C1077s0) ((K.K) this.f11235b).f3188d;
        c5.j0 r220 = (c5.j0) this.f11236c;
        r055.f11797k.d();
        v0.c.p("The error status must not be OK", !r220.e());
        r055.i(new C0824l(EnumC0823k.f10000c, r220));
        if (r055.f11800n != null) goto L173;
        r055.f11791c.getClass();
        r055.f11800n = e2.g();
    L173:
        long r88 = r055.f11800n.a();
        TimeUnit r142 = TimeUnit.NANOSECONDS;
        long r128 = r88 - r055.f11801o.a(r142);
        r055.f11796i.n(2, "TRANSIENT_FAILURE ({0}). Will reconnect after {1} ns", new Object[]{C1077s0.j(r220), Long.valueOf(r128)});
        if (r055.f11802p == null) goto L177;
        r7 = false;
    L177:
        v0.c.z("previous reconnectTask is not done", r7);
        r055.f11802p = r055.f11797k.c(new RunnableC1054k0(r055, r6 ? 1 : 0), r128, r142, r055.f11794f);
        return;
    L163:
        r051 = false;
        goto L164
    }

    public D(T r22, AbstractC0834w r32) {
        this.f11234a = 13;
        this.f11235b = r22;
        v0.c.t(r32, "savedListener");
        this.f11236c = r32;
    }

    public D(O0 r22, N0 r32) {
        this.f11234a = 18;
        this.f11236c = r22;
        this.f11235b = r32;
    }
}
