package W;

import S.C0464d;
import d4.AbstractC0984a;
import java.util.Arrays;
import java.util.ListIterator;
import kotlin.jvm.internal.l;
import p5.AbstractC1544j;
import s5.AbstractC1693g;

/* loaded from: classes.dex */
public final class e extends c {

    /* renamed from: a, reason: collision with root package name */
    public final Object[] f7145a;

    /* renamed from: b, reason: collision with root package name */
    public final Object[] f7146b;

    /* renamed from: c, reason: collision with root package name */
    public final int f7147c;

    /* renamed from: d, reason: collision with root package name */
    public final int f7148d;

    public e(Object[] r12, Object[] r22, int r32, int r42) {
        this.f7145a = r12;
        this.f7146b = r22;
        this.f7147c = r32;
        this.f7148d = r42;
        if (c() <= 32) goto L5;
        boolean r13 = true;
    L6:
        if (r13 == false) goto L9;
        int r14 = r22.length;
        return;
    L9:
        C0464d.U("Trie-based persistent vector should have at least 33 elements, got " + c());
        throw null;
    L5:
        r13 = false;
        goto L6
    }

    public static Object[] q(Object[] r52, int r6, int r7, Object r8, H0.a r9) {
        int r02 = AbstractC0984a.G(r7, r6);
        if (r6 != 0) goto L9;
        if (r02 != 0) goto L6;
        Object[] r62 = new Object[32];
    L7:
        AbstractC1544j.Y(r52, r02 + 1, r62, r02, 31);
        r9.f2760a = r52[31];
        r62[r02] = r8;
        return r62;
    L6:
        r62 = Arrays.copyOf(r52, 32);
        l.f(r62, "copyOf(this, newSize)");
        goto L7
    L9:
        Object[] r32 = Arrays.copyOf(r52, 32);
        l.f(r32, "copyOf(this, newSize)");
        int r63 = r6 - 5;
        Object r12 = r52[r02];
        l.e(r12, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        r32[r02] = q((Object[]) r12, r63, r7, r8, r9);
    L10:
        r02 = r02 + 1;
        if (r02 >= 32) goto L15;
        if (r32[r02] == null) goto L15;
        Object r72 = r52[r02];
        l.e(r72, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        r32[r02] = q((Object[]) r72, r63, 0, r9.f2760a, r9);
    L15:
        return r32;
    }

    public static Object[] s(Object[] r52, int r6, int r7, H0.a r8) {
        int r02 = AbstractC0984a.G(r7, r6);
        if (r6 != 5) goto L5;
        r8.f2760a = r52[r02];
        Object[] r62 = null;
    L6:
        if (r62 != null) goto L9;
        if (r02 != 0) goto L9;
        return null;
    L9:
        Object[] r53 = Arrays.copyOf(r52, 32);
        l.f(r53, "copyOf(this, newSize)");
        r53[r02] = r62;
        return r53;
    L5:
        Object r32 = r52[r02];
        l.e(r32, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        r62 = s((Object[]) r32, r6 - 5, r7, r8);
        goto L6
    }

    public static Object[] y(Object[] r32, int r42, int r52, Object r6) {
        int r02 = AbstractC0984a.G(r52, r42);
        Object[] r33 = Arrays.copyOf(r32, 32);
        l.f(r33, "copyOf(this, newSize)");
        if (r42 != 0) goto L5;
        r33[r02] = r6;
    L6:
        return r33;
    L5:
        Object r12 = r33[r02];
        l.e(r12, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        r33[r02] = y((Object[]) r12, r42 - 5, r52, r6);
        goto L6
    }

    @Override // p5.AbstractC1535a
    public final int c() {
        return this.f7147c;
    }

    @Override // W.c
    public final c e(int r42, Object r52) {
        int r02 = this.f7147c;
        AbstractC1693g.o(r42, r02);
        if (r42 == r02) goto L5;
        int r03 = x();
        Object[] r12 = this.f7145a;
        if (r42 >= r03) goto L9;
        H0.a r04 = new H0.a(null);
        Object[] r43 = q(r12, this.f7148d, r42, r52, r04);
        return r(r04.f2760a, r43, 0);
    L9:
        return r(r52, r12, r42 - r03);
    L5:
        return k(r52);
    }

    @Override // java.util.List
    public final Object get(int r42) {
        AbstractC1693g.n(r42, c());
        if (x() > r42) goto L5;
        Object[] r02 = this.f7146b;
    L9:
        return r02[r42 & 31];
    L5:
        r02 = this.f7145a;
        int r12 = this.f7148d;
    L6:
        if (r12 <= 0) goto L9;
        Object r03 = r02[AbstractC0984a.G(r42, r12)];
        l.e(r03, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        r02 = (Object[]) r03;
        r12 = r12 - 5;
        goto L6
    }

    @Override // W.c
    public final c k(Object r6) {
        int r02 = x();
        int r12 = this.f7147c;
        int r03 = r12 - r02;
        Object[] r32 = this.f7145a;
        Object[] r42 = this.f7146b;
        if (r03 >= 32) goto L6;
        Object[] r22 = Arrays.copyOf(r42, 32);
        l.f(r22, "copyOf(this, newSize)");
        r22[r03] = r6;
        return new e(r32, r22, r12 + 1, this.f7148d);
    L6:
        Object[] r04 = new Object[32];
        r04[0] = r6;
        return t(r32, r42, r04);
    }

    @Override // p5.AbstractC1538d, java.util.List
    public final ListIterator listIterator(int r8) {
        AbstractC1693g.o(r8, this.f7147c);
        int r6 = (this.f7148d / 5) + 1;
        return new g(this.f7145a, r8, this.f7146b, this.f7147c, r6);
    }

    @Override // W.c
    public final f m() {
        return new f(this, this.f7145a, this.f7146b, this.f7148d);
    }

    @Override // W.c
    public final c n(b r52) {
        f r02 = new f(this, this.f7145a, this.f7146b, this.f7148d);
        r02.G(r52);
        return r02.k();
    }

    @Override // W.c
    public final c o(int r7) {
        AbstractC1693g.n(r7, this.f7147c);
        int r02 = x();
        Object[] r12 = this.f7145a;
        int r22 = this.f7148d;
        if (r7 < r02) goto L7;
        return w(r12, r02, r22, r7 - r02);
    L7:
        return w(v(r12, r22, r7, new H0.a(this.f7146b[0])), r02, r22, 0);
    }

    @Override // W.c
    public final c p(int r6, Object r7) {
        int r02 = this.f7147c;
        AbstractC1693g.n(r6, r02);
        int r12 = x();
        Object[] r22 = this.f7145a;
        Object[] r32 = this.f7146b;
        int r42 = this.f7148d;
        if (r12 > r6) goto L7;
        Object[] r13 = Arrays.copyOf(r32, 32);
        l.f(r13, "copyOf(this, newSize)");
        r13[r6 & 31] = r7;
        return new e(r22, r13, r02, r42);
    L7:
        return new e(y(r22, r42, r6, r7), r32, r02, r42);
    }

    public final e r(Object r7, Object[] r8, int r9) {
        int r02 = x();
        int r12 = this.f7147c;
        int r03 = r12 - r02;
        Object[] r22 = this.f7146b;
        Object[] r42 = Arrays.copyOf(r22, 32);
        l.f(r42, "copyOf(this, newSize)");
        if (r03 >= 32) goto L6;
        AbstractC1544j.Y(r22, r9 + 1, r42, r9, r03);
        r42[r9] = r7;
        return new e(r8, r42, r12 + 1, this.f7148d);
    L6:
        Object r13 = r22[31];
        AbstractC1544j.Y(r22, r9 + 1, r42, r9, r03 - 1);
        r42[r9] = r7;
        Object[] r72 = new Object[32];
        r72[0] = r13;
        return t(r8, r42, r72);
    }

    public final e t(Object[] r6, Object[] r7, Object[] r8) {
        int r02 = this.f7147c;
        int r12 = r02 >> 5;
        int r32 = this.f7148d;
        if (r12 <= (1 << r32)) goto L7;
        Object[] r13 = new Object[32];
        r13[0] = r6;
        int r33 = r32 + 5;
        return new e(u(r33, r13, r7), r8, r02 + 1, r33);
    L7:
        return new e(u(r32, r6, r7), r8, r02 + 1, r32);
    }

    public final Object[] u(int r42, Object[] r52, Object[] r6) {
        int r02 = AbstractC0984a.G(c() - 1, r42);
        if (r52 == null) goto L5;
        Object[] r53 = Arrays.copyOf(r52, 32);
        l.f(r53, "copyOf(this, newSize)");
    L7:
        if (r42 != 5) goto L9;
        r53[r02] = r6;
    L10:
        return r53;
    L9:
        r53[r02] = u(r42 - 5, (Object[]) r53[r02], r6);
        goto L10
    L5:
        r53 = new Object[32];
        goto L7
    }

    public final Object[] v(Object[] r7, int r8, int r9, H0.a r10) {
        int r02 = AbstractC0984a.G(r9, r8);
        int r12 = 31;
        if (r8 != 0) goto L10;
        if (r02 != 0) goto L6;
        Object[] r82 = new Object[32];
    L7:
        AbstractC1544j.Y(r7, r02, r82, r02 + 1, 32);
        r82[31] = r10.f2760a;
        r10.f2760a = r7[r02];
        return r82;
    L6:
        r82 = Arrays.copyOf(r7, 32);
        l.f(r82, "copyOf(this, newSize)");
        goto L7
    L10:
        if (r7[31] != null) goto L12;
        r12 = AbstractC0984a.G(x() - 1, r8);
    L12:
        Object[] r72 = Arrays.copyOf(r7, 32);
        l.f(r72, "copyOf(this, newSize)");
        int r83 = r8 - 5;
        int r22 = r02 + 1;
        if (r22 > r12) goto L17;
    L14:
        Object r42 = r72[r12];
        l.e(r42, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        r72[r12] = v((Object[]) r42, r83, 0, r10);
        if (r12 == r22) goto L17;
        r12 = r12 - 1;
    L17:
        Object r13 = r72[r02];
        l.e(r13, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        r72[r02] = v((Object[]) r13, r83, r9, r10);
        return r72;
    }

    public final c w(Object[] r8, int r9, int r10, int r11) {
        int r02 = this.f7147c - r9;
        if (r02 != 1) goto L15;
        if (r10 == 0) goto L6;
        H0.a r112 = new H0.a(null);
        Object[] r82 = s(r8, r10, r9 - 1, r112);
        l.d(r82);
        Object r113 = r112.f2760a;
        l.e(r113, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] r114 = (Object[]) r113;
        if (r82[1] != null) goto L13;
        Object r83 = r82[0];
        l.e(r83, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        e r03 = new e((Object[]) r83, r114, r9, r10 - 5);
    L20:
        return r03;
    L13:
        r03 = new e(r82, r114, r9, r10);
        goto L20
    L6:
        if (r8.length != 33) goto L14;
        r8 = Arrays.copyOf(r8, 32);
        l.f(r8, "copyOf(this, newSize)");
    L14:
        return new i(r8);
    L15:
        Object[] r52 = this.f7146b;
        Object[] r42 = Arrays.copyOf(r52, 32);
        l.f(r42, "copyOf(this, newSize)");
        int r32 = r02 - 1;
        if (r11 >= r32) goto L18;
        AbstractC1544j.Y(r52, r11, r42, r11 + 1, r02);
    L18:
        r42[r32] = null;
        return new e(r8, r42, (r9 + r02) - 1, r10);
    }

    public final int x() {
        return (this.f7147c - 1) & (-32);
    }
}
