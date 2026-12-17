package t3;

import java.util.Arrays;

/* renamed from: t3.A, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1712A {

    /* renamed from: a, reason: collision with root package name */
    public final double[] f15536a;

    public C1712A(double[] r12) {
        this.f15536a = (double[]) r12.clone();
    }

    public final boolean equals(Object r32) {
        if (this != r32) goto L5;
        return true;
    L5:
        if (r32 != null) goto L7;
        return false;
    L7:
        if (C1712A.class == r32.getClass()) goto L10;
        return false;
    L10:
        return Arrays.equals(this.f15536a, ((C1712A) r32).f15536a);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f15536a);
    }
}
