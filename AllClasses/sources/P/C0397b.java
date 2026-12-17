package P;

import A.AbstractC0014h;
import A.AbstractC0019m;
import A.AbstractC0025t;
import A.C0027v;
import D0.C0126h;
import D0.C0127i;
import D0.C0128j;
import D0.InterfaceC0129k;
import S.C0464d;
import S.C0488p;
import S.InterfaceC0473h0;
import androidx.compose.foundation.layout.HorizontalAlignElement;
import e0.AbstractC0990a;
import e0.C0991b;
import e0.C1003n;
import e0.InterfaceC1006q;
import o5.C1514n;

/* renamed from: P.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0397b extends kotlin.jvm.internal.m implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a0.a f5028a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a0.a f5029b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f5030c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f5031d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f5032e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a0.a f5033f;

    public C0397b(a0.a r12, a0.a r22, long r32, long r52, long r7, long r9, a0.a r11) {
        this.f5028a = r12;
        this.f5029b = r22;
        this.f5030c = r52;
        this.f5031d = r7;
        this.f5032e = r9;
        this.f5033f = r11;
        super(2);
    }

    @Override // B5.e
    public final Object invoke(Object r17, Object r18) {
        int r12 = 2;
        int r22 = 3;
        byte r32 = 0;
        C0488p r10 = (C0488p) r17;
        if ((((Number) r18).intValue() & 3) == 2) goto L5;
    L8:
        InterfaceC1006q r42 = androidx.compose.foundation.layout.b.g(C1003n.f11167a, AbstractC0409h.f5136e);
        C0027v r52 = AbstractC0025t.a(AbstractC0014h.f133c, C0991b.f11152r, r10, 0);
        int r6 = r10.f6496P;
        InterfaceC0473h0 r7 = r10.m();
        InterfaceC1006q r43 = AbstractC0990a.d(r10, r42);
        InterfaceC0129k.g.getClass();
        C0127i r11 = C0128j.f1283b;
        r10.W();
        if (r10.f6495O == false) goto L11;
        r10.l(r11);
    L12:
        C0126h r122 = C0128j.f1287f;
        C0464d.T(r122, r10, r52);
        C0126h r13 = C0128j.f1286e;
        C0464d.T(r13, r10, r7);
        C0126h r14 = C0128j.g;
        if (r10.f6495O == false) goto L15;
    L16:
        f5.f.w(r6, r10, r6, r14);
    L17:
        C0126h r15 = C0128j.f1285d;
        C0464d.T(r15, r10, r43);
        r10.T(-1924971291);
        r10.p(false);
        r10.T(-1924961479);
        a0.a r44 = this.f5028a;
        if (r44 == null) goto L21;
        M0.J r62 = x1.a(R.b.f6039c, r10);
        a0.a r72 = a0.f.b(434448772, new A.I(r44, r12, r32), r10);
        Q.c.a(this.f5030c, r62, r72, r10, 384);
    L21:
        r10.p(false);
        r10.T(-1924936431);
        a0.a r16 = this.f5029b;
        if (r16 == null) goto L25;
        M0.J r63 = x1.a(R.b.f6041e, r10);
        a0.a r73 = a0.f.b(-796843771, new A.I(r16, r22, r32), r10);
        Q.c.a(this.f5031d, r63, r73, r10, 384);
    L25:
        r10.p(false);
        HorizontalAlignElement r23 = new HorizontalAlignElement(C0991b.f11154t);
        B0.F r19 = AbstractC0019m.e(C0991b.f11140a, false);
        int r33 = r10.f6496P;
        InterfaceC0473h0 r45 = r10.m();
        InterfaceC1006q r24 = AbstractC0990a.d(r10, r23);
        r10.W();
        if (r10.f6495O == false) goto L28;
        r10.l(r11);
    L29:
        C0464d.T(r122, r10, r19);
        C0464d.T(r13, r10, r45);
        if (r10.f6495O == false) goto L32;
    L33:
        f5.f.w(r33, r10, r33, r14);
    L34:
        C0464d.T(r15, r10, r24);
        int r110 = R.b.f6037a;
        M0.J r64 = x1.a(10, r10);
        a0.a r74 = this.f5033f;
        Q.c.a(this.f5032e, r64, r74, r10, 0);
        r10.p(true);
        r10.p(true);
    L36:
        return C1514n.f14137a;
    L32:
        if (kotlin.jvm.internal.l.c(r10.I(), Integer.valueOf(r33)) == true) goto L34;
    L28:
        r10.f0();
        goto L29
    L15:
        if (kotlin.jvm.internal.l.c(r10.I(), Integer.valueOf(r6)) == true) goto L17;
    L11:
        r10.f0();
        goto L12
    L5:
        if (r10.z() == false) goto L8;
        r10.N();
        goto L36
    }
}
