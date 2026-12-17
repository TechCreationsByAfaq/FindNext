package K;

import A.AbstractC0028w;
import B0.InterfaceC0063m;
import java.util.ArrayList;
import java.util.List;
import p5.C1554t;

/* loaded from: classes.dex */
public final class J implements B0.F {

    /* renamed from: a, reason: collision with root package name */
    public static final J f3184a = null;

    static {
        f3184a = new J();
    }

    @Override // B0.F
    public final /* synthetic */ int c(InterfaceC0063m r12, List r22, int r32) {
        return AbstractC0028w.e(this, r12, r22, r32);
    }

    @Override // B0.F
    public final /* synthetic */ int d(InterfaceC0063m r12, List r22, int r32) {
        return AbstractC0028w.h(this, r12, r22, r32);
    }

    @Override // B0.F
    public final /* synthetic */ int e(InterfaceC0063m r12, List r22, int r32) {
        return AbstractC0028w.k(this, r12, r22, r32);
    }

    @Override // B0.F
    public final B0.G i(B0.H r7, List r8, long r9) {
        ArrayList r02 = new ArrayList(r8.size());
        int r12 = r8.size();
        int r22 = 0;
        Integer r32 = 0;
        int r42 = 0;
    L3:
        if (r42 >= r12) goto L5;
        r02.add(((B0.E) r8.get(r42)).a(r9));
        r42 = r42 + 1;
        goto L3
    L5:
        int r82 = r02.size();
        int r92 = 0;
        Integer r10 = r32;
    L6:
        if (r92 >= r82) goto L8;
        r10 = Integer.valueOf(Math.max(r10.intValue(), ((B0.O) r02.get(r92)).f423a));
        r92 = r92 + 1;
        goto L6
    L8:
        int r83 = r10.intValue();
        int r93 = r02.size();
    L9:
        if (r22 >= r93) goto L12;
        r32 = Integer.valueOf(Math.max(r32.intValue(), ((B0.O) r02.get(r22)).f424b));
        r22 = r22 + 1;
        goto L9
    L12:
        return r7.i(r83, r32.intValue(), C1554t.f14915a, new B0.S(1, r02));
    }

    @Override // B0.F
    public final /* synthetic */ int j(InterfaceC0063m r12, List r22, int r32) {
        return AbstractC0028w.b(this, r12, r22, r32);
    }
}
