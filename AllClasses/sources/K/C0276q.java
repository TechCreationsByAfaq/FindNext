package K;

import o5.InterfaceC1505e;

/* renamed from: K.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0276q extends kotlin.jvm.internal.m implements B5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0272m f3292a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f3293b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f3294c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ K f3295d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f3296e;

    public C0276q(C0272m r12, int r22, int r32, K r42, InterfaceC1505e r52) {
        this.f3292a = r12;
        this.f3293b = r22;
        this.f3294c = r32;
        this.f3295d = r42;
        this.f3296e = r52;
        super(0);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, o5.e] */
    @Override // B5.a
    public final Object invoke() {
        int r12 = ((Number) this.f3296e.getValue()).intValue();
        K r22 = this.f3295d;
        if (r22.i() != 1) goto L5;
        boolean r32 = true;
    L6:
        C0272m r52 = this.f3292a;
        M0.G r6 = (M0.G) r52.f3279e;
        int r7 = this.f3293b;
        long r8 = r6.k(r7);
        int r10 = M0.I.f3713c;
        int r102 = (int) (r8 >> 32);
        int r11 = r6.e(r102);
        int r122 = r6.f3703b.f3766f;
        if (r11 == r12) goto L12;
        if (r12 < r122) goto L11;
        r102 = r6.h(r122 - 1);
        goto L12
    L11:
        r102 = r6.h(r12);
    L12:
        int r82 = (int) (r8 & 4294967295L);
        if (r6.e(r82) == r12) goto L18;
        if (r12 < r122) goto L17;
        r82 = r6.d(r122 - 1, false);
        goto L18
    L17:
        r82 = r6.d(r12, false);
    L18:
        int r02 = this.f3294c;
        if (r102 == r02) goto L31;
        if (r82 != r02) goto L24;
        return r52.a(r102);
    L24:
        if ((r22.f3186b ^ r32) == false) goto L27;
        if (r7 <= r82) goto L30;
    L28:
        r102 = r82;
    L30:
        return r52.a(r102);
    L27:
        if (r7 < r102) goto L30;
    L31:
        return r52.a(r82);
    L5:
        r32 = false;
        goto L6
    }
}
