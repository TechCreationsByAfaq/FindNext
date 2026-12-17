package a2;

import C.C0102d;
import S.C0464d;
import S.C0488p;
import e0.InterfaceC1006q;
import o5.C1514n;

/* renamed from: a2.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0562c implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8204a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8205b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8206c;

    public /* synthetic */ C0562c(Object r12, int r22, int r32, Object r42) {
        this.f8204a = r32;
        this.f8205b = r12;
        this.f8206c = r42;
    }

    @Override // B5.e
    public final Object invoke(Object r32, Object r42) {
        int r02 = this.f8204a;
        C0488p r33 = (C0488p) r32;
        ((Integer) r42).getClass();
        switch(r02) {
            case 0: goto L12;
            case 1: goto L10;
            case 2: goto L8;
            case 3: goto L6;
            default: goto L4;
        };
    L4:
        int r43 = C0464d.W(1);
        W2.c((C0102d) this.f8205b, (B5.a) this.f8206c, r33, r43);
        return C1514n.f14137a;
    L6:
        int r44 = C0464d.W(1);
        X0.c((B5.a) this.f8205b, (B5.a) this.f8206c, r33, r44);
        return C1514n.f14137a;
    L8:
        int r45 = C0464d.W(1);
        I2.b.i((String) this.f8205b, (B5.a) this.f8206c, r33, r45);
        return C1514n.f14137a;
    L10:
        int r46 = C0464d.W(1);
        I2.b.d((N1) this.f8205b, (InterfaceC1006q) this.f8206c, r33, r46);
        return C1514n.f14137a;
    L12:
        int r47 = C0464d.W(1);
        AbstractC0590j.b((c3) this.f8205b, (B5.c) this.f8206c, r33, r47);
        return C1514n.f14137a;
    }
}
