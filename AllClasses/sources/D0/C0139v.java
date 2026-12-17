package D0;

import java.util.Arrays;

/* renamed from: D0.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0139v {

    /* renamed from: a, reason: collision with root package name */
    public int[] f1320a;

    /* renamed from: b, reason: collision with root package name */
    public int f1321b;

    public C0139v(int r12, boolean r22) {
        switch(r12) {
            case 2: goto L5;
            default: goto L3;
        };
    L3:
        this.f1320a = new int[10];
        return;
    L5:
        this.f1320a = new int[10];
    }

    public boolean a(int r32) {
        if (((1 << r32) & this.f1321b) != 0) goto L7;
        return false;
    L7:
        return true;
    }

    public int b() {
        int[] r02 = this.f1320a;
        int r12 = this.f1321b - 1;
        this.f1321b = r12;
        return r02[r12];
    }

    public void c(int r42) {
        int r02 = this.f1321b;
        int[] r12 = this.f1320a;
        if (r02 < r12.length) goto L5;
        int[] r03 = Arrays.copyOf(r12, r12.length * 2);
        kotlin.jvm.internal.l.f(r03, "copyOf(this, newSize)");
        this.f1320a = r03;
    L5:
        int[] r04 = this.f1320a;
        int r13 = this.f1321b;
        this.f1321b = r13 + 1;
        r04[r13] = r42;
    }

    public void d(int r52, int r6, int r7) {
        int r02 = this.f1321b;
        int r12 = r02 + 3;
        int[] r22 = this.f1320a;
        if (r12 < r22.length) goto L5;
        int[] r23 = Arrays.copyOf(r22, r22.length * 2);
        kotlin.jvm.internal.l.f(r23, "copyOf(this, newSize)");
        this.f1320a = r23;
    L5:
        int[] r24 = this.f1320a;
        r24[r02] = r52 + r7;
        r24[r02 + 1] = r6 + r7;
        r24[r02 + 2] = r7;
        this.f1321b = r12;
    }

    public void e(int r52, int r6, int r7, int r8) {
        int r02 = this.f1321b;
        int r12 = r02 + 4;
        int[] r22 = this.f1320a;
        if (r12 < r22.length) goto L5;
        int[] r23 = Arrays.copyOf(r22, r22.length * 2);
        kotlin.jvm.internal.l.f(r23, "copyOf(this, newSize)");
        this.f1320a = r23;
    L5:
        int[] r24 = this.f1320a;
        r24[r02] = r52;
        r24[r02 + 1] = r6;
        r24[r02 + 2] = r7;
        r24[r02 + 3] = r8;
        this.f1321b = r12;
    }

    public void f(int r6, int r7) {
        if (r6 >= r7) goto L18;
        int r02 = r6 - 3;
        int r12 = r6;
    L4:
        if (r12 >= r7) goto L12;
        int[] r22 = this.f1320a;
        int r32 = r22[r12];
        int r42 = r22[r7];
        if (r32 < r42) goto L10;
        if (r32 != r42) goto L11;
        if (r22[r12 + 1] <= r22[r7 + 1]) goto L10;
    L11:
        r12 = r12 + 3;
    L10:
        r02 = r02 + 3;
        h(r02, r12);
        goto L11
    L12:
        h(r02 + 3, r7);
        f(r6, r02);
        f(r02 + 6, r7);
        return;
    }

    public void g(int r42, int r52) {
        int[] r02 = this.f1320a;
        if (r42 < r02.length) goto L5;
        return;
    L5:
        this.f1321b = (1 << r42) | this.f1321b;
        r02[r42] = r52;
    }

    public void h(int r6, int r7) {
        int[] r02 = this.f1320a;
        int r12 = r02[r6];
        r02[r6] = r02[r7];
        r02[r7] = r12;
        int r13 = r6 + 1;
        int r22 = r7 + 1;
        int r32 = r02[r13];
        r02[r13] = r02[r22];
        r02[r22] = r32;
        int r62 = r6 + 2;
        int r72 = r7 + 2;
        int r14 = r02[r62];
        r02[r62] = r02[r72];
        r02[r72] = r14;
    }

    public C0139v(int r12) {
        this.f1320a = new int[r12];
    }
}
