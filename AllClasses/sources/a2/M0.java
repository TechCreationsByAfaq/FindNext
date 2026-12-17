package a2;

import S.C0464d;
import S.C0488p;
import e0.C1003n;
import e0.InterfaceC1006q;
import o5.C1514n;

/* loaded from: classes.dex */
public final /* synthetic */ class M0 implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7891a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f7892b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f7893c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f7894d;

    public /* synthetic */ M0(String r12, B5.a r22, int r32, int r42) {
        this.f7891a = 2;
        this.f7892b = r12;
        this.f7894d = r22;
        this.f7893c = r42;
    }

    @Override // B5.e
    public final Object invoke(Object r42, Object r52) {
        C0488p r43 = (C0488p) r42;
        Integer r53 = (Integer) r52;
        switch(this.f7891a) {
            case 0: goto L8;
            case 1: goto L6;
            default: goto L4;
        };
    L4:
        r53.getClass();
        int r54 = C0464d.W(1);
        B5.a r02 = (B5.a) this.f7894d;
        int r12 = this.f7893c;
        K2.h.a(this.f7892b, r02, r43, r54, r12);
        return C1514n.f14137a;
    L6:
        r53.intValue();
        int r55 = C0464d.W(this.f7893c | 1);
        AbstractC0623r1.e(this.f7892b, (InterfaceC1006q) this.f7894d, r43, r55);
        return C1514n.f14137a;
    L8:
        r53.getClass();
        int r56 = C0464d.W(this.f7893c | 1);
        X0.h(this.f7892b, (C1003n) this.f7894d, r43, r56);
        return C1514n.f14137a;
    }

    public /* synthetic */ M0(String r12, InterfaceC1006q r22, int r32, int r42) {
        this.f7891a = r42;
        this.f7892b = r12;
        this.f7894d = r22;
        this.f7893c = r32;
    }
}
