package K;

import S.C0464d;
import S.C0488p;
import e0.InterfaceC1006q;
import o5.C1514n;

/* renamed from: K.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0265f extends kotlin.jvm.internal.m implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3258a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f3259b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f3260c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f3261d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f3262e;

    public C0265f(InterfaceC1006q r22, B5.a r32, boolean r42, int r52) {
        this.f3258a = 0;
        this.f3261d = r22;
        this.f3262e = r32;
        this.f3259b = r42;
        this.f3260c = r52;
        super(2);
    }

    @Override // B5.e
    public final Object invoke(Object r42, Object r52) {
        int r02 = this.f3258a;
        C0488p r43 = (C0488p) r42;
        ((Number) r52).intValue();
        switch(r02) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        int r53 = C0464d.W(this.f3260c | 1);
        X0.h r03 = (X0.h) this.f3261d;
        O r12 = (O) this.f3262e;
        K2.h.e(this.f3259b, r03, r12, r43, r53);
        return C1514n.f14137a;
    L6:
        int r54 = C0464d.W(this.f3260c | 1);
        boolean r04 = this.f3259b;
        T3.A.j((InterfaceC1006q) this.f3261d, (B5.a) this.f3262e, r04, r43, r54);
        return C1514n.f14137a;
    }

    public C0265f(boolean r22, X0.h r32, O r42, int r52) {
        this.f3258a = 1;
        this.f3259b = r22;
        this.f3261d = r32;
        this.f3262e = r42;
        this.f3260c = r52;
        super(2);
    }
}
