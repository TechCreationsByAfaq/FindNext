package k2;

import A.AbstractC0028w;

/* renamed from: k2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1255a {

    /* renamed from: f, reason: collision with root package name */
    public static final C1255a f12887f = null;

    /* renamed from: a, reason: collision with root package name */
    public final long f12888a;

    /* renamed from: b, reason: collision with root package name */
    public final int f12889b;

    /* renamed from: c, reason: collision with root package name */
    public final int f12890c;

    /* renamed from: d, reason: collision with root package name */
    public final long f12891d;

    /* renamed from: e, reason: collision with root package name */
    public final int f12892e;

    static {
        f12887f = new C1255a(10485760, 200, 10000, 604800000, 81920);
    }

    public C1255a(long r12, int r32, int r42, long r52, int r7) {
        this.f12888a = r12;
        this.f12889b = r32;
        this.f12890c = r42;
        this.f12891d = r52;
        this.f12892e = r7;
    }

    public final boolean equals(Object r8) {
        if (r8 != this) goto L6;
        return true;
    L6:
        if ((r8 instanceof C1255a) == false) goto L20;
        C1255a r82 = (C1255a) r8;
        long r32 = r82.f12888a;
        if (this.f12888a != r32) goto L19;
        if (this.f12889b != r82.f12889b) goto L19;
        if (this.f12890c != r82.f12890c) goto L19;
        if (this.f12891d != r82.f12891d) goto L19;
        if (this.f12892e != r82.f12892e) goto L19;
        return true;
    L19:
        return false;
    L20:
        return false;
    }

    public final int hashCode() {
        long r02 = this.f12888a;
        int r03 = (((((((int) (r02 ^ (r02 >>> 32))) ^ 1000003) * 1000003) ^ this.f12889b) * 1000003) ^ this.f12890c) * 1000003;
        long r32 = this.f12891d;
        return ((r03 ^ ((int) ((r32 >>> 32) ^ r32))) * 1000003) ^ this.f12892e;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("EventStoreConfig{maxStorageSizeInBytes=");
        r02.append(this.f12888a);
        r02.append(", loadBatchSize=");
        r02.append(this.f12889b);
        r02.append(", criticalSectionEnterTimeoutMs=");
        r02.append(this.f12890c);
        r02.append(", eventCleanUpAge=");
        r02.append(this.f12891d);
        r02.append(", maxBlobByteSizePerRow=");
        return AbstractC0028w.p(r02, this.f12892e, "}");
    }
}
