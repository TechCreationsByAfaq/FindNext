package H3;

import u.AbstractC1756i;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f2779a;

    /* renamed from: b, reason: collision with root package name */
    public final String f2780b;

    /* renamed from: c, reason: collision with root package name */
    public final String f2781c;

    /* renamed from: d, reason: collision with root package name */
    public final b f2782d;

    /* renamed from: e, reason: collision with root package name */
    public final int f2783e;

    public a(String r12, String r22, String r32, b r42, int r52) {
        this.f2779a = r12;
        this.f2780b = r22;
        this.f2781c = r32;
        this.f2782d = r42;
        this.f2783e = r52;
    }

    public final boolean equals(Object r52) {
        if (r52 != this) goto L6;
        return true;
    L6:
        if ((r52 instanceof a) == false) goto L45;
        a r53 = (a) r52;
        String r12 = this.f2779a;
        if (r12 != null) goto L13;
        if (r53.f2779a != null) goto L44;
    L14:
        String r13 = this.f2780b;
        if (r13 != null) goto L20;
        if (r53.f2780b != null) goto L44;
    L21:
        String r14 = this.f2781c;
        if (r14 != null) goto L27;
        if (r53.f2781c != null) goto L44;
    L28:
        b r15 = this.f2782d;
        if (r15 != null) goto L34;
        if (r53.f2782d != null) goto L44;
    L35:
        int r16 = this.f2783e;
        if (r16 != 0) goto L41;
        if (r53.f2783e != 0) goto L44;
        return true;
    L41:
        if (AbstractC1756i.c(r16, r53.f2783e) == false) goto L44;
        return true;
    L34:
        if (r15.equals(r53.f2782d) == false) goto L44;
    L27:
        if (r14.equals(r53.f2781c) == false) goto L44;
    L20:
        if (r13.equals(r53.f2780b) == true) goto L21;
    L44:
        return false;
    L13:
        if (r12.equals(r53.f2779a) == false) goto L44;
    L45:
        return false;
    }

    public final int hashCode() {
        int r02 = 0;
        String r12 = this.f2779a;
        if (r12 != null) goto L5;
        int r13 = 0;
    L6:
        int r14 = (r13 ^ 1000003) * 1000003;
        String r32 = this.f2780b;
        if (r32 != null) goto L9;
        int r33 = 0;
    L10:
        int r15 = (r14 ^ r33) * 1000003;
        String r34 = this.f2781c;
        if (r34 != null) goto L13;
        int r35 = 0;
    L14:
        int r16 = (r15 ^ r35) * 1000003;
        b r36 = this.f2782d;
        if (r36 != null) goto L17;
        int r37 = 0;
    L18:
        int r17 = (r16 ^ r37) * 1000003;
        int r22 = this.f2783e;
        if (r22 == 0) goto L23;
        r02 = AbstractC1756i.e(r22);
    L23:
        return r02 ^ r17;
    L17:
        r37 = r36.hashCode();
        goto L18
    L13:
        r35 = r34.hashCode();
        goto L14
    L9:
        r33 = r32.hashCode();
        goto L10
    L5:
        r13 = r12.hashCode();
        goto L6
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("InstallationResponse{uri=");
        r02.append(this.f2779a);
        r02.append(", fid=");
        r02.append(this.f2780b);
        r02.append(", refreshToken=");
        r02.append(this.f2781c);
        r02.append(", authToken=");
        r02.append(this.f2782d);
        r02.append(", responseCode=");
        int r12 = this.f2783e;
        if (r12 != 1) goto L5;
        String r13 = "OK";
    L9:
        r02.append(r13);
        r02.append("}");
        return r02.toString();
    L5:
        if (r12 == 2) goto L7;
        r13 = "null";
        goto L9
    L7:
        r13 = "BAD_CONFIG";
        goto L9
    }
}
