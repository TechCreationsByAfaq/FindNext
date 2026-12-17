package l0;

import A.w0;
import D0.AbstractC0124f;
import E0.A0;
import E0.i1;
import android.view.MotionEvent;
import k0.C1243c;
import o5.C1514n;
import p5.AbstractC1544j;
import u.c0;
import u.d0;
import u.e0;
import u.f0;
import v.m0;
import v.x0;
import x.AbstractC1861L;
import x.C1881h;
import x.C1888k0;
import x.C1898p0;
import x.C1903s0;
import x.C1904t;
import x.EnumC1865P;
import x.S0;
import x0.C1927p;
import y0.C1954b;
import y0.C1955c;

/* renamed from: l0.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1286n extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13059a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f13060b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f13061c;

    public /* synthetic */ C1286n(int r12, Object r22, Object r32) {
        this.f13059a = r12;
        this.f13060b = r22;
        this.f13061c = r32;
        super(1);
    }

    @Override // B5.c
    public final Object invoke(Object r21) {
        int r22 = 2;
        float r32 = 0.0f;
        C1514n r52 = C1514n.f14137a;
        Object r6 = this.f13060b;
        Object r7 = this.f13061c;
        switch(this.f13059a) {
            case 0: goto L70;
            case 1: goto L68;
            case 2: goto L66;
            case 3: goto L64;
            case 4: goto L62;
            case 5: goto L60;
            case 6: goto L58;
            case 7: goto L56;
            case 8: goto L54;
            case 9: goto L36;
            case 10: goto L23;
            case 11: goto L21;
            default: goto L4;
        };
    L4:
        MotionEvent r12 = (MotionEvent) r21;
        x0.t r72 = (x0.t) r7;
        if (r12.getActionMasked() != 0) goto L15;
        b1.c r33 = r72.f16773a;
        if (r33 != null) goto L9;
        kotlin.jvm.internal.l.l("onTouchEvent");
        throw null;
    L9:
        if (((Boolean) r33.invoke(r12)).booleanValue() == true) goto L12;
        r22 = 3;
    L12:
        ((B.K) r6).f294b = r22;
    L18:
        return r52;
    L15:
        b1.c r23 = r72.f16773a;
        if (r23 == null) goto L19;
        r23.invoke(r12);
        goto L18
    L19:
        kotlin.jvm.internal.l.l("onTouchEvent");
        throw null;
    L21:
        ((Number) r21).longValue();
        S0 r62 = (S0) r6;
        float r13 = r62.f16499e;
        r62.f16499e = 0.0f;
        ((B5.c) r7).invoke(Float.valueOf(r13));
        return r52;
    L23:
        long r8 = ((x.r) r21).f16636a;
        if (((C1903s0) r7).f16645d != EnumC1865P.f16472b) goto L26;
        long r24 = C1243c.a(r8, 0.0f, 1);
    L27:
        C1903s0 r42 = ((C1898p0) r6).f16630a;
        r42.g = 1;
        m0 r63 = r42.f16643b;
        if (r63 != null) goto L30;
    L34:
        C1903s0.a(r42, r42.f16648h, r24, 1);
    L35:
        return r52;
    L30:
        if (r42.f16642a.c() == false) goto L32;
    L33:
        r63.a(r24, r42.g, r42.j);
        goto L35
    L32:
        if (r42.f16642a.a() == false) goto L34;
    L26:
        r24 = C1243c.a(r8, 0.0f, 2);
        goto L27
    L36:
        C1955c r64 = (C1955c) r6;
        x0.a(r64, (C1927p) r21);
        C1888k0 r73 = (C1888k0) r7;
        float r14 = ((i1) AbstractC0124f.i(r73, A0.f1715q)).a();
        long r15 = T3.A.k(r14, r14);
        if (Y0.o.b(r15) > 0.0f) goto L39;
    L52:
        D5.b.P("maximumVelocity should be a positive value. You specified=" + Y0.o.f(r15));
        throw null;
    L39:
        if (Y0.o.c(r15) <= 0.0f) goto L52;
        float r43 = Y0.o.b(r15);
        C1954b r82 = r64.f17042a;
        float r44 = r82.b(r43);
        float r16 = Y0.o.c(r15);
        C1954b r25 = r64.f17043b;
        long r9 = T3.A.k(r44, r25.b(r16));
        AbstractC1544j.e0(r82.f17037b);
        r82.f17038c = 0;
        AbstractC1544j.e0(r25.f17037b);
        r25.f17038c = 0;
        r64.f17044c = 0;
        N5.c r17 = r73.f16593y;
        if (r17 == null) goto L51;
        int r45 = AbstractC1861L.f16441a;
        if (Float.isNaN(Y0.o.b(r9)) == false) goto L45;
        float r46 = 0.0f;
    L47:
        if (Float.isNaN(Y0.o.c(r9)) == true) goto L50;
        r32 = Y0.o.c(r9);
    L50:
        r17.g(new C1904t(T3.A.k(r46, r32)));
        goto L51
    L45:
        r46 = Y0.o.b(r9);
    L51:
        return r52;
    L54:
        Throwable r18 = (Throwable) r21;
        ((U.d) ((C.y) r6).f877b).n((C1881h) r7);
        return r52;
    L56:
        Throwable r19 = (Throwable) r21;
        ((z.j) r6).b((z.i) r7);
        return r52;
    L58:
        D0.H r83 = (D0.H) r21;
        r83.a();
        f5.f.i(r83, (C1281i) r6, (U) r7, 0.0f, null, 60);
        return r52;
    L60:
        D0.H r142 = (D0.H) r21;
        r142.a();
        f5.f.i(r142, ((H) r6).f12993a, (U) r7, 0.0f, null, 60);
        return r52;
    L62:
        S.F r110 = (S.F) r21;
        f0 r65 = (f0) r6;
        c0 r74 = (c0) r7;
        r65.g.add(r74);
        return new w0(8, r65, r74);
    L64:
        S.F r26 = (S.F) r21;
        L5.E r27 = L5.E.f3536a;
        L5.F.x((Q5.c) r6, null, new d0((f0) r7, null), 1);
        return new e0();
    L66:
        S.F r111 = (S.F) r21;
        u.J r66 = (u.J) r6;
        u.G r75 = (u.G) r7;
        r66.f15624a.b(r75);
        r66.f15625b.setValue(Boolean.TRUE);
        return new w0(7, r66, r75);
    L68:
        B0.N.h((B0.N) r21, (B0.O) r6, ((T) r7).f13024C);
        return r52;
    L70:
        B0.N.h((B0.N) r21, (B0.O) r6, ((C1287o) r7).f13062s);
        return r52;
    }
}
