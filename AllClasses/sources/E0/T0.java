package E0;

import D0.AbstractC0124f;
import I.C0258e;
import S.C0464d;
import t5.EnumC1740a;
import u5.AbstractC1783c;

/* loaded from: classes.dex */
public abstract class T0 {

    /* renamed from: a, reason: collision with root package name */
    public static final S.R0 f1937a = null;

    static {
        f1937a = new S.R0(Z.f1974I);
    }

    public static final void a(I.x r42, C0258e r52, AbstractC1783c r6) {
        if ((r6 instanceof R0) == false) goto L7;
        R0 r02 = (R0) r6;
        int r12 = r02.f1932b;
        if ((r12 & Integer.MIN_VALUE) == 0) goto L7;
        r02.f1932b = r12 - Integer.MIN_VALUE;
    L8:
        Object r62 = r02.f1931a;
        EnumC1740a r13 = EnumC1740a.f15587a;
        int r14 = r02.f1932b;
        if (r14 == 0) goto L15;
        if (r14 != 1) goto L12;
        K2.h.R(r62);
        throw new I0.f();
    L12:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L15:
        K2.h.R(r62);
        if (r42.f11168a.f11180r == false) goto L24;
        D0.j0 r63 = AbstractC0124f.w(r42);
        a0.d r43 = (a0.d) AbstractC0124f.v(r42).f1082z;
        r43.getClass();
        if (C0464d.N(r43, f1937a) != null) goto L22;
        r02.f1932b = 1;
        b(r63, r52, r02);
        return;
    L22:
        throw new ClassCastException();
    L24:
        throw new IllegalArgumentException("establishTextInputSession called from an unattached node");
    L7:
        r02 = new R0(r6);
        goto L8
    }

    public static final void b(D0.j0 r42, C0258e r52, AbstractC1783c r6) {
        if ((r6 instanceof S0) == false) goto L7;
        S0 r02 = (S0) r6;
        int r12 = r02.f1935b;
        if ((r12 & Integer.MIN_VALUE) == 0) goto L7;
        r02.f1935b = r12 - Integer.MIN_VALUE;
    L8:
        Object r62 = r02.f1934a;
        EnumC1740a r13 = EnumC1740a.f15587a;
        int r14 = r02.f1935b;
        if (r14 == 0) goto L19;
        if (r14 != 1) goto L12;
        K2.h.R(r62);
        throw new I0.f();
    L12:
        if (r14 != 2) goto L14;
        K2.h.R(r62);
        throw new I0.f();
    L14:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L19:
        K2.h.R(r62);
        r02.f1935b = 1;
        ((B) r42).L(r52, r02);
        return;
    L7:
        r02 = new S0(r6);
        goto L8
    }
}
