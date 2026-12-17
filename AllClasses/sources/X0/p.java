package X0;

/* loaded from: classes.dex */
public final class p {

    /* renamed from: c, reason: collision with root package name */
    public static final p f7284c = null;

    /* renamed from: a, reason: collision with root package name */
    public final long f7285a;

    /* renamed from: b, reason: collision with root package name */
    public final long f7286b;

    static {
        f7284c = new p(K2.h.B(0), K2.h.B(0));
    }

    public p(long r12, long r32) {
        this.f7285a = r12;
        this.f7286b = r32;
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof p) == true) goto L8;
        return false;
    L8:
        p r82 = (p) r8;
        long r32 = r82.f7285a;
        if (Y0.m.a(this.f7285a, r32) == true) goto L12;
        return false;
    L12:
        if (Y0.m.a(this.f7286b, r82.f7286b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        int r02 = Y0.m.d(this.f7285a) * 31;
        return Y0.m.d(this.f7286b) + r02;
    }

    public final String toString() {
        return "TextIndent(firstLine=" + Y0.m.e(this.f7285a) + ", restLine=" + Y0.m.e(this.f7286b) + ')';
    }
}
