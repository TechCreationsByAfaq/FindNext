package a2;

import o5.C1514n;

/* renamed from: a2.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0566d implements B5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8222a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ B5.c f8223b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c3 f8224c;

    public /* synthetic */ C0566d(B5.c r12, c3 r22, int r32) {
        this.f8222a = r32;
        this.f8223b = r12;
        this.f8224c = r22;
    }

    @Override // B5.a
    public final Object invoke() {
        switch(this.f8222a) {
            case 0: goto L10;
            default: goto L4;
        };
    L4:
        c3 r02 = c3.f8218e;
        if (this.f8224c != r02) goto L7;
        d3 r03 = d3.f8240d;
    L8:
        this.f8223b.invoke(r03);
        return C1514n.f14137a;
    L7:
        r03 = null;
        goto L8
    L10:
        this.f8223b.invoke(this.f8224c);
        return C1514n.f14137a;
    }
}
