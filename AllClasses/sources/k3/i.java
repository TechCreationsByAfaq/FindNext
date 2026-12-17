package k3;

/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final r f12941a;

    /* renamed from: b, reason: collision with root package name */
    public final int f12942b;

    /* renamed from: c, reason: collision with root package name */
    public final int f12943c;

    public i(int r12, int r22, Class r32) {
        this(r.a(r32), r12, r22);
    }

    public static i a(Class r32) {
        return new i(0, 1, r32);
    }

    public static i b(Class r32) {
        return new i(1, 0, r32);
    }

    public final boolean equals(Object r42) {
        if ((r42 instanceof i) == false) goto L12;
        i r43 = (i) r42;
        r r02 = r43.f12941a;
        if (this.f12941a.equals(r02) == true) goto L7;
        return false;
    L7:
        if (this.f12942b == r43.f12942b) goto L9;
        return false;
    L9:
        if (this.f12943c != r43.f12943c) goto L15;
        return true;
    L15:
        return false;
    L12:
        return false;
    }

    public final int hashCode() {
        return ((((this.f12941a.hashCode() ^ 1000003) * 1000003) ^ this.f12942b) * 1000003) ^ this.f12943c;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("Dependency{anInterface=");
        r02.append(this.f12941a);
        r02.append(", type=");
        int r12 = this.f12942b;
        if (r12 != 1) goto L5;
        String r13 = "required";
    L8:
        r02.append(r13);
        r02.append(", injection=");
        int r14 = this.f12943c;
        if (r14 == 0) goto L17;
        if (r14 != 1) goto L12;
        String r15 = "provider";
    L19:
        return S0.r.u(r02, r15, "}");
    L12:
        if (r14 != 2) goto L15;
        r15 = "deferred";
        goto L19
    L15:
        throw new AssertionError(f5.f.q(r14, "Unsupported injection: "));
    L17:
        r15 = "direct";
        goto L19
    L5:
        if (r12 != 0) goto L7;
        r13 = "optional";
        goto L8
    L7:
        r13 = "set";
        goto L8
    }

    public i(r r12, int r22, int r32) {
        this.f12941a = r12;
        this.f12942b = r22;
        this.f12943c = r32;
    }
}
