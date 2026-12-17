package x;

/* renamed from: x.n0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1894n0 implements U {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1903s0 f16613a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1898p0 f16614b;

    public C1894n0(C1903s0 r12, C1898p0 r22) {
        this.f16613a = r12;
        this.f16614b = r22;
    }

    @Override // x.U
    public final float a(float r7) {
        C1903s0 r02 = this.f16613a;
        long r12 = r02.d(r02.g(r7));
        C1903s0 r72 = this.f16614b.f16630a;
        r72.g = 2;
        v.m0 r42 = r72.f16643b;
        if (r42 != null) goto L5;
    L9:
        long r13 = C1903s0.a(r72, r72.f16648h, r12, 2);
    L11:
        return r02.c(r02.f(r13));
    L5:
        if (r72.f16642a.c() == false) goto L7;
    L8:
        r13 = r42.a(r12, r72.g, r72.j);
        goto L11
    L7:
        if (r72.f16642a.a() == false) goto L9;
        goto L8
    }
}
