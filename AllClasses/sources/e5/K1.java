package e5;

/* loaded from: classes.dex */
public final class K1 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11328a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g2 f11329b;

    public /* synthetic */ K1(g2 r12, int r22) {
        this.f11328a = r22;
        this.f11329b = r12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch(this.f11328a) {
            case 0: goto L8;
            default: goto L4;
        };
    L4:
        G0 r02 = (G0) this.f11329b.f11681c;
        if (r02.f11282z == true) goto L10;
        r02.f11277u.a();
        return;
    L10:
        return;
    L8:
        G0 r03 = (G0) this.f11329b.f11681c;
        r03.f11282z = true;
        InterfaceC1085v r12 = r03.f11277u;
        B.O r04 = r03.f11275s;
        r12.e((c5.j0) r04.f318b, (EnumC1082u) r04.f319c, (c5.Z) r04.f320d);
    }
}
