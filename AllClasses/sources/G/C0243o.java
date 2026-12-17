package G;

import B.C0044m;
import k0.C1243c;
import o5.C1514n;

/* renamed from: G.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0243o extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2561a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ K.O f2562b;

    public /* synthetic */ C0243o(K.O r12, int r22) {
        this.f2561a = r22;
        this.f2562b = r12;
        super(1);
    }

    @Override // B5.c
    public final Object invoke(Object r32) {
        switch(this.f2561a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        long r02 = ((C1243c) r32).f12873a;
        this.f2562b.o();
        return C1514n.f14137a;
    L6:
        S.F r33 = (S.F) r32;
        return new C0044m(this.f2562b, 4);
    }
}
