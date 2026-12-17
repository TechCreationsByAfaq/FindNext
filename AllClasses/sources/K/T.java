package K;

import o5.C1514n;
import w.C1841i;

/* loaded from: classes.dex */
public final class T extends kotlin.jvm.internal.m implements B5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3226a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w.l f3227b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ O f3228c;

    public /* synthetic */ T(w.l r12, O r22, int r32) {
        this.f3226a = r32;
        this.f3227b = r12;
        this.f3228c = r22;
        super(0);
    }

    @Override // B5.a
    public final Object invoke() {
        switch(this.f3226a) {
            case 0: goto L10;
            case 1: goto L8;
            case 2: goto L6;
            default: goto L4;
        };
    L4:
        this.f3228c.m();
        C1841i r02 = C1841i.f16305a;
        this.f3227b.f16307a.setValue(r02);
        return C1514n.f14137a;
    L6:
        this.f3228c.l();
        C1841i r03 = C1841i.f16305a;
        this.f3227b.f16307a.setValue(r03);
        return C1514n.f14137a;
    L8:
        this.f3228c.b(false);
        C1841i r04 = C1841i.f16305a;
        this.f3227b.f16307a.setValue(r04);
        return C1514n.f14137a;
    L10:
        this.f3228c.d();
        C1841i r05 = C1841i.f16305a;
        this.f3227b.f16307a.setValue(r05);
        return C1514n.f14137a;
    }
}
