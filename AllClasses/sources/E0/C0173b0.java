package E0;

import A.AbstractC0014h;
import A.AbstractC0019m;
import A.AbstractC0025t;
import A.C0027v;
import A.C0029x;
import D0.C0126h;
import D0.C0127i;
import D0.C0128j;
import D0.InterfaceC0129k;
import P.AbstractC0406f0;
import P.AbstractC0428q0;
import S.C0464d;
import S.C0488p;
import S.InterfaceC0473h0;
import android.content.Context;
import androidx.lifecycle.InterfaceC0703t;
import e0.AbstractC0990a;
import e0.C0991b;
import e0.C1003n;
import e0.InterfaceC1006q;
import o5.C1514n;
import o5.InterfaceC1503c;
import s5.AbstractC1693g;
import x.C1898p0;
import x.C1903s0;

/* renamed from: E0.b0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0173b0 extends kotlin.jvm.internal.m implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2010a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2011b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2012c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f2013d;

    public /* synthetic */ C0173b0(Object r12, Object r22, Object r32, int r42) {
        this.f2010a = r42;
        this.f2013d = r12;
        this.f2011b = r22;
        this.f2012c = r32;
        super(2);
    }

    @Override // B5.e
    public final Object invoke(Object r18, Object r19) {
        C1514n r42 = C1514n.f14137a;
        Object r52 = this.f2012c;
        Object r6 = this.f2011b;
        Object r7 = this.f2013d;
        switch(this.f2010a) {
            case 0: goto L48;
            case 1: goto L46;
            case 2: goto L44;
            case 3: goto L42;
            case 4: goto L25;
            case 5: goto L23;
            case 6: goto L6;
            default: goto L4;
        };
    L4:
        float r12 = ((Number) r18).floatValue();
        ((Number) r19).floatValue();
        kotlin.jvm.internal.u r72 = (kotlin.jvm.internal.u) r7;
        C1903s0 r62 = (C1903s0) r6;
        long r13 = r62.g(r62.c(r12 - r72.f12978a));
        C1903s0 r53 = ((C1898p0) r52).f16630a;
        r72.f12978a += r62.c(r62.f(C1903s0.a(r53, r53.f16648h, r13, 1)));
        return r42;
    L6:
        C0488p r8 = (C0488p) r18;
        if ((((Number) r19).intValue() & 3) == 2) goto L9;
    L12:
        InterfaceC1006q r22 = androidx.compose.ui.layout.a.c(C1003n.f11167a, "Container");
        C0213t r15 = new C0213t(0, 1, S.X.class, (S.X) r7, "value", "getValue()Ljava/lang/Object;");
        float r9 = AbstractC0428q0.f5369a;
        InterfaceC1006q r23 = androidx.compose.ui.draw.a.c(r22, new A.x0(17, r15, (A.h0) r6));
        B0.F r63 = AbstractC0019m.e(C0991b.f11140a, true);
        int r73 = r8.f6496P;
        InterfaceC0473h0 r92 = r8.m();
        InterfaceC1006q r24 = AbstractC0990a.d(r8, r23);
        InterfaceC0129k.g.getClass();
        C0127i r10 = C0128j.f1283b;
        r8.W();
        if (r8.f6495O == false) goto L15;
        r8.l(r10);
    L16:
        C0464d.T(C0128j.f1287f, r8, r63);
        C0464d.T(C0128j.f1286e, r8, r92);
        C0126h r64 = C0128j.g;
        if (r8.f6495O == false) goto L19;
    L20:
        f5.f.w(r73, r8, r73, r64);
    L21:
        C0464d.T(C0128j.f1285d, r8, r24);
        ((a0.a) r52).invoke(r8, 0);
        r8.p(true);
    L22:
        return r42;
    L19:
        if (kotlin.jvm.internal.l.c(r8.I(), Integer.valueOf(r73)) == true) goto L21;
    L15:
        r8.f0();
        goto L16
    L9:
        if (r8.z() == false) goto L12;
        r8.N();
        goto L22
    L23:
        ((Number) r19).intValue();
        P.W0 r74 = (P.W0) r7;
        InterfaceC1006q r65 = (InterfaceC1006q) r6;
        P.E0.h(r74, r65, (a0.a) r52, (C0488p) r18, C0464d.W(7));
        return r42;
    L25:
        C0488p r82 = (C0488p) r18;
        if ((((Number) r19).intValue() & 3) == 2) goto L28;
    L31:
        InterfaceC1006q r25 = w3.b.e(androidx.compose.foundation.layout.b.l(androidx.compose.foundation.layout.b.j((C1003n) r7, 0.0f, AbstractC0406f0.f5116d, 1)), (v.w0) r6);
        C0027v r14 = AbstractC0025t.a(AbstractC0014h.f133c, C0991b.f11152r, r82, 0);
        int r66 = r82.f6496P;
        InterfaceC0473h0 r75 = r82.m();
        InterfaceC1006q r26 = AbstractC0990a.d(r82, r25);
        InterfaceC0129k.g.getClass();
        C0127i r93 = C0128j.f1283b;
        r82.W();
        if (r82.f6495O == false) goto L34;
        r82.l(r93);
    L35:
        C0464d.T(C0128j.f1287f, r82, r14);
        C0464d.T(C0128j.f1286e, r82, r75);
        C0126h r16 = C0128j.g;
        if (r82.f6495O == false) goto L38;
    L39:
        f5.f.w(r66, r82, r66, r16);
    L40:
        C0464d.T(C0128j.f1285d, r82, r26);
        ((a0.a) r52).invoke(C0029x.f217a, r82, 6);
        r82.p(true);
    L41:
        return r42;
    L38:
        if (kotlin.jvm.internal.l.c(r82.I(), Integer.valueOf(r66)) == true) goto L40;
    L34:
        r82.f0();
        goto L35
    L28:
        if (r82.z() == false) goto L31;
        r82.N();
        goto L41
    L42:
        ((Number) r19).intValue();
        Context r76 = (Context) r7;
        InterfaceC0703t r67 = (InterfaceC0703t) r6;
        AbstractC1693g.f(r76, r67, (B5.c) r52, (C0488p) r18, C0464d.W(1));
        return r42;
    L44:
        ((Number) r19).intValue();
        InterfaceC1006q r77 = (InterfaceC1006q) r7;
        G.T.d(r77, (K.O) r6, (a0.a) r52, (C0488p) r18, C0464d.W(385));
        return r42;
    L46:
        ((Number) r19).intValue();
        A0.a((D0.j0) r7, (C0205o0) r6, (a0.a) r52, (C0488p) r18, C0464d.W(1));
        return r42;
    L48:
        C0488p r32 = (C0488p) r18;
        if ((((Number) r19).intValue() & 3) == 2) goto L51;
    L54:
        A0.a((B) r7, (C0205o0) r6, (a0.a) r52, r32, 0);
    L55:
        return r42;
    L51:
        if (r32.z() == false) goto L54;
        r32.N();
        goto L55
    }

    public /* synthetic */ C0173b0(Object r12, Object r22, InterfaceC1503c r32, int r42, int r52) {
        this.f2010a = r52;
        this.f2013d = r12;
        this.f2011b = r22;
        this.f2012c = r32;
        super(2);
    }
}
