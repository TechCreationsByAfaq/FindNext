package y3;

/* renamed from: y3.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1964c {

    /* renamed from: a, reason: collision with root package name */
    public final long f17062a;

    /* renamed from: b, reason: collision with root package name */
    public final C1963b f17063b;

    public C1964c(long r12, C1963b r32) {
        this.f17062a = r12;
        if (r32 == null) goto L7;
        this.f17063b = r32;
        return;
    L7:
        throw new NullPointerException("Null offset");
    }

    public final boolean equals(Object r8) {
        if (r8 != this) goto L6;
        return true;
    L6:
        if ((r8 instanceof C1964c) == false) goto L14;
        C1964c r82 = (C1964c) r8;
        long r32 = r82.f17062a;
        if (this.f17062a != r32) goto L13;
        if (this.f17063b.equals(r82.f17063b) == false) goto L13;
        return true;
    L13:
        return false;
    L14:
        return false;
    }

    public final int hashCode() {
        long r12 = this.f17062a;
        return ((((int) ((r12 >>> 32) ^ r12)) ^ 1000003) * 1000003) ^ this.f17063b.hashCode();
    }

    public final String toString() {
        return "IndexState{sequenceNumber=" + this.f17062a + ", offset=" + this.f17063b + "}";
    }
}
