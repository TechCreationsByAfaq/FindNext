package f2;

import u.AbstractC1756i;

/* renamed from: f2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1110a {

    /* renamed from: a, reason: collision with root package name */
    public final int f11948a;

    /* renamed from: b, reason: collision with root package name */
    public final long f11949b;

    public C1110a(int r12, long r22) {
        if (r12 == 0) goto L7;
        this.f11948a = r12;
        this.f11949b = r22;
        return;
    L7:
        throw new NullPointerException("Null status");
    }

    public final boolean equals(Object r8) {
        if (r8 != this) goto L6;
        return true;
    L6:
        if ((r8 instanceof C1110a) == false) goto L14;
        C1110a r82 = (C1110a) r8;
        int r12 = r82.f11948a;
        if (AbstractC1756i.c(this.f11948a, r12) == false) goto L13;
        if (this.f11949b != r82.f11949b) goto L13;
        return true;
    L13:
        return false;
    L14:
        return false;
    }

    public final int hashCode() {
        int r02 = (AbstractC1756i.e(this.f11948a) ^ 1000003) * 1000003;
        long r12 = this.f11949b;
        return r02 ^ ((int) (r12 ^ (r12 >>> 32)));
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("BackendResponse{status=");
        int r12 = this.f11948a;
        if (r12 != 1) goto L5;
        String r13 = "OK";
    L12:
        r02.append(r13);
        r02.append(", nextRequestWaitMillis=");
        r02.append(this.f11949b);
        r02.append("}");
        return r02.toString();
    L5:
        if (r12 != 2) goto L7;
        r13 = "TRANSIENT_ERROR";
        goto L12
    L7:
        if (r12 == 3) goto L9;
        r13 = "null";
        goto L12
    L9:
        r13 = "FATAL_ERROR";
        goto L12
    }
}
