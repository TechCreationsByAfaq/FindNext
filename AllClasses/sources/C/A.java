package C;

import B.C0037f;
import B.C0039h;
import B.C0048q;
import S.C0481l0;
import S.C0488p;

/* loaded from: classes.dex */
public final class A {

    /* renamed from: a, reason: collision with root package name */
    public final C0102d f683a;

    /* renamed from: b, reason: collision with root package name */
    public final x f684b;

    /* renamed from: c, reason: collision with root package name */
    public final B.K f685c;

    public A(C0102d r12, x r22, B.K r32) {
        this.f683a = r12;
        this.f684b = r22;
        this.f685c = r32;
    }

    public final void a(int r9, Object r10, C0488p r11, int r12) {
        r11.U(-1201380429);
        if (r11.d(r9) == false) goto L5;
        int r02 = 4;
    L6:
        int r03 = r02 | r12;
        if (r11.h(r10) == false) goto L9;
        int r13 = 32;
    L10:
        int r04 = r03 | r13;
        if (r11.f(this) == false) goto L13;
        int r14 = 256;
    L14:
        int r05 = r04 | r14;
        if ((r05 & 147) == 146) goto L17;
    L20:
        D5.b.b(r10, r9, this.f683a.f745A, a0.f.b(1142237095, new z(this, r9), r11), r11, (((r05 >> 3) & 14) | 3072) | ((r05 << 3) & 112));
    L21:
        C0481l0 r112 = r11.s();
        if (r112 == null) goto L25;
        r112.f6460d = new C0048q(this, r9, r10, r12);
        return;
    L25:
        return;
    L17:
        if (r11.z() == false) goto L20;
        r11.N();
        goto L21
    L13:
        r14 = 128;
        goto L14
    L9:
        r13 = 16;
        goto L10
    L5:
        r02 = 2;
        goto L6
    }

    public final int b(Object r22) {
        r.w r02 = (r.w) this.f685c.f295c;
        int r23 = r02.c(r22);
        if (r23 >= 0) goto L7;
        return -1;
    L7:
        return r02.f15079c[r23];
    }

    public final int c() {
        x r02 = this.f684b;
        r02.getClass();
        return r02.f875a.f294b;
    }

    public final Object d(int r42) {
        B.K r02 = this.f685c;
        int r12 = r42 - r02.f294b;
        if (r12 < 0) goto L7;
        Object[] r03 = (Object[]) r02.f296d;
        kotlin.jvm.internal.l.g(r03, "<this>");
        if (r12 > (r03.length - 1)) goto L7;
        Object r04 = r03[r12];
    L8:
        if (r04 != null) goto L15;
        x r05 = this.f684b;
        r05.getClass();
        C0039h r06 = r05.f875a.e(r42);
        int r13 = r42 - r06.f341a;
        B5.c r07 = (B5.c) r06.f343c.f2902b;
        if (r07 == null) goto L14;
        Object r08 = r07.invoke(Integer.valueOf(r13));
        if (r08 == null) goto L14;
        return r08;
    L14:
        return new C0037f(r42);
    L15:
        return r04;
    L7:
        r04 = null;
        goto L8
    }

    public final boolean equals(Object r22) {
        if (this != r22) goto L6;
        return true;
    L6:
        if ((r22 instanceof A) == true) goto L9;
        return false;
    L9:
        x r23 = ((A) r22).f684b;
        return kotlin.jvm.internal.l.c(this.f684b, r23);
    }

    public final int hashCode() {
        return this.f684b.hashCode();
    }
}
