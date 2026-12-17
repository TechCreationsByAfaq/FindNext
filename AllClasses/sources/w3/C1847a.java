package w3;

import C3.v;
import java.util.Arrays;
import y3.C1969h;

/* renamed from: w3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1847a implements Comparable {

    /* renamed from: a, reason: collision with root package name */
    public final int f16354a;

    /* renamed from: b, reason: collision with root package name */
    public final C1969h f16355b;

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f16356c;

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f16357d;

    public C1847a(int r12, C1969h r22, byte[] r32, byte[] r42) {
        this.f16354a = r12;
        if (r22 == null) goto L15;
        this.f16355b = r22;
        if (r32 == null) goto L13;
        this.f16356c = r32;
        if (r42 == null) goto L11;
        this.f16357d = r42;
        return;
    L11:
        throw new NullPointerException("Null directionalValue");
    L13:
        throw new NullPointerException("Null arrayValue");
    L15:
        throw new NullPointerException("Null documentKey");
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object r32) {
        C1847a r33 = (C1847a) r32;
        int r02 = r33.f16354a;
        int r03 = Integer.compare(this.f16354a, r02);
        if (r03 != 0) goto L13;
        int r04 = this.f16355b.a(r33.f16355b);
        if (r04 != 0) goto L14;
        int r05 = v.b(this.f16356c, r33.f16356c);
        if (r05 == 0) goto L12;
        return r05;
    L12:
        return v.b(this.f16357d, r33.f16357d);
    L14:
        return r04;
    L13:
        return r03;
    }

    public final boolean equals(Object r52) {
        if (r52 != this) goto L6;
        return true;
    L6:
        if ((r52 instanceof C1847a) == false) goto L18;
        C1847a r53 = (C1847a) r52;
        int r12 = r53.f16354a;
        if (this.f16354a != r12) goto L17;
        if (this.f16355b.equals(r53.f16355b) == false) goto L17;
        if (Arrays.equals(this.f16356c, r53.f16356c) == false) goto L17;
        if (Arrays.equals(this.f16357d, r53.f16357d) == false) goto L17;
        return true;
    L17:
        return false;
    L18:
        return false;
    }

    public final int hashCode() {
        return ((((((this.f16354a ^ 1000003) * 1000003) ^ this.f16355b.f17072a.hashCode()) * 1000003) ^ Arrays.hashCode(this.f16356c)) * 1000003) ^ Arrays.hashCode(this.f16357d);
    }

    public final String toString() {
        return "IndexEntry{indexId=" + this.f16354a + ", documentKey=" + this.f16355b + ", arrayValue=" + Arrays.toString(this.f16356c) + ", directionalValue=" + Arrays.toString(this.f16357d) + "}";
    }
}
