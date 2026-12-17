package L5;

/* loaded from: classes.dex */
public final class o0 extends AbstractC0308m0 {

    /* renamed from: e, reason: collision with root package name */
    public final v0 f3623e;

    /* renamed from: f, reason: collision with root package name */
    public final p0 f3624f;

    /* renamed from: l, reason: collision with root package name */
    public final r f3625l;

    /* renamed from: m, reason: collision with root package name */
    public final Object f3626m;

    public o0(v0 r12, p0 r22, r r32, Object r42) {
        this.f3623e = r12;
        this.f3624f = r22;
        this.f3625l = r32;
        this.f3626m = r42;
    }

    @Override // L5.AbstractC0308m0
    public final boolean j() {
        return false;
    }

    @Override // L5.AbstractC0308m0
    public final void k(Throwable r7) {
        r r72 = this.f3625l;
        v0 r02 = this.f3623e;
        r02.getClass();
        r r12 = v0.M(r72);
        p0 r22 = this.f3624f;
        Object r32 = this.f3626m;
        if (r12 != null) goto L5;
    L7:
        r22.f3632a.d(new Q5.h(2), 2);
        r r73 = v0.M(r72);
        if (r73 != null) goto L10;
    L12:
        r02.l(r02.x(r22, r32));
        return;
    L10:
        if (r02.W(r22, r73, r32) == false) goto L12;
        return;
    L5:
        if (r02.W(r22, r12, r32) == false) goto L7;
    }
}
