package G;

import M0.C0327f;

/* loaded from: classes.dex */
public final class A extends kotlin.jvm.internal.m implements B5.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ S0.v f2312a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f2313b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ S0.B f2314c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ K.O f2315d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ W f2316e;

    public A(S0.v r12, boolean r22, S0.B r32, K.O r42, W r52) {
        this.f2312a = r12;
        this.f2313b = r22;
        this.f2314c = r32;
        this.f2315d = r42;
        this.f2316e = r52;
        super(3);
    }

    @Override // B5.f
    public final Object invoke(Object r8, Object r9, Object r10) {
        int r82 = ((Number) r8).intValue();
        int r92 = ((Number) r9).intValue();
        boolean r102 = ((Boolean) r10).booleanValue();
        S0.v r02 = this.f2312a;
        if (r102 == true) goto L6;
        r82 = r02.a(r82);
    L6:
        if (r102 == true) goto L9;
        r92 = r02.a(r92);
    L9:
        boolean r12 = false;
        if (this.f2313b == false) goto L30;
        S0.B r03 = this.f2314c;
        int r22 = M0.I.f3713c;
        long r32 = r03.f6626b;
        if (r82 == ((int) (r32 >> 32))) goto L15;
    L17:
        int r23 = Math.min(r82, r92);
        K.O r33 = this.f2315d;
        M r42 = M.f2360a;
        if (r23 < 0) goto L28;
        int r24 = Math.max(r82, r92);
        C0327f r04 = r03.f6625a;
        if (r24 > r04.f3739a.length()) goto L28;
        if (r102 == true) goto L26;
        if (r82 == r92) goto L26;
        r33.f(true);
    L27:
        W r103 = this.f2316e;
        r103.f2398t.invoke(new S0.B(r04, I2.b.p(r82, r92), null));
        r12 = true;
    L26:
        r33.p(false);
        r33.n(r42);
    L28:
        r33.p(false);
        r33.n(r42);
        goto L30
    L15:
        if (r92 != ((int) (r32 & 4294967295L))) goto L17;
    L30:
        return Boolean.valueOf(r12);
    }
}
