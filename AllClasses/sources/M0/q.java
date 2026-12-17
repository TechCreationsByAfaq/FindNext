package M0;

/* loaded from: classes.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final U0.d f3776a;

    /* renamed from: b, reason: collision with root package name */
    public final int f3777b;

    /* renamed from: c, reason: collision with root package name */
    public final int f3778c;

    public q(U0.d r12, int r22, int r32) {
        this.f3776a = r12;
        this.f3777b = r22;
        this.f3778c = r32;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof q) == true) goto L8;
        return false;
    L8:
        q r53 = (q) r52;
        U0.d r12 = r53.f3776a;
        if (this.f3776a.equals(r12) == true) goto L12;
        return false;
    L12:
        if (this.f3777b == r53.f3777b) goto L15;
        return false;
    L15:
        if (this.f3778c == r53.f3778c) goto L17;
        return false;
    L17:
        return true;
    }

    public final int hashCode() {
        return (((this.f3776a.hashCode() * 31) + this.f3777b) * 31) + this.f3778c;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("ParagraphIntrinsicInfo(intrinsics=");
        r02.append(this.f3776a);
        r02.append(", startIndex=");
        r02.append(this.f3777b);
        r02.append(", endIndex=");
        return S0.r.t(r02, this.f3778c, ')');
    }
}
