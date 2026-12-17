package e5;

import c5.EnumC0823k;

/* loaded from: classes.dex */
public final class D0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11237a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ R0 f11238b;

    public /* synthetic */ D0(R0 r12, int r22) {
        this.f11237a = r22;
        this.f11238b = r12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch(this.f11237a) {
            case 0: goto L30;
            case 1: goto L23;
            case 2: goto L16;
            case 3: goto L14;
            case 4: goto L9;
            default: goto L4;
        };
    L4:
        R0 r02 = this.f11238b;
        if (r02.f11406A == null) goto L32;
        R0.y(r02);
        return;
    L32:
        return;
    L9:
        R0 r03 = this.f11238b;
        if (r03.f11416K == true) goto L33;
        r03.f11416K = true;
        R0.z(r03);
        return;
    L33:
        return;
    L14:
        R0 r04 = this.f11238b;
        r04.f11420R.m(2, "Entering SHUTDOWN state");
        EnumC0823k r12 = EnumC0823k.f10002e;
        r04.f11450u.b(r12);
        return;
    L16:
        this.f11238b.C();
        if (this.f11238b.f11407B == null) goto L19;
        this.f11238b.f11407B.getClass();
    L19:
        J0 r05 = this.f11238b.f11406A;
        if (r05 == null) goto L34;
        ((c5.M) r05.f11310d.f648b).e();
        return;
    L34:
        return;
    L23:
        R0 r06 = this.f11238b;
        if (r06.f11415J.get() == false) goto L26;
        return;
    L26:
        if (r06.f11406A == null) goto L36;
        r06.B(false);
        R0.y(r06);
        return;
    L36:
        return;
    L30:
        this.f11238b.B(true);
    }
}
