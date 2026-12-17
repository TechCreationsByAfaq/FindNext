package e5;

/* loaded from: classes.dex */
public final class B1 implements F1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11229a;

    public /* synthetic */ B1(int r12) {
        this.f11229a = r12;
    }

    @Override // e5.F1
    public final void a(L1 r22) {
        switch(this.f11229a) {
            case 0: goto L8;
            case 1: goto L6;
            default: goto L4;
        };
    L4:
        r22.f11334a.k();
        return;
    L6:
        r22.f11334a.m();
        return;
    L8:
        r22.f11334a.flush();
    }
}
