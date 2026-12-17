package B0;

/* loaded from: classes.dex */
public final class Z {

    /* renamed from: a, reason: collision with root package name */
    public final c0 f445a;

    /* renamed from: b, reason: collision with root package name */
    public B f446b;

    /* renamed from: c, reason: collision with root package name */
    public final Y f447c;

    /* renamed from: d, reason: collision with root package name */
    public final Y f448d;

    /* renamed from: e, reason: collision with root package name */
    public final Y f449e;

    public Z(c0 r22) {
        this.f445a = r22;
        this.f447c = new Y(this, 2);
        this.f448d = new Y(this, 0);
        this.f449e = new Y(this, 1);
    }

    public final B a() {
        B r02 = this.f446b;
        if (r02 == null) goto L6;
        return r02;
    L6:
        throw new IllegalArgumentException("SubcomposeLayoutState is not attached to SubcomposeLayout");
    }
}
