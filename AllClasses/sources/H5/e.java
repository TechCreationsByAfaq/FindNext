package H5;

import java.util.Iterator;
import v.AbstractC1812s;

/* loaded from: classes.dex */
public class e implements Iterable, C5.a {

    /* renamed from: a, reason: collision with root package name */
    public final int f2831a;

    /* renamed from: b, reason: collision with root package name */
    public final int f2832b;

    /* renamed from: c, reason: collision with root package name */
    public final int f2833c;

    public e(int r22, int r32, int r42) {
        if (r42 == 0) goto L11;
        if (r42 == Integer.MIN_VALUE) goto L9;
        this.f2831a = r22;
        this.f2832b = AbstractC1812s.c(r22, r32, r42);
        this.f2833c = r42;
        return;
    L9:
        throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
    L11:
        throw new IllegalArgumentException("Step must be non-zero.");
    }

    public boolean equals(Object r32) {
        if ((r32 instanceof e) == true) goto L5;
    L15:
        return false;
    L5:
        if (isEmpty() == true) goto L7;
    L8:
        e r33 = (e) r32;
        int r02 = r33.f2831a;
        if (this.f2831a != r02) goto L15;
        if (this.f2832b != r33.f2832b) goto L15;
        if (this.f2833c != r33.f2833c) goto L15;
    L14:
        return true;
    L7:
        if (((e) r32).isEmpty() == true) goto L14;
        goto L8
    }

    public int hashCode() {
        if (isEmpty() == false) goto L6;
        return -1;
    L6:
        return (((this.f2831a * 31) + this.f2832b) * 31) + this.f2833c;
    }

    public boolean isEmpty() {
        int r02 = this.f2833c;
        int r32 = this.f2832b;
        int r42 = this.f2831a;
        if (r02 <= 0) goto L6;
        if (r42 > r32) goto L9;
        return false;
    L9:
        return true;
    L6:
        if (r42 < r32) goto L9;
        return false;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new f(this.f2831a, this.f2832b, this.f2833c);
    }

    public String toString() {
        int r12 = this.f2832b;
        int r22 = this.f2831a;
        int r32 = this.f2833c;
        if (r32 <= 0) goto L6;
        StringBuilder r42 = new StringBuilder();
        r42.append(r22);
        r42.append("..");
        r42.append(r12);
        r42.append(" step ");
        r42.append(r32);
    L7:
        return r42.toString();
    L6:
        r42 = new StringBuilder();
        r42.append(r22);
        r42.append(" downTo ");
        r42.append(r12);
        r42.append(" step ");
        r42.append(-r32);
        goto L7
    }
}
