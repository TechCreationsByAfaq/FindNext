package G;

import k0.C1243c;
import o5.C1514n;
import x0.AbstractC1925n;
import x0.C1927p;

/* renamed from: G.a0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0228a0 extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2416a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f0 f2417b;

    public /* synthetic */ C0228a0(f0 r12, int r22) {
        this.f2416a = r22;
        this.f2417b = r12;
        super(1);
    }

    @Override // B5.c
    public final Object invoke(Object r42) {
        switch(this.f2416a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        C1927p r43 = (C1927p) r42;
        long r02 = AbstractC1925n.h(r43, false);
        this.f2417b.d(r02);
        r43.a();
        return C1514n.f14137a;
    L6:
        long r03 = ((C1243c) r42).f12873a;
        this.f2417b.b(r03);
        return C1514n.f14137a;
    }
}
