package G;

import E0.InterfaceC0183e1;
import S.C0467e0;
import j0.C1219h;
import k0.C1243c;
import o5.C1514n;

/* renamed from: G.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0252y extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2679a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f2680b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2681c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f2682d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f2683e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f2684f;

    public C0252y(W r22, j0.n r32, boolean r42, K.O r52, S0.v r6) {
        this.f2679a = 0;
        this.f2681c = r22;
        this.f2682d = r32;
        this.f2680b = r42;
        this.f2683e = r52;
        this.f2684f = r6;
        super(1);
    }

    @Override // B5.c
    public final Object invoke(Object r7) {
        switch(this.f2679a) {
            case 0: goto L26;
            default: goto L4;
        };
    L4:
        l0.O r72 = (l0.O) r7;
        u.N r02 = (u.N) this.f2681c;
        float r12 = 0.8f;
        u.c0 r22 = (u.c0) this.f2683e;
        float r32 = 1.0f;
        C0467e0 r03 = r02.f15635c;
        boolean r42 = this.f2680b;
        if (r42 == true) goto L8;
        float r52 = ((Number) r22.f15711m.getValue()).floatValue();
    L11:
        r72.d(r52);
        if (r42 == true) goto L15;
        r12 = ((Number) r22.f15711m.getValue()).floatValue();
    L17:
        r72.f(r12);
        if (r42 == true) goto L21;
        r32 = ((Number) ((u.c0) this.f2684f).f15711m.getValue()).floatValue();
    L24:
        r72.a(r32);
        r72.k(((l0.W) ((S.X) this.f2682d).getValue()).f13037a);
        return C1514n.f14137a;
    L21:
        if (((Boolean) r03.getValue()).booleanValue() == true) goto L24;
        r32 = 0.0f;
        goto L24
    L15:
        if (((Boolean) r03.getValue()).booleanValue() == false) goto L17;
        r12 = 1.0f;
        goto L17
    L8:
        if (((Boolean) r03.getValue()).booleanValue() == false) goto L10;
        r52 = 1.0f;
        goto L11
    L10:
        r52 = 0.8f;
        goto L11
    L26:
        long r04 = ((C1243c) r7).f12873a;
        W r73 = (W) this.f2681c;
        if (r73.b() == true) goto L29;
        ((j0.n) this.f2682d).a(C1219h.f12639e);
    L33:
        if (r73.b() == false) goto L45;
        if (this.f2680b == false) goto L45;
        if (r73.a() == M.f2361b) goto L43;
        y0 r23 = r73.d();
        if (r23 == null) goto L45;
        int r05 = ((S0.v) this.f2684f).a(r23.b(r04, true));
        r73.f2398t.invoke(S0.B.a((S0.B) r73.f2384d.f2902b, null, I2.b.p(r05, r05), 5));
        if (r73.f2381a.f2459a.f3739a.length() <= 0) goto L45;
        r73.f2389k.setValue(M.f2362c);
        goto L45
    L43:
        ((K.O) this.f2683e).e(new C1243c(r04));
    L45:
        return C1514n.f14137a;
    L29:
        InterfaceC0183e1 r24 = r73.f2383c;
        if (r24 == null) goto L33;
        ((E0.B0) r24).b();
        goto L33
    }

    public C0252y(boolean r22, u.N r32, S.X r42, u.c0 r52, u.c0 r6) {
        this.f2679a = 1;
        this.f2680b = r22;
        this.f2681c = r32;
        this.f2682d = r42;
        this.f2683e = r52;
        this.f2684f = r6;
        super(1);
    }
}
