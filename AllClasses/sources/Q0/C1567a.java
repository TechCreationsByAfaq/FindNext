package q0;

import D0.H;
import Y0.h;
import Y0.j;
import f5.f;
import k0.C1246f;
import kotlin.jvm.internal.l;
import l0.C1279g;
import l0.C1284l;
import l0.M;

/* renamed from: q0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1567a extends AbstractC1568b {

    /* renamed from: e, reason: collision with root package name */
    public final C1279g f14938e;

    /* renamed from: f, reason: collision with root package name */
    public final long f14939f;
    public int g;

    /* renamed from: h, reason: collision with root package name */
    public final long f14940h;

    /* renamed from: i, reason: collision with root package name */
    public float f14941i;
    public C1284l j;

    public C1567a(C1279g r42, long r52) {
        this.f14938e = r42;
        this.f14939f = r52;
        this.g = 1;
        if (((int) 0) < 0) goto L17;
        if (((int) 0) < 0) goto L17;
        int r02 = (int) (r52 >> 32);
        if (r02 < 0) goto L17;
        int r12 = (int) (4294967295L & r52);
        if (r12 < 0) goto L17;
        if (r02 > r42.f13048a.getWidth()) goto L17;
        if (r12 > r42.f13048a.getHeight()) goto L17;
        this.f14940h = r52;
        this.f14941i = 1.0f;
        return;
    L17:
        throw new IllegalArgumentException("Failed requirement.");
    }

    @Override // q0.AbstractC1568b
    public final void a(float r12) {
        this.f14941i = r12;
    }

    @Override // q0.AbstractC1568b
    public final void b(C1284l r12) {
        this.j = r12;
    }

    @Override // q0.AbstractC1568b
    public final long d() {
        return I2.b.V(this.f14940h);
    }

    @Override // q0.AbstractC1568b
    public final void e(H r13) {
        long r6 = I2.b.g(Math.round(C1246f.d(r13.e())), Math.round(C1246f.b(r13.e())));
        float r8 = this.f14941i;
        C1284l r9 = this.j;
        int r10 = this.g;
        f.g(r13, this.f14938e, this.f14939f, r6, r8, r9, r10, 328);
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof C1567a) == true) goto L8;
        return false;
    L8:
        C1567a r82 = (C1567a) r8;
        C1279g r12 = r82.f14938e;
        if (l.c(this.f14938e, r12) == true) goto L12;
        return false;
    L12:
        if (h.a(0, 0) == true) goto L15;
        return false;
    L15:
        if (j.a(this.f14939f, r82.f14939f) == true) goto L18;
        return false;
    L18:
        if (M.q(this.g, r82.g) == true) goto L20;
        return false;
    L20:
        return true;
    }

    public final int hashCode() {
        int r12 = (int) 0;
        int r13 = (r12 + (this.f14938e.hashCode() * 31)) * 31;
        long r22 = this.f14939f;
        return ((((int) (r22 ^ (r22 >>> 32))) + r13) * 31) + this.g;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("BitmapPainter(image=");
        r02.append(this.f14938e);
        r02.append(", srcOffset=");
        r02.append(h.d(0));
        r02.append(", srcSize=");
        r02.append(j.d(this.f14939f));
        r02.append(", filterQuality=");
        int r12 = this.g;
        if (M.q(r12, 0) == false) goto L6;
        String r13 = "None";
    L15:
        r02.append(r13);
        r02.append(')');
        return r02.toString();
    L6:
        if (M.q(r12, 1) == false) goto L9;
        r13 = "Low";
        goto L15
    L9:
        if (M.q(r12, 2) == false) goto L12;
        r13 = "Medium";
        goto L15
    L12:
        if (M.q(r12, 3) == false) goto L14;
        r13 = "High";
        goto L15
    L14:
        r13 = "Unknown";
        goto L15
    }
}
