package Q5;

import A.AbstractC0028w;
import C.y;
import L5.A;
import L5.AbstractC0284a0;
import L5.AbstractC0321z;
import L5.B;
import L5.C0318w;
import L5.C0319x;
import L5.F;
import L5.F0;
import L5.G0;
import L5.InterfaceC0302j0;
import L5.L;
import L5.L0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import o5.C1510j;
import s5.InterfaceC1690d;
import s5.InterfaceC1696j;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final y f5955a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final y f5956b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final y f5957c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final y f5958d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final C0319x f5959e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final C0319x f5960f = null;
    public static final C0319x g = null;

    static {
        f5955a = new y("CLOSED", 7);
        int r22 = 7;
        f5956b = new y("UNDEFINED", r22);
        f5957c = new y("REUSABLE_CLAIMED", r22);
        f5958d = new y("NO_THREAD_ELEMENTS", 7);
        f5959e = new C0319x(4, 0);
        f5960f = new C0319x(5, 0);
        g = new C0319x(6, 0);
    }

    public static final void a(int r12) {
        if (r12 < 1) goto L6;
        return;
    L6:
        throw new IllegalArgumentException(f5.f.q(r12, "Expected positive parallelism level, but got ").toString());
    }

    public static final Object b(r r42, long r52, B5.e r7) {
    L3:
        if (r42.f5997c >= r52) goto L5;
    L8:
        Object r02 = b.f5961a.get(r42);
        y r12 = f5955a;
        if (r02 == r12) goto L10;
        r r03 = (r) ((b) r02);
        if (r03 != null) goto L13;
        r03 = (r) r7.invoke(Long.valueOf(r42.f5997c + 1), r42);
    L15:
        AtomicReferenceFieldUpdater r13 = b.f5961a;
        if (r13.compareAndSet(r42, null, r03) == true) goto L18;
        if (r13.get(r42) == null) goto L15;
    L18:
        if (r42.d() == false) goto L13;
        r42.e();
    L13:
        r42 = r03;
        goto L3
    L10:
        return r12;
    L5:
        if (r42.d() == true) goto L8;
        return r42;
    }

    public static final r c(Object r12) {
        if (r12 == f5955a) goto L7;
        return (r) r12;
    L7:
        throw new IllegalStateException("Does not contain segment");
    }

    public static final void d(Throwable r42, InterfaceC1696j r52) {
        Iterator r02 = d.f5964a.iterator();
    L4:
        if (r02.hasNext() == true) goto L17;
        D5.b.i(r42, new e(r52));     // Catch: Throwable -> L16
    L14:
        Thread r53 = Thread.currentThread();
        r53.getUncaughtExceptionHandler().uncaughtException(r53, r42);
        return;
    L17:
        ((B) r02.next()).k(r42);     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        if (r42 != th) goto L11;
        Throwable r22 = r42;
    L12:
        Thread r12 = Thread.currentThread();
        r12.getUncaughtExceptionHandler().uncaughtException(r12, r22);
        goto L4
    L11:
        r22 = new RuntimeException("Exception while trying to handle coroutine exception", th);
        D5.b.i(r22, r42);
        goto L12
    }

    public static final boolean e(Object r12) {
        if (r12 != f5955a) goto L5;
        return true;
    L5:
        return false;
    }

    public static final Object f(Object r22, Object r32) {
        if (r22 != null) goto L5;
        return r32;
    L5:
        if ((r22 instanceof ArrayList) == false) goto L7;
        ((ArrayList) r22).add(r32);
        return r22;
    L7:
        ArrayList r02 = new ArrayList(4);
        r02.add(r22);
        r02.add(r32);
        return r02;
    }

    public static final void g(InterfaceC1696j r22, Object r32) {
        if (r32 != f5958d) goto L6;
        return;
    L6:
        if ((r32 instanceof v) == false) goto L12;
        v r33 = (v) r32;
        F0[] r23 = r33.f6003b;
        int r02 = r23.length - 1;
        if (r02 >= 0) goto L10;
        return;
    L10:
        F0 r24 = r23[r02];
        kotlin.jvm.internal.l.d(null);
        Object r25 = r33.f6002a[r02];
        throw null;
    L12:
        Object r26 = r22.fold(null, f5960f);
        kotlin.jvm.internal.l.e(r26, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        AbstractC0028w.s(r26);
        throw null;
    }

    public static final void h(Object r6, InterfaceC1690d r7) {
        if ((r7 instanceof f) == false) goto L46;
        f r72 = (f) r7;
        Throwable r02 = C1510j.a(r6);
        if (r02 != null) goto L7;
        Object r12 = r6;
    L8:
        AbstractC0321z r03 = r72.f5967d;
        InterfaceC1690d r22 = r72.f5968e;
        if (j(r03, r22.getContext()) == false) goto L11;
        r72.f5969f = r12;
        r72.f3563c = 1;
        i(r03, r22.getContext(), r72);
        return;
    L11:
        AbstractC0284a0 r04 = G0.a();
        if (r04.o() == false) goto L14;
        r72.f5969f = r12;
        r72.f3563c = 1;
        r04.f(r72);
        return;
    L14:
        r04.n(true);
        InterfaceC0302j0 r13 = (InterfaceC0302j0) r22.getContext().get(A.f3530b);     // Catch: Throwable -> L20
        if (r13 != null) goto L18;
    L22:
        Object r14 = r72.f5970l;     // Catch: Throwable -> L20
        InterfaceC1696j r32 = r22.getContext();     // Catch: Throwable -> L20
        Object r15 = n(r32, r14);     // Catch: Throwable -> L20
        if (r15 == f5958d) goto L26;
        L0 r52 = F.F(r22, r32, r15);     // Catch: Throwable -> L20
    L48:
        r22.resumeWith(r6);     // Catch: Throwable -> L35
        if (r52 != null) goto L30;
    L31:
        g(r32, r15);     // Catch: Throwable -> L20
    L33:
        if (r04.q() == true) goto L33;
    L34:
        r04.e(true);
        return;
    L30:
        if (r52.b0() == false) goto L33;
    L35:
        th = move-exception;
        if (r52 != null) goto L38;
    L39:
        g(r32, r15);     // Catch: Throwable -> L20
    L40:
        throw th;     // Catch: Throwable -> L20
    L38:
        if (r52.b0() == false) goto L40;
    L26:
        r52 = null;
        goto L48
    L18:
        if (r13.isActive() == true) goto L22;
        r72.resumeWith(K2.h.s(r13.getCancellationException()));     // Catch: Throwable -> L20
    L20:
        th = move-exception;
        r72.g(th);     // Catch: Throwable -> L43
    L43:
        th = move-exception;
        r04.e(true);
        throw th;
    L7:
        r12 = new C0318w(r02, false);
        goto L8
    L46:
        r7.resumeWith(r6);
    }

    public static final void i(AbstractC0321z r12, InterfaceC1696j r22, Runnable r32) {
        r12.dispatch(r22, r32);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        throw new L(th, r12, r22);
    }

    public static final boolean j(AbstractC0321z r22, InterfaceC1696j r32) {
        return r22.isDispatchNeeded(r32);
    L4:
        th = move-exception;
        throw new L(th, r22, r32);
    }

    public static final long k(String r42, long r52, long r7, long r9) {
        int r02 = t.f5999a;
        String r03 = System.getProperty(r42);     // Catch: SecurityException -> L5
    L6:
        if (r03 == null) goto L22;
        Long r53 = K5.m.k0(r03);
        if (r53 == null) goto L19;
        long r22 = r53.longValue();
        if (r7 > r22) goto L17;
        if (r22 > r9) goto L17;
        return r22;
    L17:
        throw new IllegalStateException(("System property '" + r42 + "' should be in range " + r7 + ".." + r9 + ", but is '" + r22 + '\'').toString());
    L19:
        throw new IllegalStateException(("System property '" + r42 + "' has unrecognized value '" + r03 + '\'').toString());
    L22:
        return r52;
    L5:
        r03 = null;
        goto L6
    }

    public static int l(int r7, int r8, String r9) {
        if ((r8 & 8) == 0) goto L5;
        int r82 = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
    L7:
        return (int) k(r9, r7, 1, r82);
    L5:
        r82 = 2097150;
        goto L7
    }

    public static final Object m(InterfaceC1696j r22) {
        Object r23 = r22.fold(0, f5959e);
        kotlin.jvm.internal.l.d(r23);
        return r23;
    }

    public static final Object n(InterfaceC1696j r12, Object r22) {
        if (r22 != null) goto L5;
        r22 = m(r12);
    L5:
        if (r22 != 0) goto L8;
        return f5958d;
    L8:
        if ((r22 instanceof Integer) == true) goto L10;
        AbstractC0028w.s(r22);
        throw null;
    L10:
        return r12.fold(new v(((Number) r22).intValue(), r12), g);
    }
}
