package A;

import D0.C0126h;
import D0.C0127i;
import D0.C0128j;
import D0.InterfaceC0129k;
import P.AbstractC0409h;
import S.C0464d;
import S.C0488p;
import S.InterfaceC0473h0;
import androidx.compose.foundation.layout.HorizontalAlignElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import d4.AbstractC0984a;
import e0.AbstractC0990a;
import e0.C0991b;
import e0.C1003n;
import e0.InterfaceC1006q;
import o5.C1514n;

/* loaded from: classes.dex */
public final class I extends kotlin.jvm.internal.m implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a0.a f36b;

    public /* synthetic */ I(a0.a r12, int r22, byte r32) {
        this.f35a = r22;
        this.f36b = r12;
        super(2);
    }

    @Override // B5.e
    public final Object invoke(Object r14, Object r15) {
        C1003n r02 = C1003n.f11167a;
        C1514n r52 = C1514n.f14137a;
        a0.a r6 = this.f36b;
        switch(this.f35a) {
            case 0: goto L80;
            case 1: goto L78;
            case 2: goto L61;
            case 3: goto L40;
            case 4: goto L38;
            case 5: goto L21;
            default: goto L4;
        };
    L4:
        C0488p r142 = (C0488p) r14;
        if ((((Number) r15).intValue() & 3) == 2) goto L7;
    L10:
        InterfaceC1006q r152 = androidx.compose.foundation.layout.b.k(AbstractC0028w.x(1.0f), 0, 0.0f, 0, 0.0f, 10);
        B0.F r03 = AbstractC0019m.e(C0991b.f11140a, false);
        int r12 = r142.f6496P;
        InterfaceC0473h0 r42 = r142.m();
        InterfaceC1006q r153 = AbstractC0990a.d(r142, r152);
        InterfaceC0129k.g.getClass();
        C0127i r7 = C0128j.f1283b;
        r142.W();
        if (r142.f6495O == false) goto L13;
        r142.l(r7);
    L14:
        C0464d.T(C0128j.f1287f, r142, r03);
        C0464d.T(C0128j.f1286e, r142, r42);
        C0126h r04 = C0128j.g;
        if (r142.f6495O == false) goto L17;
    L18:
        f5.f.w(r12, r142, r12, r04);
    L19:
        C0464d.T(C0128j.f1285d, r142, r153);
        r6.invoke(r142, 0);
        r142.p(true);
    L20:
        return r52;
    L17:
        if (kotlin.jvm.internal.l.c(r142.I(), Integer.valueOf(r12)) == true) goto L19;
    L13:
        r142.f0();
        goto L14
    L7:
        if (r142.z() == false) goto L10;
        r142.N();
        goto L20
    L21:
        C0488p r143 = (C0488p) r14;
        if ((((Number) r15).intValue() & 3) == 2) goto L24;
    L27:
        InterfaceC1006q r154 = androidx.compose.foundation.layout.c.j(r02, R.e.f6057b, R.e.f6056a);
        B0.F r05 = AbstractC0019m.e(C0991b.f11144e, false);
        int r13 = r143.f6496P;
        InterfaceC0473h0 r43 = r143.m();
        InterfaceC1006q r155 = AbstractC0990a.d(r143, r154);
        InterfaceC0129k.g.getClass();
        C0127i r72 = C0128j.f1283b;
        r143.W();
        if (r143.f6495O == false) goto L30;
        r143.l(r72);
    L31:
        C0464d.T(C0128j.f1287f, r143, r05);
        C0464d.T(C0128j.f1286e, r143, r43);
        C0126h r06 = C0128j.g;
        if (r143.f6495O == false) goto L34;
    L35:
        f5.f.w(r13, r143, r13, r06);
    L36:
        C0464d.T(C0128j.f1285d, r143, r155);
        r6.invoke(r143, 0);
        r143.p(true);
    L37:
        return r52;
    L34:
        if (kotlin.jvm.internal.l.c(r143.I(), Integer.valueOf(r13)) == true) goto L36;
    L30:
        r143.f0();
        goto L31
    L24:
        if (r143.z() == false) goto L27;
        r143.N();
        goto L37
    L38:
        ((Number) r15).intValue();
        int r156 = C0464d.W(439);
        float r07 = AbstractC0409h.f5132a;
        float r08 = AbstractC0409h.f5132a;
        AbstractC0409h.b(r6, (C0488p) r14, r156);
        return r52;
    L40:
        C0488p r144 = (C0488p) r14;
        if ((((Number) r15).intValue() & 3) != 2) goto L47;
        if (r144.z() == false) goto L47;
        r144.N();
    L58:
        return r52;
    L47:
        if (1.0f <= 0.0d) goto L60;
        InterfaceC1006q r157 = androidx.compose.foundation.layout.b.g(new LayoutWeightElement(AbstractC0984a.s(1.0f, Float.MAX_VALUE), false), AbstractC0409h.g).e(new HorizontalAlignElement(C0991b.f11152r));
        B0.F r09 = AbstractC0019m.e(C0991b.f11140a, false);
        int r16 = r144.f6496P;
        InterfaceC0473h0 r44 = r144.m();
        InterfaceC1006q r158 = AbstractC0990a.d(r144, r157);
        InterfaceC0129k.g.getClass();
        C0127i r73 = C0128j.f1283b;
        r144.W();
        if (r144.f6495O == false) goto L51;
        r144.l(r73);
    L52:
        C0464d.T(C0128j.f1287f, r144, r09);
        C0464d.T(C0128j.f1286e, r144, r44);
        C0126h r010 = C0128j.g;
        if (r144.f6495O == false) goto L55;
    L56:
        f5.f.w(r16, r144, r16, r010);
    L57:
        C0464d.T(C0128j.f1285d, r144, r158);
        r6.invoke(r144, 0);
        r144.p(true);
        goto L58
    L55:
        if (kotlin.jvm.internal.l.c(r144.I(), Integer.valueOf(r16)) == true) goto L57;
    L51:
        r144.f0();
        goto L52
    L60:
        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero");
    L61:
        C0488p r145 = (C0488p) r14;
        if ((((Number) r15).intValue() & 3) == 2) goto L64;
    L67:
        InterfaceC1006q r159 = androidx.compose.foundation.layout.b.g(r02, AbstractC0409h.f5137f).e(new HorizontalAlignElement(C0991b.f11152r));
        B0.F r011 = AbstractC0019m.e(C0991b.f11140a, false);
        int r17 = r145.f6496P;
        InterfaceC0473h0 r45 = r145.m();
        InterfaceC1006q r1510 = AbstractC0990a.d(r145, r159);
        InterfaceC0129k.g.getClass();
        C0127i r74 = C0128j.f1283b;
        r145.W();
        if (r145.f6495O == false) goto L70;
        r145.l(r74);
    L71:
        C0464d.T(C0128j.f1287f, r145, r011);
        C0464d.T(C0128j.f1286e, r145, r45);
        C0126h r012 = C0128j.g;
        if (r145.f6495O == false) goto L74;
    L75:
        f5.f.w(r17, r145, r17, r012);
    L76:
        C0464d.T(C0128j.f1285d, r145, r1510);
        r6.invoke(r145, 0);
        r145.p(true);
    L77:
        return r52;
    L74:
        if (kotlin.jvm.internal.l.c(r145.I(), Integer.valueOf(r17)) == true) goto L76;
    L70:
        r145.f0();
        goto L71
    L64:
        if (r145.z() == false) goto L67;
        r145.N();
        goto L77
    L78:
        ((Number) r15).intValue();
        I2.b.h(r6, (C0488p) r14, C0464d.W(7));
        return r52;
    L80:
        C0488p r146 = (C0488p) r14;
        if ((((Number) r15).intValue() & 3) == 2) goto L83;
    L86:
        r6.invoke(U.f76a, r146, 6);
    L87:
        return r52;
    L83:
        if (r146.z() == false) goto L86;
        r146.N();
        goto L87
    }

    public I(a0.a r12, int r22, int r32) {
        this.f35a = r32;
        switch(r32) {
            case 4: goto L6;
            default: goto L4;
        };
    L4:
        this.f36b = r12;
        super(2);
        return;
    L6:
        float r33 = AbstractC0409h.f5132a;
        float r34 = AbstractC0409h.f5132a;
        this.f36b = r12;
        super(2);
    }
}
