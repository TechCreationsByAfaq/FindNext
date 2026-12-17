package u;

import B3.C0092q;
import d4.AbstractC0984a;

/* renamed from: u.E, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1746E implements InterfaceC1744C {

    /* renamed from: a, reason: collision with root package name */
    public final int f15602a;

    /* renamed from: b, reason: collision with root package name */
    public final int f15603b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC1772z f15604c;

    /* renamed from: d, reason: collision with root package name */
    public final long f15605d;

    /* renamed from: e, reason: collision with root package name */
    public final long f15606e;

    public C1746E(int r52, int r6, InterfaceC1772z r7) {
        this.f15602a = r52;
        this.f15603b = r6;
        this.f15604c = r7;
        this.f15605d = r52 * 1000000;
        this.f15606e = r6 * 1000000;
    }

    @Override // u.InterfaceC1759l
    public final o0 a(m0 r12) {
        return new C0092q(this);
    }

    @Override // u.InterfaceC1744C
    public final float b(long r9, float r11, float r12, float r13) {
        long r92 = AbstractC0984a.x(r9 - this.f15606e, 0, this.f15605d);
        float r02 = 1.0f;
        if (this.f15602a != 0) goto L5;
        float r93 = 1.0f;
    L7:
        if (r93 >= 0.0f) goto L10;
        r93 = 0.0f;
    L10:
        if (r93 > 1.0f) goto L13;
        r02 = r93;
    L13:
        float r94 = this.f15604c.b(r02);
        m0 r10 = n0.f15798a;
        return (r12 * r94) + ((1 - r94) * r11);
    L5:
        r93 = r92 / this.f15605d;
        goto L7
    }

    @Override // u.InterfaceC1744C
    public final float c(long r14, float r16, float r17, float r18) {
        long r7 = AbstractC0984a.x(r14 - this.f15606e, 0, this.f15605d);
        if (r7 >= 0) goto L6;
        return 0.0f;
    L6:
        if (r7 != 0) goto L8;
        return r18;
    L8:
        float r9 = b(r7 - 1000000, r16, r17, r18);
        return (b(r7, r16, r17, r18) - r9) * 1000.0f;
    }

    @Override // u.InterfaceC1744C
    public final long d(float r32, float r42, float r52) {
        return (this.f15603b + this.f15602a) * 1000000;
    }

    @Override // u.InterfaceC1744C
    public final float e(float r7, float r8, float r9) {
        return c(d(r7, r8, r9), r7, r8, r9);
    }
}
