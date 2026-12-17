package G;

import o5.C1514n;

/* renamed from: G.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0253z extends kotlin.jvm.internal.m implements B5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2688a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ K.O f2689b;

    public /* synthetic */ C0253z(K.O r12, int r22) {
        this.f2688a = r22;
        this.f2689b = r12;
        super(0);
    }

    @Override // B5.a
    public final Object invoke() {
        switch(this.f2688a) {
            case 0: goto L18;
            case 1: goto L16;
            case 2: goto L14;
            case 3: goto L12;
            case 4: goto L10;
            case 5: goto L8;
            case 6: goto L6;
            default: goto L4;
        };
    L4:
        this.f2689b.m();
        return C1514n.f14137a;
    L6:
        K.O r02 = this.f2689b;
        r02.l();
        r02.k();
        return C1514n.f14137a;
    L8:
        K.O r03 = this.f2689b;
        r03.d();
        r03.k();
        return C1514n.f14137a;
    L10:
        K.O r12 = this.f2689b;
        r12.b(true);
        r12.k();
        return C1514n.f14137a;
    L12:
        this.f2689b.d();
        return Boolean.TRUE;
    L14:
        this.f2689b.b(true);
        return Boolean.TRUE;
    L16:
        this.f2689b.f(true);
        return Boolean.TRUE;
    L18:
        this.f2689b.l();
        return Boolean.TRUE;
    }
}
