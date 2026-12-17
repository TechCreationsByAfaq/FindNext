package S;

/* renamed from: S.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0501x extends AbstractC0477j0 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f6596b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f6597c;

    public C0501x(B5.a r22) {
        this.f6596b = 1;
        Q r02 = Q.f6396f;
        super(r22);
        this.f6597c = r02;
    }

    @Override // S.AbstractC0477j0
    public final C0479k0 a(Object r14) {
        switch(this.f6596b) {
            case 0: goto L12;
            default: goto L5;
        };
    L5:
        if (r14 != null) goto L8;
        boolean r12 = true;
    L7:
        boolean r42 = r12;
        return new C0479k0(this, r14, r42, (F0) this.f6597c, true);
    L8:
        r12 = false;
        goto L7
    L12:
        if (r14 != null) goto L15;
        boolean r13 = true;
    L17:
        return new C0479k0(this, r14, r13, null, true);
    L15:
        r13 = false;
        goto L17
    }

    @Override // S.AbstractC0477j0
    public T0 b() {
        switch(this.f6596b) {
            case 0: goto L7;
            default: goto L5;
        };
    L5:
        return super.b();
    L7:
        return (C0502y) this.f6597c;
    }

    public C0501x() {
        this.f6596b = 0;
        super(C0458a.f6405c);
        this.f6597c = new C0502y();
    }
}
