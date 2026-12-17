package r0;

import S.C0461b0;
import S.C0464d;
import S.C0467e0;
import S.Q;
import k0.C1246f;
import l0.C1278f;
import l0.C1284l;
import n0.C1387b;
import q0.AbstractC1568b;

/* renamed from: r0.I, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1621I extends AbstractC1568b {

    /* renamed from: e, reason: collision with root package name */
    public final C0467e0 f15122e;

    /* renamed from: f, reason: collision with root package name */
    public final C0467e0 f15123f;
    public final C1617E g;

    /* renamed from: h, reason: collision with root package name */
    public final C0461b0 f15124h;

    /* renamed from: i, reason: collision with root package name */
    public float f15125i;
    public C1284l j;

    /* renamed from: k, reason: collision with root package name */
    public int f15126k;

    public C1621I(C1625c r42) {
        C1246f r02 = new C1246f(0);
        Q r12 = Q.f6396f;
        this.f15122e = C0464d.M(r02, r12);
        this.f15123f = C0464d.M(Boolean.FALSE, r12);
        C1617E r03 = new C1617E(r42);
        r03.f15105f = new S0.E(this, 5);
        this.g = r03;
        this.f15124h = C0464d.L(0);
        this.f15125i = 1.0f;
        this.f15126k = -1;
    }

    @Override // q0.AbstractC1568b
    public final void a(float r12) {
        this.f15125i = r12;
    }

    @Override // q0.AbstractC1568b
    public final void b(C1284l r12) {
        this.j = r12;
    }

    @Override // q0.AbstractC1568b
    public final long d() {
        return ((C1246f) this.f15122e.getValue()).f12886a;
    }

    @Override // q0.AbstractC1568b
    public final void e(D0.H r11) {
        C1284l r02 = this.j;
        C1617E r12 = this.g;
        if (r02 != null) goto L6;
        r02 = (C1284l) r12.g.getValue();
    L6:
        if (((Boolean) this.f15123f.getValue()).booleanValue() == true) goto L8;
    L15:
        r12.e(r11, this.f15125i, r02);
    L16:
        this.f15126k = this.f15124h.f();
        return;
    L8:
        if (r11.getLayoutDirection() != Y0.k.f7361b) goto L15;
        C1387b r22 = r11.f1091a;
        long r32 = r22.M();
        C1278f r23 = r22.f13598b;
        long r52 = r23.z();
        r23.o().p();
        ((C.y) r23.f13045a).z(-1.0f, 1.0f, r32);     // Catch: Throwable -> L12
        r12.e(r11, this.f15125i, r02);     // Catch: Throwable -> L12
        f5.f.z(r23, r52);
    L12:
        th = move-exception;
        f5.f.z(r23, r52);
        throw th;
    }
}
