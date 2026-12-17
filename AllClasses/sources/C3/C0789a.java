package c3;

/* renamed from: c3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0789a {

    /* renamed from: a, reason: collision with root package name */
    public final long f9829a;

    /* renamed from: b, reason: collision with root package name */
    public final long f9830b;

    /* renamed from: c, reason: collision with root package name */
    public final long f9831c;

    public C0789a(long r12, long r32, long r52) {
        this.f9829a = r12;
        this.f9830b = r32;
        this.f9831c = r52;
    }

    public final boolean equals(Object r8) {
        if (r8 != this) goto L6;
        return true;
    L6:
        if ((r8 instanceof C0789a) == false) goto L16;
        C0789a r82 = (C0789a) r8;
        long r32 = r82.f9829a;
        if (this.f9829a != r32) goto L15;
        if (this.f9830b != r82.f9830b) goto L15;
        if (this.f9831c != r82.f9831c) goto L15;
        return true;
    L15:
        return false;
    L16:
        return false;
    }

    public final int hashCode() {
        long r02 = this.f9829a;
        int r03 = (((int) (r02 ^ (r02 >>> 32))) ^ 1000003) * 1000003;
        long r32 = this.f9830b;
        int r04 = (r03 ^ ((int) (r32 ^ (r32 >>> 32)))) * 1000003;
        long r33 = this.f9831c;
        return r04 ^ ((int) ((r33 >>> 32) ^ r33));
    }

    public final String toString() {
        return "StartupTime{epochMillis=" + this.f9829a + ", elapsedRealtime=" + this.f9830b + ", uptimeMillis=" + this.f9831c + "}";
    }
}
