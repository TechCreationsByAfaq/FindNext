package H3;

import u.AbstractC1756i;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final String f2784a;

    /* renamed from: b, reason: collision with root package name */
    public final long f2785b;

    /* renamed from: c, reason: collision with root package name */
    public final int f2786c;

    public b(String r12, long r22, int r42) {
        this.f2784a = r12;
        this.f2785b = r22;
        this.f2786c = r42;
    }

    public final boolean equals(Object r8) {
        if (r8 != this) goto L6;
        return true;
    L6:
        if ((r8 instanceof b) == false) goto L25;
        b r82 = (b) r8;
        String r12 = this.f2784a;
        if (r12 != null) goto L13;
        if (r82.f2784a != null) goto L24;
    L14:
        long r32 = r82.f2785b;
        if (this.f2785b != r32) goto L24;
        int r83 = r82.f2786c;
        int r13 = this.f2786c;
        if (r13 != 0) goto L21;
        if (r83 != 0) goto L24;
        return true;
    L21:
        if (AbstractC1756i.c(r13, r83) == false) goto L24;
        return true;
    L24:
        return false;
    L13:
        if (r12.equals(r82.f2784a) == false) goto L24;
    L25:
        return false;
    }

    public final int hashCode() {
        int r02 = 0;
        String r12 = this.f2784a;
        if (r12 != null) goto L5;
        int r13 = 0;
    L6:
        long r32 = this.f2785b;
        int r14 = (((r13 ^ 1000003) * 1000003) ^ ((int) (r32 ^ (r32 >>> 32)))) * 1000003;
        int r22 = this.f2786c;
        if (r22 == 0) goto L11;
        r02 = AbstractC1756i.e(r22);
    L11:
        return r02 ^ r14;
    L5:
        r13 = r12.hashCode();
        goto L6
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("TokenResult{token=");
        r02.append(this.f2784a);
        r02.append(", tokenExpirationTimestamp=");
        r02.append(this.f2785b);
        r02.append(", responseCode=");
        int r12 = this.f2786c;
        if (r12 != 1) goto L5;
        String r13 = "OK";
    L12:
        r02.append(r13);
        r02.append("}");
        return r02.toString();
    L5:
        if (r12 != 2) goto L7;
        r13 = "BAD_CONFIG";
        goto L12
    L7:
        if (r12 == 3) goto L9;
        r13 = "null";
        goto L12
    L9:
        r13 = "AUTH_ERROR";
        goto L12
    }
}
