package N0;

/* loaded from: classes.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final int f4081a;

    /* renamed from: b, reason: collision with root package name */
    public final int f4082b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f4083c;

    public m(int r12, int r22, boolean r32) {
        this.f4081a = r12;
        this.f4082b = r22;
        this.f4083c = r32;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof m) == true) goto L8;
        return false;
    L8:
        m r53 = (m) r52;
        int r12 = r53.f4081a;
        if (this.f4081a == r12) goto L12;
        return false;
    L12:
        if (this.f4082b == r53.f4082b) goto L15;
        return false;
    L15:
        if (this.f4083c == r53.f4083c) goto L17;
        return false;
    L17:
        return true;
    }

    public final int hashCode() {
        int r02 = ((this.f4081a * 31) + this.f4082b) * 31;
        if (this.f4083c == false) goto L5;
        int r12 = 1231;
    L7:
        return r02 + r12;
    L5:
        r12 = 1237;
        goto L7
    }

    public final String toString() {
        return "BidiRun(start=" + this.f4081a + ", end=" + this.f4082b + ", isRtl=" + this.f4083c + ')';
    }
}
