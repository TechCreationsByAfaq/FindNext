package y0;

import f5.f;

/* renamed from: y0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1953a {

    /* renamed from: a, reason: collision with root package name */
    public long f17034a;

    /* renamed from: b, reason: collision with root package name */
    public float f17035b;

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof C1953a) == true) goto L8;
        return false;
    L8:
        C1953a r82 = (C1953a) r8;
        if (this.f17034a == r82.f17034a) goto L12;
        return false;
    L12:
        if (Float.compare(this.f17035b, r82.f17035b) == 0) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        long r02 = this.f17034a;
        int r12 = Float.floatToIntBits(this.f17035b);
        return r12 + (((int) (r02 ^ (r02 >>> 32))) * 31);
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("DataPointAtTime(time=");
        r02.append(this.f17034a);
        r02.append(", dataPoint=");
        return f.t(r02, this.f17035b, ')');
    }
}
