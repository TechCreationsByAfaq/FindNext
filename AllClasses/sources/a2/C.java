package a2;

import S.C0464d;
import S.C0488p;
import o5.C1514n;

/* loaded from: classes.dex */
public final /* synthetic */ class C implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7692a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f7693b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f7694c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ B5.a f7695d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a0.a f7696e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f7697f;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f7698l;

    public /* synthetic */ C(String r12, String r22, B5.a r32, a0.a r42, int r52, int r6, int r7) {
        this.f7692a = r7;
        this.f7693b = r12;
        this.f7694c = r22;
        this.f7695d = r32;
        this.f7696e = r42;
        this.f7697f = r52;
        this.f7698l = r6;
    }

    @Override // B5.e
    public final Object invoke(Object r9, Object r10) {
        switch(this.f7692a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        C0488p r52 = (C0488p) r9;
        ((Integer) r10).getClass();
        int r6 = C0464d.W(this.f7697f | 1);
        a0.a r42 = this.f7696e;
        int r7 = this.f7698l;
        G2.g(this.f7693b, this.f7694c, this.f7695d, r42, r52, r6, r7);
        return C1514n.f14137a;
    L6:
        C0488p r43 = (C0488p) r9;
        ((Integer) r10).getClass();
        int r53 = C0464d.W(this.f7697f | 1);
        String r02 = this.f7693b;
        a0.a r32 = this.f7696e;
        int r62 = this.f7698l;
        I2.b.l(r02, this.f7694c, this.f7695d, r32, r43, r53, r62);
        return C1514n.f14137a;
    }
}
