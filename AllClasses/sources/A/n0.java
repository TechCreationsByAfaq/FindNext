package A;

import B0.InterfaceC0063m;
import e0.C0997h;
import java.util.List;
import p5.C1554t;

/* loaded from: classes.dex */
public final class n0 implements B0.F, j0 {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC0009d f172a;

    /* renamed from: b, reason: collision with root package name */
    public final C0997h f173b;

    public n0(InterfaceC0009d r12, C0997h r22) {
        this.f172a = r12;
        this.f173b = r22;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // A.j0
    public final B0.G a(B0.O[] r7, B0.H r8, int[] r9, int r10, int r11, int[] r12, int r13, int r14, int r15) {
        m0 r122 = new m0(r7, this, r11, r9, 0);
        return r8.i(r10, r11, C1554t.f14915a, r122);
    }

    @Override // A.j0
    public final int b(B0.O r12) {
        return r12.f423a;
    }

    @Override // B0.F
    public final int c(InterfaceC0063m r10, List r11, int r12) {
        int r102 = r10.G(this.f172a.a());
        int r13 = 0;
        if (r11.isEmpty() == true) goto L20;
        int r02 = r11.size();
        int r32 = 0;
        int r42 = 0;
        float r52 = 0.0f;
    L6:
        if (r13 >= r02) goto L15;
        B0.E r6 = (B0.E) r11.get(r13);
        float r7 = AbstractC0005b.g(AbstractC0005b.f(r6));
        int r62 = r6.T(r12);
        if (r7 != 0.0f) goto L11;
        r42 = r42 + r62;
    L13:
        r13 = r13 + 1;
        goto L6
    L11:
        if (r7 <= 0.0f) goto L13;
        r52 = r52 + r7;
        r32 = Math.max(r32, Math.round(r62 / r7));
        goto L13
    L15:
        return ((r11.size() - 1) * r102) + (Math.round(r32 * r52) + r42);
    L20:
        return 0;
    }

    @Override // B0.F
    public final int d(InterfaceC0063m r11, List r12, int r13) {
        int r112 = r11.G(this.f172a.a());
        int r14 = 0;
        if (r12.isEmpty() == true) goto L42;
        int r113 = Math.min((r12.size() - 1) * r112, r13);
        int r02 = r12.size();
        int r32 = 0;
        int r52 = 0;
        float r42 = 0.0f;
    L7:
        if (r32 >= r02) goto L19;
        B0.E r7 = (B0.E) r12.get(r32);
        float r8 = AbstractC0005b.g(AbstractC0005b.f(r7));
        if (r8 != 0.0f) goto L15;
        if (r13 != Integer.MAX_VALUE) goto L12;
        int r82 = Integer.MAX_VALUE;
    L13:
        int r6 = Math.min(r7.T(com.google.android.gms.common.api.f.API_PRIORITY_OTHER), r82);
        r113 = r113 + r6;
        r52 = Math.max(r52, r7.U(r6));
    L17:
        r32 = r32 + 1;
        goto L7
    L12:
        r82 = r13 - r113;
        goto L13
    L15:
        if (r8 <= 0.0f) goto L17;
        r42 = r42 + r8;
        goto L17
    L19:
        if (r42 != 0.0f) goto L21;
        int r114 = 0;
    L24:
        int r132 = r12.size();
    L25:
        if (r14 >= r132) goto L34;
        B0.E r03 = (B0.E) r12.get(r14);
        float r33 = AbstractC0005b.g(AbstractC0005b.f(r03));
        if (r33 <= 0.0f) goto L32;
        if (r114 == Integer.MAX_VALUE) goto L30;
        int r34 = Math.round(r114 * r33);
    L31:
        r52 = Math.max(r52, r03.U(r34));
        goto L32
    L30:
        r34 = Integer.MAX_VALUE;
    L32:
        r14 = r14 + 1;
        goto L25
    L34:
        return r52;
    L21:
        if (r13 != Integer.MAX_VALUE) goto L23;
        r114 = Integer.MAX_VALUE;
        goto L24
    L23:
        r114 = Math.round(Math.max(r13 - r113, 0) / r42);
        goto L24
    L42:
        return 0;
    }

    @Override // B0.F
    public final int e(InterfaceC0063m r10, List r11, int r12) {
        int r102 = r10.G(this.f172a.a());
        int r13 = 0;
        if (r11.isEmpty() == true) goto L20;
        int r02 = r11.size();
        int r32 = 0;
        int r42 = 0;
        float r52 = 0.0f;
    L6:
        if (r13 >= r02) goto L15;
        B0.E r6 = (B0.E) r11.get(r13);
        float r7 = AbstractC0005b.g(AbstractC0005b.f(r6));
        int r62 = r6.R(r12);
        if (r7 != 0.0f) goto L11;
        r42 = r42 + r62;
    L13:
        r13 = r13 + 1;
        goto L6
    L11:
        if (r7 <= 0.0f) goto L13;
        r52 = r52 + r7;
        r32 = Math.max(r32, Math.round(r62 / r7));
        goto L13
    L15:
        return ((r11.size() - 1) * r102) + (Math.round(r32 * r52) + r42);
    L20:
        return 0;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof n0) == true) goto L8;
        return false;
    L8:
        n0 r53 = (n0) r52;
        InterfaceC0009d r12 = r53.f172a;
        if (kotlin.jvm.internal.l.c(this.f172a, r12) == true) goto L12;
        return false;
    L12:
        if (kotlin.jvm.internal.l.c(this.f173b, r53.f173b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    @Override // A.j0
    public final int f(B0.O r12) {
        return r12.f424b;
    }

    @Override // A.j0
    public final long g(int r12, int r22, int r32, boolean r42) {
        return l0.a(r12, r22, r32, r42);
    }

    @Override // A.j0
    public final void h(int r7, B0.H r8, int[] r9, int[] r10) {
        Y0.k r42 = r8.getLayoutDirection();
        this.f172a.b(r8, r7, r9, r42, r10);
    }

    public final int hashCode() {
        int r02 = this.f172a.hashCode() * 31;
        return Float.floatToIntBits(this.f173b.f11159a) + r02;
    }

    @Override // B0.F
    public final B0.G i(B0.H r11, List r12, long r13) {
        return AbstractC0005b.i(this, Y0.a.j(r13), Y0.a.i(r13), Y0.a.h(r13), Y0.a.g(r13), r11.G(this.f172a.a()), r11, r12, new B0.O[r12.size()], r12.size());
    }

    @Override // B0.F
    public final int j(InterfaceC0063m r11, List r12, int r13) {
        int r112 = r11.G(this.f172a.a());
        int r14 = 0;
        if (r12.isEmpty() == true) goto L42;
        int r113 = Math.min((r12.size() - 1) * r112, r13);
        int r02 = r12.size();
        int r32 = 0;
        int r52 = 0;
        float r42 = 0.0f;
    L7:
        if (r32 >= r02) goto L19;
        B0.E r7 = (B0.E) r12.get(r32);
        float r8 = AbstractC0005b.g(AbstractC0005b.f(r7));
        if (r8 != 0.0f) goto L15;
        if (r13 != Integer.MAX_VALUE) goto L12;
        int r82 = Integer.MAX_VALUE;
    L13:
        int r6 = Math.min(r7.T(com.google.android.gms.common.api.f.API_PRIORITY_OTHER), r82);
        r113 = r113 + r6;
        r52 = Math.max(r52, r7.c(r6));
    L17:
        r32 = r32 + 1;
        goto L7
    L12:
        r82 = r13 - r113;
        goto L13
    L15:
        if (r8 <= 0.0f) goto L17;
        r42 = r42 + r8;
        goto L17
    L19:
        if (r42 != 0.0f) goto L21;
        int r114 = 0;
    L24:
        int r132 = r12.size();
    L25:
        if (r14 >= r132) goto L34;
        B0.E r03 = (B0.E) r12.get(r14);
        float r33 = AbstractC0005b.g(AbstractC0005b.f(r03));
        if (r33 <= 0.0f) goto L32;
        if (r114 == Integer.MAX_VALUE) goto L30;
        int r34 = Math.round(r114 * r33);
    L31:
        r52 = Math.max(r52, r03.c(r34));
        goto L32
    L30:
        r34 = Integer.MAX_VALUE;
    L32:
        r14 = r14 + 1;
        goto L25
    L34:
        return r52;
    L21:
        if (r13 != Integer.MAX_VALUE) goto L23;
        r114 = Integer.MAX_VALUE;
        goto L24
    L23:
        r114 = Math.round(Math.max(r13 - r113, 0) / r42);
        goto L24
    L42:
        return 0;
    }

    public final String toString() {
        return "RowMeasurePolicy(horizontalArrangement=" + this.f172a + ", verticalAlignment=" + this.f173b + ')';
    }
}
