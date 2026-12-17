package B0;

/* loaded from: classes.dex */
public final class C extends N {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f412b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f413c;

    public /* synthetic */ C(Object r12, int r22) {
        this.f412b = r22;
        this.f413c = r12;
    }

    @Override // B0.N
    public final Y0.k b() {
        switch(this.f412b) {
            case 0: goto L7;
            default: goto L5;
        };
    L5:
        return ((E0.B) this.f413c).getLayoutDirection();
    L7:
        return ((D0.Q) this.f413c).getLayoutDirection();
    }

    @Override // B0.N
    public final int c() {
        switch(this.f412b) {
            case 0: goto L7;
            default: goto L5;
        };
    L5:
        return ((E0.B) this.f413c).getRoot().f1053C.f1161r.f423a;
    L7:
        return ((D0.Q) this.f413c).Y();
    }
}
