package K;

/* renamed from: K.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0273n {

    /* renamed from: a, reason: collision with root package name */
    public final X0.h f3280a;

    /* renamed from: b, reason: collision with root package name */
    public final int f3281b;

    /* renamed from: c, reason: collision with root package name */
    public final long f3282c;

    public C0273n(X0.h r12, int r22, long r32) {
        this.f3280a = r12;
        this.f3281b = r22;
        this.f3282c = r32;
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof C0273n) == true) goto L8;
        return false;
    L8:
        C0273n r82 = (C0273n) r8;
        X0.h r12 = r82.f3280a;
        if (this.f3280a == r12) goto L12;
        return false;
    L12:
        if (this.f3281b == r82.f3281b) goto L15;
        return false;
    L15:
        if (this.f3282c == r82.f3282c) goto L17;
        return false;
    L17:
        return true;
    }

    public final int hashCode() {
        int r02 = ((this.f3280a.hashCode() * 31) + this.f3281b) * 31;
        long r22 = this.f3282c;
        return r02 + ((int) (r22 ^ (r22 >>> 32)));
    }

    public final String toString() {
        return "AnchorInfo(direction=" + this.f3280a + ", offset=" + this.f3281b + ", selectableId=" + this.f3282c + ')';
    }
}
