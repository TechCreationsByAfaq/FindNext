package S;

/* renamed from: S.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0486o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6478a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6479b;

    public /* synthetic */ C0486o(Object r12, int r22) {
        this.f6478a = r22;
        this.f6479b = r12;
    }

    public final void a() {
        switch(this.f6478a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        c0.u r02 = (c0.u) this.f6479b;
        r02.j--;
        return;
    L6:
        C0488p r03 = (C0488p) this.f6479b;
        r03.f6520z--;
    }

    public final void b() {
        switch(this.f6478a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        ((c0.u) this.f6479b).j++;
        return;
    L6:
        ((C0488p) this.f6479b).f6520z++;
    }
}
