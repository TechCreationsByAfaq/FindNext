package t3;

import java.security.SecureRandom;
import s5.AbstractC1693g;

/* renamed from: t3.r, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1730r implements Comparable {

    /* renamed from: a, reason: collision with root package name */
    public final double f15577a;

    /* renamed from: b, reason: collision with root package name */
    public final double f15578b;

    public C1730r(double r32, double r52) {
        if (Double.isNaN(r32) == true) goto L19;
        if (r32 < (-90.0d)) goto L19;
        if (r32 > 90.0d) goto L19;
        if (Double.isNaN(r52) == true) goto L17;
        if (r52 < (-180.0d)) goto L17;
        if (r52 > 180.0d) goto L17;
        this.f15577a = r32;
        this.f15578b = r52;
        return;
    L17:
        throw new IllegalArgumentException("Longitude must be in the range of [-180, 180]");
    L19:
        throw new IllegalArgumentException("Latitude must be in the range of [-90, 90]");
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object r52) {
        C1730r r53 = (C1730r) r52;
        double r02 = r53.f15577a;
        SecureRandom r22 = C3.v.f960a;
        int r03 = AbstractC1693g.A(this.f15577a, r02);
        if (r03 == 0) goto L5;
        return r03;
    L5:
        return AbstractC1693g.A(this.f15578b, r53.f15578b);
    }

    public final boolean equals(Object r7) {
        if ((r7 instanceof C1730r) == true) goto L5;
        return false;
    L5:
        C1730r r72 = (C1730r) r7;
        double r22 = r72.f15577a;
        if (this.f15577a == r22) goto L8;
        return false;
    L8:
        if (this.f15578b != r72.f15578b) goto L12;
        return true;
    L12:
        return false;
    }

    public final int hashCode() {
        long r02 = Double.doubleToLongBits(this.f15577a);
        int r03 = (int) (r02 ^ (r02 >>> 32));
        long r32 = Double.doubleToLongBits(this.f15578b);
        return (r03 * 31) + ((int) ((r32 >>> 32) ^ r32));
    }

    public final String toString() {
        return "GeoPoint { latitude=" + this.f15577a + ", longitude=" + this.f15578b + " }";
    }
}
