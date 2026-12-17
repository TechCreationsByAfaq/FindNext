package G;

import I.C0259f;
import j0.C1219h;
import o5.C1514n;
import u.C1747F;

/* loaded from: classes.dex */
public final class C extends kotlin.jvm.internal.m implements B5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2331a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2332b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2333c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f2334d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f2335e;

    public /* synthetic */ C(Object r12, Object r22, Object r32, Object r42, int r52) {
        this.f2331a = r52;
        this.f2332b = r12;
        this.f2333c = r22;
        this.f2334d = r32;
        this.f2335e = r42;
        super(0);
    }

    @Override // B5.a
    public final Object invoke() {
        switch(this.f2331a) {
            case 0: goto L14;
            case 1: goto L11;
            default: goto L4;
        };
    L4:
        u.G r02 = (u.G) this.f2333c;
        Number r12 = r02.f15609a;
        Number r6 = (Number) this.f2332b;
        boolean r13 = r6.equals(r12);
        Number r7 = (Number) this.f2334d;
        if (r13 == true) goto L7;
    L8:
        r02.f15609a = r6;
        r02.f15610b = r7;
        r02.f15613e = new u.a0((C1747F) this.f2335e, r02.f15611c, r6, r7, null);
        u.J r14 = r02.f15617n;
        Boolean r22 = Boolean.TRUE;
        r14.f15625b.setValue(r22);
        r02.f15614f = false;
        r02.f15615l = true;
    L10:
        return C1514n.f14137a;
    L7:
        if (r7.equals(r02.f15610b) == true) goto L10;
    L11:
        ((c1.q) this.f2332b).g((B5.a) this.f2333c, (c1.p) this.f2334d, (Y0.k) this.f2335e);
        return C1514n.f14137a;
    L14:
        if (((W) this.f2332b).b() == true) goto L16;
        C1219h r03 = C1219h.f12639e;
        ((j0.n) this.f2333c).a(r03);
    L16:
        int r04 = ((S0.m) this.f2334d).f6695d;
        if (S0.o.a(r04, 7) == true) goto L24;
        if (S0.o.a(r04, 8) == true) goto L24;
        O5.z r05 = ((C0259f) this.f2335e).i();
        if (r05 == null) goto L24;
        O5.G r06 = (O5.G) r05;
        r06.n(C1514n.f14137a);
    L24:
        return Boolean.TRUE;
    }
}
