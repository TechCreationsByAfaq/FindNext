package e5;

/* loaded from: classes.dex */
public final class C1 implements F1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11232a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f11233b;

    public /* synthetic */ C1(int r12, int r22) {
        this.f11232a = r22;
        this.f11233b = r12;
    }

    @Override // e5.F1
    public final void a(L1 r22) {
        switch(this.f11232a) {
            case 0: goto L8;
            case 1: goto L6;
            default: goto L4;
        };
    L4:
        r22.f11334a.c(this.f11233b);
        return;
    L6:
        r22.f11334a.b(this.f11233b);
        return;
    L8:
        r22.f11334a.d(this.f11233b);
    }
}
