package r;

import d4.AbstractC0984a;
import java.util.Arrays;
import p5.AbstractC1544j;

/* renamed from: r.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1608q {

    /* renamed from: a, reason: collision with root package name */
    public int[] f15047a;

    /* renamed from: b, reason: collision with root package name */
    public int f15048b;

    public C1608q(int r12) {
        if (r12 != 0) goto L5;
        int[] r13 = AbstractC1602k.f15032a;
    L6:
        this.f15047a = r13;
        return;
    L5:
        r13 = new int[r12];
        goto L6
    }

    public final void a(int r32) {
        b(this.f15048b + 1);
        int[] r02 = this.f15047a;
        int r12 = this.f15048b;
        r02[r12] = r32;
        this.f15048b = r12 + 1;
    }

    public final void b(int r32) {
        int[] r02 = this.f15047a;
        if (r02.length >= r32) goto L6;
        int[] r33 = Arrays.copyOf(r02, Math.max(r32, (r02.length * 3) / 2));
        kotlin.jvm.internal.l.f(r33, "copyOf(this, newSize)");
        this.f15047a = r33;
        return;
    }

    public final int c(int r42) {
        if (r42 >= 0) goto L4;
    L7:
        StringBuilder r43 = f5.f.u("Index ", r42, " must be in 0..");
        r43.append(this.f15048b - 1);
        throw new IndexOutOfBoundsException(r43.toString());
    L4:
        if (r42 >= this.f15048b) goto L7;
        return this.f15047a[r42];
    }

    public final int d(int r52) {
        if (r52 < 0) goto L10;
        int r02 = this.f15048b;
        if (r52 >= r02) goto L10;
        int[] r12 = this.f15047a;
        int r22 = r12[r52];
        if (r52 == (r02 - 1)) goto L8;
        AbstractC1544j.V(r52, r52 + 1, r02, r12, r12);
    L8:
        this.f15048b--;
        return r22;
    L10:
        StringBuilder r53 = f5.f.u("Index ", r52, " must be in 0..");
        r53.append(this.f15048b - 1);
        throw new IndexOutOfBoundsException(r53.toString());
    }

    public final void e(int r32, int r42) {
        if (r32 >= 0) goto L4;
    L7:
        StringBuilder r33 = f5.f.u("set index ", r32, " must be between 0 .. ");
        r33.append(this.f15048b - 1);
        throw new IndexOutOfBoundsException(r33.toString());
    L4:
        if (r32 >= this.f15048b) goto L7;
        int[] r02 = this.f15047a;
        int r12 = r02[r32];
        r02[r32] = r42;
    }

    public final boolean equals(Object r7) {
        if ((r7 instanceof C1608q) == false) goto L16;
        C1608q r72 = (C1608q) r7;
        int r02 = r72.f15048b;
        int r22 = this.f15048b;
        if (r02 != r22) goto L16;
        int[] r03 = this.f15047a;
        int[] r73 = r72.f15047a;
        H5.g r23 = AbstractC0984a.X(0, r22);
        int r32 = r23.f2831a;
        int r24 = r23.f2832b;
        if (r32 <= r24) goto L10;
        return true;
    L10:
        if (r03[r32] != r73[r32]) goto L11;
        if (r32 == r24) goto L19;
        r32 = r32 + 1;
        goto L10
    L19:
        return true;
    L11:
        return false;
    L16:
        return false;
    }

    public final int hashCode() {
        int[] r02 = this.f15047a;
        int r12 = this.f15048b;
        int r22 = 0;
        int r32 = 0;
    L3:
        if (r22 >= r12) goto L5;
        r32 = r32 + (r02[r22] * 31);
        r22 = r22 + 1;
        goto L3
    L5:
        return r32;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder();
        r02.append("[");
        int[] r12 = this.f15047a;
        int r22 = this.f15048b;
        int r32 = 0;
    L3:
        if (r32 >= r22) goto L10;
        int r42 = r12[r32];
        if (r32 == (-1)) goto L6;
        if (r32 == 0) goto L9;
        r02.append(", ");
    L9:
        r02.append(r42);
        r32 = r32 + 1;
        goto L3
    L6:
        r02.append("...");
    L11:
        String r03 = r02.toString();
        kotlin.jvm.internal.l.f(r03, "StringBuilder().apply(builderAction).toString()");
        return r03;
    L10:
        r02.append("]");
        goto L11
    }

    public /* synthetic */ C1608q() {
        this(16);
    }
}
