package K;

import o5.C1514n;

/* renamed from: K.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0264e extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0271l f3255a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f3256b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f3257c;

    public C0264e(InterfaceC0271l r12, boolean r22, boolean r32) {
        this.f3255a = r12;
        this.f3256b = r22;
        this.f3257c = r32;
        super(1);
    }

    @Override // B5.c
    public final Object invoke(Object r9) {
        K0.j r92 = (K0.j) r9;
        long r32 = this.f3255a.a();
        K0.u r02 = A.f3159c;
        if (this.f3256b == false) goto L6;
        G.L r12 = G.L.f2357b;
    L5:
        G.L r22 = r12;
        if (this.f3257c == false) goto L11;
        int r13 = 1;
    L10:
        int r52 = r13;
        r92.k(r02, new z(r22, r32, r52, I2.b.I(r32)));
        return C1514n.f14137a;
    L11:
        r13 = 3;
        goto L10
    L6:
        r12 = G.L.f2358c;
        goto L5
    }
}
