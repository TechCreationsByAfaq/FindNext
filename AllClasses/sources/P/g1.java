package P;

import A.AbstractC0019m;
import D0.C0126h;
import D0.C0127i;
import D0.C0128j;
import D0.InterfaceC0129k;
import S.C0464d;
import S.C0488p;
import S.InterfaceC0473h0;
import androidx.compose.ui.input.pointer.SuspendPointerInputElement;
import e0.AbstractC0990a;
import e0.C0991b;
import e0.InterfaceC1006q;
import o5.C1514n;
import v.C1815v;
import x0.C1918g;

/* loaded from: classes.dex */
public final class g1 extends kotlin.jvm.internal.m implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1006q f5125a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l0.S f5126b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f5127c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f5128d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C1815v f5129e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f5130f;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ a0.a f5131l;

    public g1(InterfaceC1006q r12, l0.S r22, long r32, float r52, C1815v r6, float r7, a0.a r8) {
        this.f5125a = r12;
        this.f5126b = r22;
        this.f5127c = r32;
        this.f5128d = r52;
        this.f5129e = r6;
        this.f5130f = r7;
        this.f5131l = r8;
        super(2);
    }

    @Override // B5.e
    public final Object invoke(Object r11, Object r12) {
        C0488p r112 = (C0488p) r11;
        int r122 = ((Number) r12).intValue() & 3;
        C1514n r02 = C1514n.f14137a;
        if (r122 == 2) goto L5;
    L8:
        long r6 = j1.d(this.f5127c, this.f5128d, r112);
        Object r123 = r112.k(E0.A0.f1706f);
        Y0.b r124 = (Y0.b) r123;
        float r9 = r124.t(this.f5130f);
        C1815v r8 = this.f5129e;
        InterfaceC1006q r125 = K0.k.a(j1.c(this.f5125a, this.f5126b, r6, r8, r9), false, C0432t.f5425l);
        f1 r22 = new f1(2, null);
        C1918g r13 = x0.v.f16778a;
        InterfaceC1006q r126 = r125.e(new SuspendPointerInputElement(r02, null, r22, 6));
        B0.F r14 = AbstractC0019m.e(C0991b.f11140a, true);
        int r42 = r112.f6496P;
        InterfaceC0473h0 r52 = r112.m();
        InterfaceC1006q r127 = AbstractC0990a.d(r112, r126);
        InterfaceC0129k.g.getClass();
        C0127i r62 = C0128j.f1283b;
        r112.W();
        if (r112.f6495O == false) goto L11;
        r112.l(r62);
    L12:
        C0464d.T(C0128j.f1287f, r112, r14);
        C0464d.T(C0128j.f1286e, r112, r52);
        C0126h r15 = C0128j.g;
        if (r112.f6495O == false) goto L15;
    L16:
        f5.f.w(r42, r112, r42, r15);
    L17:
        C0464d.T(C0128j.f1285d, r112, r127);
        this.f5131l.invoke(r112, 0);
        r112.p(true);
    L18:
        return r02;
    L15:
        if (kotlin.jvm.internal.l.c(r112.I(), Integer.valueOf(r42)) == true) goto L17;
    L11:
        r112.f0();
        goto L12
    L5:
        if (r112.z() == false) goto L8;
        r112.N();
        goto L18
    }
}
