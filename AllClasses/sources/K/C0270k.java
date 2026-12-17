package K;

import e0.InterfaceC0993d;

/* renamed from: K.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0270k implements c1.v {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC0993d f3272a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC0271l f3273b;

    /* renamed from: c, reason: collision with root package name */
    public long f3274c;

    public C0270k(InterfaceC0993d r12, InterfaceC0271l r22) {
        this.f3272a = r12;
        this.f3273b = r22;
        this.f3274c = 0;
    }

    @Override // c1.v
    public final long a(Y0.i r7, long r8, Y0.k r10, long r11) {
        long r82 = this.f3273b.a();
        if (I2.b.I(r82) == true) goto L6;
        r82 = this.f3274c;
    L6:
        this.f3274c = r82;
        long r102 = this.f3272a.a(r11, 0, r10);
        return Y0.h.c(Y0.h.c(D5.b.a(r7.f7355a, r7.f7356b), D5.b.K(r82)), r102);
    }
}
