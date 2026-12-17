package P;

import A.AbstractC0019m;
import D0.C0126h;
import D0.C0127i;
import D0.C0128j;
import D0.InterfaceC0129k;
import S.C0464d;
import S.C0488p;
import S.InterfaceC0473h0;
import androidx.compose.material3.MinimumInteractiveModifier;
import e0.AbstractC0990a;
import e0.C0991b;
import e0.InterfaceC1006q;
import o5.C1514n;
import v.C1815v;

/* loaded from: classes.dex */
public final class i1 extends kotlin.jvm.internal.m implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1006q f5183a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l0.S f5184b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f5185c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f5186d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C1815v f5187e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f5188f;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ z.j f5189l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f5190m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ B5.a f5191n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ float f5192o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ a0.a f5193p;

    public i1(InterfaceC1006q r12, l0.S r22, long r32, float r52, C1815v r6, boolean r7, z.j r8, boolean r9, B5.a r10, float r11, a0.a r122) {
        this.f5183a = r12;
        this.f5184b = r22;
        this.f5185c = r32;
        this.f5186d = r52;
        this.f5187e = r6;
        this.f5188f = r7;
        this.f5189l = r8;
        this.f5190m = r9;
        this.f5191n = r10;
        this.f5192o = r11;
        this.f5193p = r122;
        super(2);
    }

    @Override // B5.e
    public final Object invoke(Object r18, Object r19) {
        C0488p r12 = (C0488p) r18;
        if ((((Number) r19).intValue() & 3) == 2) goto L5;
    L8:
        S.R0 r22 = AbstractC0396a0.f5022a;
        MinimumInteractiveModifier r23 = MinimumInteractiveModifier.f9036a;
        InterfaceC1006q r42 = this.f5183a.e(r23);
        long r6 = j1.d(this.f5185c, this.f5186d, r12);
        Object r24 = r12.k(E0.A0.f1706f);
        Y0.b r25 = (Y0.b) r24;
        float r9 = r25.t(this.f5192o);
        InterfaceC1006q r10 = j1.c(r42, this.f5184b, r6, this.f5187e, r9);
        v.V r13 = F0.a(false, 0.0f, r12, 0, 7);
        z.j r122 = this.f5189l;
        boolean r14 = this.f5190m;
        InterfaceC1006q r26 = androidx.compose.foundation.selection.c.a(r10, this.f5188f, r122, r13, r14, null, this.f5191n);
        B0.F r32 = AbstractC0019m.e(C0991b.f11140a, true);
        int r62 = r12.f6496P;
        InterfaceC0473h0 r7 = r12.m();
        InterfaceC1006q r27 = AbstractC0990a.d(r12, r26);
        InterfaceC0129k.g.getClass();
        C0127i r8 = C0128j.f1283b;
        r12.W();
        if (r12.f6495O == false) goto L11;
        r12.l(r8);
    L12:
        C0464d.T(C0128j.f1287f, r12, r32);
        C0464d.T(C0128j.f1286e, r12, r7);
        C0126h r33 = C0128j.g;
        if (r12.f6495O == false) goto L15;
    L16:
        f5.f.w(r62, r12, r62, r33);
    L17:
        C0464d.T(C0128j.f1285d, r12, r27);
        this.f5193p.invoke(r12, 0);
        r12.p(true);
    L19:
        return C1514n.f14137a;
    L15:
        if (kotlin.jvm.internal.l.c(r12.I(), Integer.valueOf(r62)) == true) goto L17;
    L11:
        r12.f0();
        goto L12
    L5:
        if (r12.z() == false) goto L8;
        r12.N();
        goto L19
    }
}
