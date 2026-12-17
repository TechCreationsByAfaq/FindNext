package V2;

/* loaded from: classes.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final int f7123a;

    /* renamed from: b, reason: collision with root package name */
    public final long f7124b;

    public m(int r12, long r22) {
        this.f7123a = r12;
        this.f7124b = r22;
    }

    public final boolean equals(Object r8) {
        if (r8 != this) goto L6;
        return true;
    L6:
        if ((r8 instanceof m) == false) goto L12;
        m r82 = (m) r8;
        int r12 = r82.f7123a;
        if (this.f7123a != r12) goto L12;
        if (this.f7124b != r82.f7124b) goto L12;
        return true;
    L12:
        return false;
    }

    public final int hashCode() {
        long r02 = this.f7124b;
        long r03 = r02 ^ (r02 >>> 32);
        int r04 = (int) r03;
        return r04 ^ ((this.f7123a ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "EventRecord{eventType=" + this.f7123a + ", eventTimestamp=" + this.f7124b + "}";
    }
}
