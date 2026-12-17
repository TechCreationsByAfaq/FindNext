package a2;

import S.C0464d;
import S.C0488p;
import e0.InterfaceC1006q;
import o5.C1514n;

/* loaded from: classes.dex */
public final /* synthetic */ class K0 implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7857a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f7858b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f7859c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f7860d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f7861e;

    public /* synthetic */ K0(int r22, B5.a r32, B5.a r42, int r52) {
        this.f7857a = 1;
        this.f7858b = r22;
        this.f7860d = r32;
        this.f7861e = r42;
        this.f7859c = r52;
    }

    @Override // B5.e
    public final Object invoke(Object r42, Object r52) {
        C0488p r43 = (C0488p) r42;
        Integer r53 = (Integer) r52;
        switch(this.f7857a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        r53.intValue();
        int r54 = C0464d.W(this.f7859c | 1);
        W2.d(this.f7858b, (B5.a) this.f7860d, (B5.a) this.f7861e, r43, r54);
        return C1514n.f14137a;
    L6:
        r53.getClass();
        int r55 = C0464d.W(this.f7858b | 1);
        InterfaceC1006q r02 = (InterfaceC1006q) this.f7861e;
        int r12 = this.f7859c;
        X0.a((String) this.f7860d, r02, r43, r55, r12);
        return C1514n.f14137a;
    }

    public /* synthetic */ K0(String r22, InterfaceC1006q r32, int r42, int r52) {
        this.f7857a = 0;
        this.f7860d = r22;
        this.f7861e = r32;
        this.f7858b = r42;
        this.f7859c = r52;
    }
}
