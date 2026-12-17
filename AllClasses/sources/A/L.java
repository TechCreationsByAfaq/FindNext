package A;

import e0.InterfaceC1004o;
import o5.C1514n;

/* loaded from: classes.dex */
public final class L extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ U.d f42b;

    public /* synthetic */ L(int r12, U.d r22) {
        this.f41a = r12;
        this.f42b = r22;
        super(1);
    }

    @Override // B5.c
    public final Object invoke(Object r42) {
        switch(this.f41a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        U.d r02 = this.f42b;
        r02.b((InterfaceC1004o) r42);
        return Boolean.TRUE;
    L6:
        B0.N r43 = (B0.N) r42;
        U.d r44 = this.f42b;
        int r03 = r44.f6956c;
        if (r03 <= 0) goto L12;
        Object[] r45 = r44.f6954a;
        int r12 = 0;
    L9:
        ((B0.G) r45[r12]).q();
        r12 = r12 + 1;
        if (r12 < r03) goto L9;
    L12:
        return C1514n.f14137a;
    }
}
