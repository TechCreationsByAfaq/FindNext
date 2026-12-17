package L5;

/* loaded from: classes.dex */
public final class T extends AbstractC0308m0 {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f3567e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f3568f;

    public /* synthetic */ T(Object r12, int r22) {
        this.f3567e = r22;
        this.f3568f = r12;
    }

    @Override // L5.AbstractC0308m0
    public final boolean j() {
        switch(this.f3567e) {
            case 0: goto L10;
            case 1: goto L8;
            case 2: goto L6;
            default: goto L4;
        };
    L4:
        return false;
    L6:
        return false;
    L8:
        return false;
    L10:
        return false;
    }

    @Override // L5.AbstractC0308m0
    public final void k(Throwable r32) {
        switch(this.f3567e) {
            case 0: goto L17;
            case 1: goto L15;
            case 2: goto L9;
            default: goto L4;
        };
    L4:
        v0 r33 = i();
        Object r34 = v0.f3647a.get(r33);
        boolean r02 = r34 instanceof C0318w;
        C0310n0 r12 = (C0310n0) this.f3568f;
        if (r02 == false) goto L7;
        r12.resumeWith(K2.h.s(((C0318w) r34).f3650a));
        return;
    L7:
        r12.resumeWith(F.E(r34));
        return;
    L9:
        v0 r35 = (v0) this.f3568f;
        r35.getClass();
        Object r36 = v0.f3647a.get(r35);
        if ((r36 instanceof C0318w) == true) goto L14;
        F.E(r36);
    L14:
        throw null;
    L15:
        ((B5.c) this.f3568f).invoke(r32);
        return;
    L17:
        ((S) this.f3568f).a();
    }

    public T(v0 r22) {
        this.f3567e = 2;
        this.f3568f = r22;
    }
}
