package Y0;

import S0.r;

/* loaded from: classes.dex */
public final class i {

    /* renamed from: e, reason: collision with root package name */
    public static final i f7354e = null;

    /* renamed from: a, reason: collision with root package name */
    public final int f7355a;

    /* renamed from: b, reason: collision with root package name */
    public final int f7356b;

    /* renamed from: c, reason: collision with root package name */
    public final int f7357c;

    /* renamed from: d, reason: collision with root package name */
    public final int f7358d;

    static {
        f7354e = new i(0, 0, 0, 0);
    }

    public i(int r12, int r22, int r32, int r42) {
        this.f7355a = r12;
        this.f7356b = r22;
        this.f7357c = r32;
        this.f7358d = r42;
    }

    public final int a() {
        return this.f7358d - this.f7356b;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof i) == true) goto L8;
        return false;
    L8:
        i r53 = (i) r52;
        int r12 = r53.f7355a;
        if (this.f7355a == r12) goto L12;
        return false;
    L12:
        if (this.f7356b == r53.f7356b) goto L15;
        return false;
    L15:
        if (this.f7357c == r53.f7357c) goto L18;
        return false;
    L18:
        if (this.f7358d == r53.f7358d) goto L20;
        return false;
    L20:
        return true;
    }

    public final int hashCode() {
        return (((((this.f7355a * 31) + this.f7356b) * 31) + this.f7357c) * 31) + this.f7358d;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("IntRect.fromLTRB(");
        r02.append(this.f7355a);
        r02.append(", ");
        r02.append(this.f7356b);
        r02.append(", ");
        r02.append(this.f7357c);
        r02.append(", ");
        return r.t(r02, this.f7358d, ')');
    }
}
