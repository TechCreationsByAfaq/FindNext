package K;

import k0.C1243c;
import o5.C1514n;
import u.C1762o;

/* loaded from: classes.dex */
public final class B extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: b, reason: collision with root package name */
    public static final B f3160b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final B f3161c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final B f3162d = null;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3163a;

    static {
        f3160b = new B(1, 0);
        f3161c = new B(1, 1);
        f3162d = new B(1, 2);
    }

    public /* synthetic */ B(int r12, int r22) {
        this.f3163a = r22;
        super(r12);
    }

    @Override // B5.c
    public final Object invoke(Object r42) {
        switch(this.f3163a) {
            case 0: goto L8;
            case 1: goto L6;
            default: goto L4;
        };
    L4:
        S0.B r43 = (S0.B) r42;
        return C1514n.f14137a;
    L6:
        C1762o r44 = (C1762o) r42;
        return new C1243c(I2.b.j(r44.f15806a, r44.f15807b));
    L8:
        long r02 = ((C1243c) r42).f12873a;
        if (I2.b.I(r02) == false) goto L12;
        return new C1762o(C1243c.d(r02), C1243c.e(r02));
    L12:
        return G.f3176a;
    }
}
