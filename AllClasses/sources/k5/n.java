package K5;

import L5.A;
import L5.InterfaceC0302j0;
import L5.InterfaceC0313q;
import L5.v0;
import P5.t;
import Q5.q;
import S.C0464d;
import S.C0488p;
import a2.AbstractC0567d0;
import a2.W2;
import a2.X0;
import e0.InterfaceC1006q;
import java.io.Serializable;
import o5.C1507g;
import o5.C1514n;
import s5.InterfaceC1694h;
import s5.InterfaceC1695i;

/* loaded from: classes.dex */
public final /* synthetic */ class n implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3510a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3511b;

    public /* synthetic */ n(int r12, Serializable r22) {
        this.f3510a = r12;
        this.f3511b = r22;
    }

    @Override // B5.e
    public final Object invoke(Object r42, Object r52) {
        switch(this.f3510a) {
            case 0: goto L38;
            case 1: goto L12;
            case 2: goto L10;
            case 3: goto L8;
            case 4: goto L6;
            default: goto L4;
        };
    L4:
        ((Integer) r52).getClass();
        int r53 = C0464d.W(1);
        W2.h((InterfaceC1006q) this.f3511b, (C0488p) r42, r53);
        return C1514n.f14137a;
    L6:
        ((Integer) r52).getClass();
        int r54 = C0464d.W(7);
        X0.e((a0.a) this.f3511b, (C0488p) r42, r54);
        return C1514n.f14137a;
    L8:
        ((Integer) r52).getClass();
        int r55 = C0464d.W(1);
        AbstractC0567d0.a((String) this.f3511b, (C0488p) r42, r55);
        return C1514n.f14137a;
    L10:
        ((Integer) r52).getClass();
        int r56 = C0464d.W(1);
        I2.b.k((B5.a) this.f3511b, (C0488p) r42, r56);
        return C1514n.f14137a;
    L12:
        int r02 = ((Integer) r42).intValue();
        InterfaceC1694h r57 = (InterfaceC1694h) r52;
        InterfaceC1695i r43 = r57.getKey();
        InterfaceC1694h r12 = ((t) this.f3511b).f5643b.get(r43);
        if (r43 == A.f3530b) goto L17;
        if (r57 == r12) goto L16;
        int r44 = Integer.MIN_VALUE;
    L31:
        return Integer.valueOf(r44);
    L16:
        r44 = r02 + 1;
        goto L31
    L17:
        InterfaceC0302j0 r13 = (InterfaceC0302j0) r12;
        InterfaceC0302j0 r58 = (InterfaceC0302j0) r57;
    L18:
        InterfaceC0302j0 r45 = null;
        if (r58 == null) goto L20;
        if (r58 == r13) goto L25;
        if ((r58 instanceof q) == false) goto L25;
        InterfaceC0313q r59 = (InterfaceC0313q) v0.f3648b.get((q) r58);
        if (r59 == null) goto L37;
        r45 = r59.getParent();
    L37:
        r58 = r45;
    L25:
        if (r58 != r13) goto L33;
        if (r13 == null) goto L29;
        r02 = r02 + 1;
    L29:
        r44 = r02;
        goto L31
    L33:
        throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + r58 + ", expected child of " + r13 + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
    L20:
        r58 = null;
        goto L25
    L38:
        CharSequence r46 = (CharSequence) r42;
        int r510 = ((Integer) r52).intValue();
        kotlin.jvm.internal.l.g(r46, "$this$DelimitedRangesSequence");
        int r47 = f.s0(r46, (char[]) this.f3511b, r510, false);
        if (r47 >= 0) goto L42;
        return null;
    L42:
        return new C1507g(Integer.valueOf(r47), 1);
    }

    public /* synthetic */ n(Object r12, int r22, int r32) {
        this.f3510a = r32;
        this.f3511b = r12;
    }
}
