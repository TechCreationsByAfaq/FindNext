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
public final class h1 extends kotlin.jvm.internal.m implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1006q f5148a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l0.S f5149b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f5150c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f5151d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C1815v f5152e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z.j f5153f;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ boolean f5154l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ B5.a f5155m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ float f5156n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ a0.a f5157o;

    public h1(InterfaceC1006q r12, l0.S r22, long r32, float r52, C1815v r6, z.j r7, boolean r8, B5.a r9, float r10, a0.a r11) {
        this.f5148a = r12;
        this.f5149b = r22;
        this.f5150c = r32;
        this.f5151d = r52;
        this.f5152e = r6;
        this.f5153f = r7;
        this.f5154l = r8;
        this.f5155m = r9;
        this.f5156n = r10;
        this.f5157o = r11;
        super(2);
    }

    @Override // B5.e
    public final Object invoke(Object r18, Object r19) {
        C0488p r12 = (C0488p) r18;
        if ((((Number) r19).intValue() & 3) == 2) goto L5;
    L8:
        S.R0 r22 = AbstractC0396a0.f5022a;
        MinimumInteractiveModifier r23 = MinimumInteractiveModifier.f9036a;
        InterfaceC1006q r42 = this.f5148a.e(r23);
        long r6 = j1.d(this.f5150c, this.f5151d, r12);
        Object r24 = r12.k(E0.A0.f1706f);
        Y0.b r25 = (Y0.b) r24;
        float r9 = r25.t(this.f5156n);
        InterfaceC1006q r10 = j1.c(r42, this.f5149b, r6, this.f5152e, r9);
        v.V r122 = F0.a(false, 0.0f, r12, 0, 7);
        boolean r13 = this.f5154l;
        InterfaceC1006q r26 = androidx.compose.foundation.a.c(r10, this.f5153f, r122, r13, null, this.f5155m, 24);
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
        this.f5157o.invoke(r12, 0);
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
