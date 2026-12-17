package e5;

/* loaded from: classes.dex */
public final class E0 extends c5.K {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11243a;

    /* renamed from: b, reason: collision with root package name */
    public final c5.I f11244b;

    public E0(c5.I r22) {
        this.f11243a = 1;
        v0.c.t(r22, "result");
        this.f11244b = r22;
    }

    @Override // c5.K
    public final c5.I a(C1073q1 r12) {
        switch(this.f11243a) {
            case 0: goto L7;
            default: goto L5;
        };
    L5:
        return this.f11244b;
    L7:
        return this.f11244b;
    }

    public final String toString() {
        switch(this.f11243a) {
            case 0: goto L6;
            default: goto L5;
        };
    L6:
        S.N r02 = new S.N(E0.class.getSimpleName());
        r02.a(this.f11244b, "panicPickResult");
        return r02.toString();
    L5:
        return "FixedResultPicker(" + this.f11244b + ")";
    }

    public E0(Throwable r42) {
        this.f11243a = 0;
        c5.j0 r43 = c5.j0.f9991m.g("Panic! This is a bug!").f(r42);
        c5.I r02 = c5.I.f9888e;
        v0.c.p("drop status shouldn't be OK", !r43.e());
        this.f11244b = new c5.I(null, null, r43, true);
    }
}
