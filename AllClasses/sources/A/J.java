package A;

import java.util.List;
import o5.C1514n;
import p5.AbstractC1546l;
import x0.C1921j;

/* loaded from: classes.dex */
public final class J extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.x f38b;

    public /* synthetic */ J(kotlin.jvm.internal.x r12, int r22) {
        this.f37a = r22;
        this.f38b = r12;
        super(1);
    }

    @Override // B5.c
    public final Object invoke(Object r42) {
        C1514n r02 = C1514n.f14137a;
        kotlin.jvm.internal.x r12 = this.f38b;
        switch(this.f37a) {
            case 0: goto L21;
            case 1: goto L19;
            case 2: goto L13;
            default: goto L4;
        };
    L4:
        C1921j r43 = (C1921j) r42;
        Object r03 = r12.f12981a;
        if (r03 == null) goto L7;
    L9:
        if (r03 == null) goto L12;
        r43.getClass();
    L12:
        return Boolean.TRUE;
    L7:
        if (r43.f16742s == false) goto L9;
        r12.f12981a = r43;
        goto L12
    L13:
        D0.t0 r44 = (D0.t0) r42;
        kotlin.jvm.internal.l.e(r44, "null cannot be cast to non-null type androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode");
        B.z r45 = ((B.T) r44).f324s;
        List r04 = (List) r12.f12981a;
        if (r04 == null) goto L16;
        r04.add(r45);
    L17:
        r12.f12981a = r04;
        return D0.s0.f1314b;
    L16:
        r04 = AbstractC1546l.f0(new B.z[]{r45});
        goto L17
    L19:
        r12.f12981a = (B0.O) r42;
        return r02;
    L21:
        r12.f12981a = (B0.O) r42;
        return r02;
    }
}
