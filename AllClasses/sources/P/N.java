package P;

import D0.AbstractC0124f;
import l0.C1292u;
import l0.InterfaceC1293v;

/* loaded from: classes.dex */
public final class N implements InterfaceC1293v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f4928a;

    public /* synthetic */ N(Object r12) {
        this.f4928a = r12;
    }

    public long a() {
        P r02 = (P) this.f4928a;
        long r12 = ((G0) r02.f4937x.f4928a).f4870c;
        if (r12 != 16) goto L12;
        D0 r13 = (D0) AbstractC0124f.i(r02, F0.f4823b);
        if (r13 == null) goto L11;
        long r14 = r13.f4804a;
        if (r14 == 16) goto L11;
        return r14;
    L11:
        return ((C1292u) AbstractC0124f.i(r02, M.f4922a)).f13072a;
    L12:
        return r12;
    }
}
