package C;

import d4.AbstractC0984a;
import s5.C1697k;
import x.EnumC1865P;

/* loaded from: classes.dex */
public abstract class S {

    /* renamed from: a, reason: collision with root package name */
    public static final float f783a = 0.0f;

    /* renamed from: b, reason: collision with root package name */
    public static final E f784b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final P f785c = null;

    static {
        f783a = 56;
        y.m r7 = y.m.f17033a;
        O r8 = new O();
        L5.F.b(C1697k.f15469a);
        f784b = new E(0, 0, 0, 0, 0, r7, r8);
        f785c = new P();
    }

    public static final long a(E r7, int r8) {
        long r12 = ((r8 * (r7.f707c + r7.f706b)) + (-r7.f710f)) + r7.f708d;
        EnumC1865P r82 = EnumC1865P.f16472b;
        EnumC1865P r02 = r7.f709e;
        long r32 = r7.a();
        if (r02 != r82) goto L6;
        long r33 = r32 >> 32;
    L5:
        int r83 = (int) r33;
        r7.f715m.getClass();
        return AbstractC0984a.q(r12 - (r83 - AbstractC0984a.w(0, 0, r83)), 0);
    L6:
        r33 = r32 & 4294967295L;
        goto L5
    }
}
