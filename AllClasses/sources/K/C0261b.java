package K;

import A.AbstractC0005b;
import A.l0;
import A.n0;
import D0.C0126h;
import D0.C0127i;
import D0.C0128j;
import D0.InterfaceC0129k;
import S.C0464d;
import S.C0480l;
import S.C0488p;
import S.InterfaceC0473h0;
import e0.AbstractC0990a;
import e0.C0991b;
import e0.C1003n;
import e0.InterfaceC1006q;
import o5.C1514n;

/* renamed from: K.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0261b extends kotlin.jvm.internal.m implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f3239a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f3240b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1006q f3241c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0271l f3242d;

    public C0261b(long r12, boolean r32, InterfaceC1006q r42, InterfaceC0271l r52) {
        this.f3239a = r12;
        this.f3240b = r32;
        this.f3241c = r42;
        this.f3242d = r52;
        super(2);
    }

    @Override // B5.e
    public final Object invoke(Object r14, Object r15) {
        C0488p r142 = (C0488p) r14;
        if ((((Number) r15).intValue() & 3) == 2) goto L5;
    L8:
        long r22 = this.f3239a;
        S.Q r02 = C0480l.f6456a;
        InterfaceC0271l r12 = this.f3242d;
        boolean r42 = this.f3240b;
        if (r22 == 9205357640488583168L) goto L28;
        r142.T(-837727128);
        if (r42 == false) goto L13;
        A.T r152 = AbstractC0005b.f102b;
    L14:
        float r8 = Float.intBitsToFloat((int) (r22 >> 32));
        float r9 = Float.intBitsToFloat((int) (r22 & 4294967295L));
        InterfaceC1006q r23 = androidx.compose.foundation.layout.c.h(this.f3241c, r8, r9, 0.0f, 0.0f, 12);
        n0 r153 = l0.b(r152, C0991b.f11149o, r142, 0);
        int r32 = r142.f6496P;
        InterfaceC0473h0 r6 = r142.m();
        InterfaceC1006q r24 = AbstractC0990a.d(r142, r23);
        InterfaceC0129k.g.getClass();
        C0127i r7 = C0128j.f1283b;
        r142.W();
        if (r142.f6495O == false) goto L17;
        r142.l(r7);
    L18:
        C0464d.T(C0128j.f1287f, r142, r153);
        C0464d.T(C0128j.f1286e, r142, r6);
        C0126h r154 = C0128j.g;
        if (r142.f6495O == false) goto L21;
    L22:
        f5.f.w(r32, r142, r32, r154);
    L23:
        C0464d.T(C0128j.f1285d, r142, r24);
        C1003n r155 = C1003n.f11167a;
        boolean r25 = r142.h(r12);
        Object r33 = r142.I();
        if (r25 == true) goto L26;
        if (r33 == r02) goto L26;
    L27:
        T3.A.j(r155, (B5.a) r33, r42, r142, 6);
        r142.p(true);
        r142.p(false);
    L34:
        return C1514n.f14137a;
    L26:
        r33 = new C0260a(r12, 0);
        r142.c0(r33);
        goto L27
    L21:
        if (kotlin.jvm.internal.l.c(r142.I(), Integer.valueOf(r32)) == true) goto L23;
    L17:
        r142.f0();
        goto L18
    L13:
        r152 = AbstractC0005b.f101a;
        goto L14
    L28:
        r142.T(-836867312);
        boolean r156 = r142.h(r12);
        Object r26 = r142.I();
        if (r156 == true) goto L31;
        if (r26 == r02) goto L31;
    L32:
        InterfaceC1006q r157 = this.f3241c;
        T3.A.j(r157, (B5.a) r26, r42, r142, 0);
        r142.p(false);
    L31:
        r26 = new C0260a(r12, 1);
        r142.c0(r26);
        goto L32
    L5:
        if (r142.z() == false) goto L8;
        r142.N();
        goto L34
    }
}
