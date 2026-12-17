package e5;

/* renamed from: e5.h1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1046h1 extends c5.K {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11684a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f11685b;

    public C1046h1(c5.I r22) {
        this.f11684a = 0;
        v0.c.t(r22, "result");
        this.f11685b = r22;
    }

    @Override // c5.K
    public final c5.I a(C1073q1 r12) {
        switch(this.f11684a) {
            case 0: goto L7;
            default: goto L5;
        };
    L5:
        return c5.I.a((c5.j0) this.f11685b);
    L7:
        return (c5.I) this.f11685b;
    }

    public String toString() {
        switch(this.f11684a) {
            case 0: goto L6;
            default: goto L5;
        };
    L6:
        S.N r02 = new S.N(C1046h1.class.getSimpleName());
        r02.a((c5.I) this.f11685b, "result");
        return r02.toString();
    L5:
        return super.toString();
    }

    public C1046h1(c5.j0 r22) {
        this.f11684a = 1;
        this.f11685b = r22;
    }
}
