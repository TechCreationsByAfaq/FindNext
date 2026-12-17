package I1;

/* loaded from: classes.dex */
public final class p implements o {

    /* renamed from: a, reason: collision with root package name */
    public final int f2957a;

    /* renamed from: b, reason: collision with root package name */
    public int f2958b;

    /* renamed from: c, reason: collision with root package name */
    public int f2959c;

    public p(int r22) {
        this.f2958b = -1;
        this.f2959c = -1;
        this.f2957a = r22;
    }

    @Override // I1.o
    public final boolean e(CharSequence r12, int r22, int r32, w r42) {
        int r43 = this.f2957a;
        if (r22 > r43) goto L7;
        if (r43 >= r32) goto L7;
        this.f2958b = r22;
        this.f2959c = r32;
        return false;
    L7:
        if (r32 > r43) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // I1.o
    public final Object a() {
        return this;
    }
}
