package P5;

import O5.InterfaceC0382h;
import kotlin.jvm.internal.A;
import s5.AbstractC1693g;
import s5.C1697k;
import s5.InterfaceC1690d;
import s5.InterfaceC1696j;
import t5.EnumC1740a;
import u5.AbstractC1781a;

/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static final InterfaceC1690d[] f5607a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final C.y f5608b = null;

    static {
        f5607a = new InterfaceC1690d[0];
        f5608b = new C.y("NULL", 7);
    }

    public static /* synthetic */ InterfaceC0382h a(q r12, M5.d r22, int r32, N5.a r42, int r52) {
        InterfaceC1696j r23 = r22;
        if ((r52 & 1) == 0) goto L6;
        r23 = C1697k.f15469a;
    L6:
        if ((r52 & 2) == 0) goto L9;
        r32 = -3;
    L9:
        if ((r52 & 4) == 0) goto L12;
        r42 = N5.a.f4295a;
    L12:
        return r12.j(r23, r32, r42);
    }

    public static final Object b(InterfaceC1696j r22, Object r32, Object r42, B5.e r52, InterfaceC1690d r6) {
        Object r43 = Q5.a.n(r22, r42);
        x r02 = new x(r6, r22);     // Catch: Throwable -> L6
        if ((r52 instanceof AbstractC1781a) == true) goto L8;
        Object r33 = AbstractC1693g.T(r52, r32, r02);     // Catch: Throwable -> L6
    L9:
        Q5.a.g(r22, r43);
        if (r33 != EnumC1740a.f15587a) goto L12;
        kotlin.jvm.internal.l.g(r6, "frame");
    L12:
        return r33;
    L8:
        A.d(2, r52);     // Catch: Throwable -> L6
        r33 = r52.invoke(r32, r02);     // Catch: Throwable -> L6
    L6:
        th = move-exception;
        Q5.a.g(r22, r43);
        throw th;
    }
}
