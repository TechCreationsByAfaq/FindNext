package G;

/* loaded from: classes.dex */
public final class A0 implements S0.v {

    /* renamed from: a, reason: collision with root package name */
    public int f2317a;

    /* renamed from: b, reason: collision with root package name */
    public int f2318b;

    public /* synthetic */ A0(int r12, int r22) {
        this.f2317a = r12;
        this.f2318b = r22;
    }

    @Override // S0.v
    public int a(int r22) {
        if (r22 >= 0) goto L4;
    L6:
        return r22;
    L4:
        if (r22 > this.f2318b) goto L6;
        T.u(r22, this.f2317a, r22);
        goto L6
    }

    @Override // S0.v
    public int b(int r22) {
        if (r22 >= 0) goto L4;
    L6:
        return r22;
    L4:
        if (r22 > this.f2317a) goto L6;
        T.t(r22, this.f2318b, r22);
        goto L6
    }
}
