package S;

import android.os.Trace;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import o5.C1514n;
import p5.AbstractC1544j;
import r.C1585C;

/* renamed from: S.q0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0491q0 extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0494s0 f6527a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1585C f6528b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1585C f6529c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f6530d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f6531e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C1585C f6532f;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ List f6533l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ C1585C f6534m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Set f6535n;

    public C0491q0(C0494s0 r12, C1585C r22, C1585C r32, List r42, List r52, C1585C r6, List r7, C1585C r8, Set r9) {
        this.f6527a = r12;
        this.f6528b = r22;
        this.f6529c = r32;
        this.f6530d = r42;
        this.f6531e = r52;
        this.f6532f = r6;
        this.f6533l = r7;
        this.f6534m = r8;
        this.f6535n = r9;
        super(1);
    }

    @Override // B5.c
    public final Object invoke(Object r27) {
        long r22 = ((Number) r27).longValue();
        if (C0494s0.r(this.f6527a) == false) goto L10;
        C0494s0 r42 = this.f6527a;
        Trace.beginSection("Recomposer:animation");
        r42.f6550a.c(r22);     // Catch: Throwable -> L7
        c0.r.h();     // Catch: Throwable -> L7
        Trace.endSection();
    L7:
        th = move-exception;
        Trace.endSection();
        throw th;
    L10:
        C0494s0 r23 = this.f6527a;
        C1585C r8 = this.f6528b;
        C1585C r9 = this.f6529c;
        List r10 = this.f6530d;
        List r43 = this.f6531e;
        C1585C r11 = this.f6532f;
        List r12 = this.f6533l;
        C1585C r13 = this.f6534m;
        Set r32 = this.f6535n;
        Trace.beginSection("Recomposer:recompose");
        C0494s0.t(r23);     // Catch: Throwable -> L44
        Object r52 = r23.f6551b;     // Catch: Throwable -> L44
        monitor-enter(r52);     // Catch: Throwable -> L44
        U.d r02 = r23.f6556h;     // Catch: Throwable -> L19
        int r6 = r02.f6956c;     // Catch: Throwable -> L19
        if (r6 <= 0) goto L21;
        Object[] r03 = r02.f6954a;     // Catch: Throwable -> L19
        int r14 = 0;
    L16:
        r10.add((C0495t) r03[r14]);     // Catch: Throwable -> L19
        r14 = r14 + 1;     // Catch: Throwable -> L19
        if (r14 < r6) goto L16;
    L21:
        r23.f6556h.h();     // Catch: Throwable -> L19
        monitor-exit(r52);     // Catch: Throwable -> L44
        r8.b();     // Catch: Throwable -> L44
        r9.b();     // Catch: Throwable -> L44
    L25:
        if (r10.isEmpty() == true) goto L27;
    L28:
        List r15 = r43;
        C1585C r142 = r8;
        C1585C r232 = r9;
        int r04 = r10.size();     // Catch: Throwable -> L142 Exception -> L202
        int r44 = 0;
    L135:
        if (r44 >= r04) goto L155;
        C0495t r53 = (C0495t) r10.get(r44);     // Catch: Throwable -> L142 Exception -> L153
        C1585C r82 = r142;
        C0495t r62 = C0494s0.s(r23, r53, r82);     // Catch: Throwable -> L142 Exception -> L151
        if (r62 != null) goto L229;
    L141:
        C1585C r92 = r232;
        r92.a(r53);     // Catch: Throwable -> L142 Exception -> L149
        r44 = r44 + 1;
        r142 = r82;
        r232 = r92;
    L149:
        e = e;
    L150:
        List r45 = r15;
    L204:
        r23.F(e, null);     // Catch: Throwable -> L142
        C0492r0.c(r23, r10, r45, r12, r11, r13, r82, r92);     // Catch: Throwable -> L142
        r10.clear();     // Catch: Throwable -> L44
    L48:
        Trace.endSection();
        return C1514n.f14137a;
    L229:
        r12.add(r62);     // Catch: Throwable -> L142 Exception -> L144
    L144:
        e = e;
    L145:
        r45 = r15;
        r92 = r232;
    L151:
        e = e;
    L152:
        r92 = r232;
    L153:
        e = e;
        r82 = r142;
        goto L152
    L155:
        r8 = r142;
        r9 = r232;
        r10.clear();     // Catch: Throwable -> L44
        if (r8.h() == false) goto L159;
    L160:
        Object r46 = r23.f6551b;     // Catch: Throwable -> L44
        monitor-enter(r46);     // Catch: Throwable -> L44
        List r05 = r23.A();     // Catch: Throwable -> L169
        int r54 = r05.size();     // Catch: Throwable -> L169
        int r63 = 0;
    L163:
        if (r63 >= r54) goto L172;
        C0495t r7 = (C0495t) r05.get(r63);     // Catch: Throwable -> L169
        if (r9.c(r7) == true) goto L171;
        if (r7.u(r32) == false) goto L171;
        r10.add(r7);     // Catch: Throwable -> L169
    L171:
        r63 = r63 + 1;     // Catch: Throwable -> L169
        goto L163
    L172:
        U.d r06 = r23.f6556h;     // Catch: Throwable -> L169
        int r55 = r06.f6956c;     // Catch: Throwable -> L169
        int r64 = 0;
        int r72 = 0;
    L173:
        if (r64 >= r55) goto L182;
        C0495t r143 = (C0495t) r06.f6954a[r64];     // Catch: Throwable -> L169
        if (r9.c(r143) == false) goto L177;
    L179:
        if (r72 <= 0) goto L181;
        Object[] r144 = r06.f6954a;     // Catch: Throwable -> L169
        r144[r64 - r72] = r144[r64];     // Catch: Throwable -> L169
    L181:
        r64 = r64 + 1;     // Catch: Throwable -> L169
        goto L173
    L177:
        if (r10.contains(r143) == true) goto L179;
        r10.add(r143);     // Catch: Throwable -> L169
        r72 = r72 + 1;     // Catch: Throwable -> L169
        goto L181
    L182:
        int r73 = r55 - r72;     // Catch: Throwable -> L169
        AbstractC1544j.c0(r06.f6954a, r73, r55);     // Catch: Throwable -> L169
        r06.f6956c = r73;     // Catch: Throwable -> L169
        monitor-exit(r46);     // Catch: Throwable -> L44
    L185:
        if (r10.isEmpty() == true) goto L186;
        r43 = r15;
        goto L25
    L186:
        r43 = r15;
        C0492r0.d(r43, r23);     // Catch: Throwable -> L44 Exception -> L196
    L188:
        if (r43.isEmpty() == true) goto L25;
        List r07 = r23.E(r43, r8);     // Catch: Throwable -> L44 Exception -> L196
        r11.getClass();     // Catch: Throwable -> L44 Exception -> L196
        Iterator r08 = r07.iterator();     // Catch: Throwable -> L44 Exception -> L196
    L192:
        if (r08.hasNext() == false) goto L194;
        Object r56 = r08.next();     // Catch: Throwable -> L44 Exception -> L196
        r11.f14997b[r11.d(r56)] = r56;     // Catch: Throwable -> L44 Exception -> L196
        goto L192
    L194:
        C0492r0.d(r43, r23);     // Catch: Throwable -> L44 Exception -> L196
        goto L188
    L196:
        e = move-exception;
        r23.F(e, null);     // Catch: Throwable -> L44
        C0492r0.c(r23, r10, r43, r12, r11, r13, r8, r9);     // Catch: Throwable -> L44
        goto L48
    L169:
        th = move-exception;
        throw th;     // Catch: Throwable -> L44
    L159:
        if (r23.f6556h.m() == false) goto L185;
    L202:
        e = e;
        r82 = r142;
    L142:
        th = move-exception;
        r10.clear();     // Catch: Throwable -> L44
        throw th;     // Catch: Throwable -> L44
    L27:
        if (r43.isEmpty() == false) goto L28;
        if (r12.isEmpty() == true) goto L53;
        int r09 = r12.size();     // Catch: Throwable -> L34 Exception -> L36
        int r33 = 0;
    L32:
        if (r33 >= r09) goto L38;
        r13.a((C0495t) r12.get(r33));     // Catch: Throwable -> L34 Exception -> L36
        r33 = r33 + 1;     // Catch: Throwable -> L34 Exception -> L36
        goto L32
    L38:
        int r010 = r12.size();     // Catch: Throwable -> L34 Exception -> L36
        int r34 = 0;
    L39:
        if (r34 >= r010) goto L42;
        ((C0495t) r12.get(r34)).d();     // Catch: Throwable -> L34 Exception -> L36
        r34 = r34 + 1;
        goto L39
    L42:
        r12.clear();     // Catch: Throwable -> L44
    L36:
        e = move-exception;
        r23.F(e, null);     // Catch: Throwable -> L34
        C0492r0.c(r23, r10, r43, r12, r11, r13, r8, r9);     // Catch: Throwable -> L34
        r12.clear();     // Catch: Throwable -> L44
        goto L48
    L34:
        th = move-exception;
        r12.clear();     // Catch: Throwable -> L44
        throw th;     // Catch: Throwable -> L44
    L53:
        if (r11.h() == true) goto L238;
        List r152 = r43;
    L88:
        if (r13.h() == true) goto L231;
        C1585C r145 = r8;
        C1585C r233 = r9;
    L124:
        Object r35 = r23.f6551b;     // Catch: Throwable -> L44
        monitor-enter(r35);     // Catch: Throwable -> L44
        r23.x();     // Catch: Throwable -> L129
        monitor-exit(r35);     // Catch: Throwable -> L44
        c0.m.k().m();     // Catch: Throwable -> L44
        r233.b();     // Catch: Throwable -> L44
        r145.b();     // Catch: Throwable -> L44
        r23.f6561n = null;     // Catch: Throwable -> L44
        goto L48
    L129:
        th = move-exception;
        throw th;     // Catch: Throwable -> L44
    L231:
        Object[] r011 = r13.f14997b;     // Catch: Throwable -> L103 Exception -> L114
        long[] r36 = r13.f14996a;     // Catch: Throwable -> L103 Exception -> L114
        int r47 = r36.length - 2;
        if (r47 < 0) goto L116;
        int r57 = 0;
    L92:
        long r65 = r36[r57];     // Catch: Throwable -> L103 Exception -> L114
        r145 = r8;
        r233 = r9;
        if (((((~r65) << 7) & r65) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L111;
        int r83 = 8 - ((~(r57 - r47)) >>> 31);
        int r93 = 0;
    L96:
        if (r93 >= r83) goto L108;
        if ((r65 & 255) >= 128) goto L107;
        ((C0495t) r011[(r57 << 3) + r93]).g();     // Catch: Throwable -> L103 Exception -> L105
    L105:
        e = e;
    L119:
        r23.F(e, null);     // Catch: Throwable -> L103
        C0492r0.c(r23, r10, r152, r12, r11, r13, r145, r233);     // Catch: Throwable -> L103
        r13.b();     // Catch: Throwable -> L44
        goto L48
    L107:
        r65 = r65 >> 8;
        r93 = r93 + 1;
        r011 = r011;
        goto L96
    L108:
        Object[] r24 = r011;
        if (r83 != 8) goto L117;
    L112:
        if (r57 == r47) goto L117;
        r57 = r57 + 1;
        r8 = r145;
        r9 = r233;
        r011 = r24;
    L117:
        r13.b();     // Catch: Throwable -> L44
        goto L124
    L111:
        r24 = r011;
        goto L112
    L116:
        r145 = r8;
        r233 = r9;
    L114:
        e = e;
        r145 = r8;
        r233 = r9;
    L103:
        th = move-exception;
        r13.b();     // Catch: Throwable -> L44
        throw th;     // Catch: Throwable -> L44
    L238:
        r13.i(r11);     // Catch: Throwable -> L67 Exception -> L80
        Object[] r012 = r11.f14997b;     // Catch: Throwable -> L67 Exception -> L80
        long[] r74 = r11.f14996a;     // Catch: Throwable -> L67 Exception -> L80
        int r58 = r74.length - 2;
        r152 = r43;
        if (r58 < 0) goto L78;
        int r146 = 0;
    L233:
        long r37 = r74[r146];     // Catch: Throwable -> L67 Exception -> L69
        long[] r234 = r74;
        if (((((~r37) << 7) & r37) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L75;
        int r66 = 8 - ((~(r146 - r58)) >>> 31);     // Catch: Throwable -> L67 Exception -> L69
        int r75 = 0;
    L61:
        if (r75 >= r66) goto L72;
        if ((r37 & 255) >= 128) goto L71;
        ((C0495t) r012[(r146 << 3) + r75]).f();     // Catch: Throwable -> L67 Exception -> L69
    L71:
        r37 = r37 >> 8;
        r75 = r75 + 1;
        r012 = r012;
        goto L61
    L72:
        Object[] r242 = r012;
        if (r66 != 8) goto L78;
    L76:
        if (r146 == r58) goto L78;
        r146 = r146 + 1;
        r74 = r234;
        r012 = r242;
        goto L233
    L75:
        r242 = r012;
    L69:
        e = e;
    L82:
        r23.F(e, null);     // Catch: Throwable -> L67
        C0492r0.c(r23, r10, r152, r12, r11, r13, r8, r9);     // Catch: Throwable -> L67
        r11.b();     // Catch: Throwable -> L44
        goto L48
    L78:
        r11.b();     // Catch: Throwable -> L44
    L80:
        e = e;
        r152 = r43;
    L67:
        th = move-exception;
        r11.b();     // Catch: Throwable -> L44
        throw th;     // Catch: Throwable -> L44
    L19:
        th = move-exception;
        throw th;     // Catch: Throwable -> L44
    L44:
        th = move-exception;
        Trace.endSection();
        throw th;
    }
}
