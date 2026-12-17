package A;

import S.C0464d;
import S.C0488p;
import d4.AbstractC0984a;
import e0.C0998i;
import e0.InterfaceC1006q;
import o5.C1514n;

/* loaded from: classes.dex */
public final class r extends kotlin.jvm.internal.m implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f191a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f192b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f193c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f194d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f195e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f196f;

    public r(B5.c r22, InterfaceC1006q r32, B5.c r42, int r52, int r6) {
        this.f191a = 3;
        this.f195e = r22;
        this.f194d = r32;
        this.f196f = r42;
        this.f192b = r52;
        this.f193c = r6;
        super(2);
    }

    @Override // B5.e
    public final Object invoke(Object r8, Object r9) {
        switch(this.f191a) {
            case 0: goto L12;
            case 1: goto L10;
            case 2: goto L8;
            case 3: goto L6;
            default: goto L4;
        };
    L4:
        C0488p r42 = (C0488p) r8;
        ((Number) r9).intValue();
        int r52 = C0464d.W(this.f192b | 1);
        a0.a r32 = (a0.a) this.f196f;
        B5.a r12 = (B5.a) this.f194d;
        int r6 = this.f193c;
        v0.c.b(r12, (c1.p) this.f195e, r32, r42, r52, r6);
        return C1514n.f14137a;
    L6:
        C0488p r33 = (C0488p) r8;
        ((Number) r9).intValue();
        int r43 = C0464d.W(this.f192b | 1);
        B5.c r02 = (B5.c) this.f195e;
        int r53 = this.f193c;
        androidx.compose.ui.viewinterop.a.b(r02, (InterfaceC1006q) this.f194d, (B5.c) this.f196f, r33, r43, r53);
        return C1514n.f14137a;
    L8:
        C0488p r44 = (C0488p) r8;
        ((Number) r9).intValue();
        int r54 = C0464d.W(this.f193c | 1);
        a0.a r34 = (a0.a) this.f196f;
        D5.b.b(this.f194d, this.f192b, (B.x) this.f195e, r34, r44, r54);
        return C1514n.f14137a;
    L10:
        C0488p r45 = (C0488p) r8;
        ((Number) r9).intValue();
        int r55 = C0464d.W(this.f193c | 1);
        Object r35 = this.f196f;
        AbstractC0984a.c((C.A) this.f194d, this.f195e, this.f192b, r35, r45, r55);
        return C1514n.f14137a;
    L12:
        C0488p r36 = (C0488p) r8;
        ((Number) r9).intValue();
        int r46 = C0464d.W(this.f192b | 1);
        a0.a r22 = (a0.a) this.f196f;
        C0998i r13 = (C0998i) this.f195e;
        int r56 = this.f193c;
        AbstractC0005b.a((InterfaceC1006q) this.f194d, r13, r22, r36, r46, r56);
        return C1514n.f14137a;
    }

    public r(C.A r22, Object r32, int r42, Object r52, int r6) {
        this.f191a = 1;
        this.f194d = r22;
        this.f195e = r32;
        this.f192b = r42;
        this.f196f = r52;
        this.f193c = r6;
        super(2);
    }

    public r(Object r22, int r32, B.x r42, a0.a r52, int r6) {
        this.f191a = 2;
        this.f194d = r22;
        this.f192b = r32;
        this.f195e = r42;
        this.f196f = r52;
        this.f193c = r6;
        super(2);
    }

    public /* synthetic */ r(Object r12, Object r22, a0.a r32, int r42, int r52, int r6) {
        this.f191a = r6;
        this.f194d = r12;
        this.f195e = r22;
        this.f196f = r32;
        this.f192b = r42;
        this.f193c = r52;
        super(2);
    }
}
