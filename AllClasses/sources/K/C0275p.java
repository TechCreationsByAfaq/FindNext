package K;

import B3.C0098x;

/* renamed from: K.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0275p implements InterfaceC0269j {

    /* renamed from: b, reason: collision with root package name */
    public static final C0275p f3286b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final C0275p f3287c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final C0098x f3288d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final C0098x f3289e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final C0098x f3290f = null;
    public static final C0098x g = null;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3291a;

    static {
        f3286b = new C0275p(0);
        f3287c = new C0275p(1);
        f3288d = new C0098x(4);
        f3289e = new C0098x(5);
        f3290f = new C0098x(6);
        g = new C0098x(7);
    }

    public /* synthetic */ C0275p(int r12) {
        this.f3291a = r12;
    }

    @Override // K.InterfaceC0269j
    public long a(C0272m r22, int r32) {
        switch(this.f3291a) {
            case 0: goto L6;
            default: goto L5;
        };
    L6:
        String r23 = ((M0.G) r22.f3279e).f3702a.f3694a.f3739a;
        return I2.b.p(G.T.o(r23, r32), G.T.n(r23, r32));
    L5:
        return ((M0.G) r22.f3279e).k(r32);
    }
}
