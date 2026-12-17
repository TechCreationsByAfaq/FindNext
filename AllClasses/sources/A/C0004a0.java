package A;

/* renamed from: A.a0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0004a0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f97a;

    /* renamed from: b, reason: collision with root package name */
    public final int f98b;

    /* renamed from: c, reason: collision with root package name */
    public final int f99c;

    /* renamed from: d, reason: collision with root package name */
    public final int f100d;

    public C0004a0(int r12, int r22, int r32, int r42) {
        this.f97a = r12;
        this.f98b = r22;
        this.f99c = r32;
        this.f100d = r42;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof C0004a0) == true) goto L8;
        return false;
    L8:
        C0004a0 r53 = (C0004a0) r52;
        int r12 = r53.f97a;
        if (this.f97a != r12) goto L18;
        if (this.f98b != r53.f98b) goto L18;
        if (this.f99c != r53.f99c) goto L18;
        if (this.f100d != r53.f100d) goto L18;
        return true;
    L18:
        return false;
    }

    public final int hashCode() {
        return (((((this.f97a * 31) + this.f98b) * 31) + this.f99c) * 31) + this.f100d;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("InsetsValues(left=");
        r02.append(this.f97a);
        r02.append(", top=");
        r02.append(this.f98b);
        r02.append(", right=");
        r02.append(this.f99c);
        r02.append(", bottom=");
        return S0.r.t(r02, this.f100d, ')');
    }
}
