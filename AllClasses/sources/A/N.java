package A;

import o5.C1514n;
import r.C1599h;

/* loaded from: classes.dex */
public final class N extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O f45b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ S f46c;

    public /* synthetic */ N(O r12, S r22, int r32) {
        this.f44a = r32;
        this.f45b = r12;
        this.f46c = r22;
        super(1);
    }

    @Override // B5.c
    public final Object invoke(Object r42) {
        switch(this.f44a) {
            case 0: goto L10;
            default: goto L4;
        };
    L4:
        B0.O r43 = (B0.O) r42;
        if (r43 == null) goto L7;
        this.f46c.getClass();
        int r02 = r43.Y();
        int r12 = r43.X();
    L8:
        C1599h r22 = new C1599h(C1599h.a(r02, r12));
        O r03 = this.f45b;
        r03.f52f = r22;
        r03.f50d = r43;
        return C1514n.f14137a;
    L7:
        r02 = 0;
        r12 = 0;
        goto L8
    L10:
        B0.O r44 = (B0.O) r42;
        if (r44 == null) goto L13;
        this.f46c.getClass();
        int r04 = r44.Y();
        int r13 = r44.X();
    L14:
        C1599h r23 = new C1599h(C1599h.a(r04, r13));
        O r05 = this.f45b;
        r05.f51e = r23;
        r05.f48b = r44;
        return C1514n.f14137a;
    L13:
        r04 = 0;
        r13 = 0;
        goto L14
    }
}
