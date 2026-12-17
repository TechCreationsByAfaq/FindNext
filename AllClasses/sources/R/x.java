package r;

import d4.AbstractC0984a;
import i0.C1180c;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class x {

    /* renamed from: a, reason: collision with root package name */
    public Object[] f15083a;

    /* renamed from: b, reason: collision with root package name */
    public int f15084b;

    public x() {
        this.f15083a = new Object[16];
    }

    public final void a(Object r42) {
        int r02 = this.f15084b + 1;
        Object[] r12 = this.f15083a;
        if (r12.length >= r02) goto L5;
        Object[] r03 = Arrays.copyOf(r12, Math.max(r02, (r12.length * 3) / 2));
        kotlin.jvm.internal.l.f(r03, "copyOf(this, newSize)");
        this.f15083a = r03;
    L5:
        Object[] r04 = this.f15083a;
        int r13 = this.f15084b;
        r04[r13] = r42;
        this.f15084b = r13 + 1;
    }

    public final boolean equals(Object r7) {
        if ((r7 instanceof x) == false) goto L16;
        x r72 = (x) r7;
        int r02 = r72.f15084b;
        int r22 = this.f15084b;
        if (r02 != r22) goto L16;
        Object[] r03 = this.f15083a;
        Object[] r73 = r72.f15083a;
        H5.g r23 = AbstractC0984a.X(0, r22);
        int r32 = r23.f2831a;
        int r24 = r23.f2832b;
        if (r32 <= r24) goto L10;
        return true;
    L10:
        if (kotlin.jvm.internal.l.c(r03[r32], r73[r32]) == false) goto L11;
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
        Object[] r02 = this.f15083a;
        int r12 = this.f15084b;
        int r32 = 0;
        int r42 = 0;
    L3:
        if (r32 >= r12) goto L9;
        Object r52 = r02[r32];
        if (r52 == null) goto L7;
        int r53 = r52.hashCode();
    L8:
        r42 = r42 + (r53 * 31);
        r32 = r32 + 1;
        goto L3
    L7:
        r53 = 0;
        goto L8
    L9:
        return r42;
    }

    public final String toString() {
        C1180c r02 = new C1180c(this, 4);
        StringBuilder r12 = new StringBuilder("[");
        Object[] r22 = this.f15083a;
        int r32 = this.f15084b;
        int r42 = 0;
    L3:
        if (r42 >= r32) goto L10;
        Object r52 = r22[r42];
        if (r42 == (-1)) goto L6;
        if (r42 == 0) goto L9;
        r12.append(", ");
    L9:
        r12.append((CharSequence) r02.invoke(r52));
        r42 = r42 + 1;
        goto L3
    L6:
        r12.append("...");
    L11:
        String r03 = r12.toString();
        kotlin.jvm.internal.l.f(r03, "StringBuilder().apply(builderAction).toString()");
        return r03;
    L10:
        r12.append("]");
        goto L11
    }
}
