package L5;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import o5.C1510j;
import o5.C1514n;
import p5.C1553s;
import s5.AbstractC1687a;
import s5.AbstractC1693g;
import s5.C1691e;
import s5.C1697k;
import s5.InterfaceC1690d;
import s5.InterfaceC1692f;
import s5.InterfaceC1694h;
import s5.InterfaceC1695i;
import s5.InterfaceC1696j;
import t5.EnumC1740a;
import u5.AbstractC1781a;
import u5.AbstractC1783c;
import u5.AbstractC1789i;
import u5.InterfaceC1784d;

/* loaded from: classes.dex */
public abstract class F {

    /* renamed from: a, reason: collision with root package name */
    public static final C.y f3541a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final C.y f3542b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final C.y f3543c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final C.y f3544d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final C.y f3545e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final C.y f3546f = null;
    public static final C.y g = null;

    /* renamed from: h, reason: collision with root package name */
    public static final C.y f3547h = null;

    /* renamed from: i, reason: collision with root package name */
    public static final U f3548i = null;
    public static final U j = null;

    static {
        f3541a = new C.y("RESUME_TOKEN", 7);
        int r22 = 7;
        f3542b = new C.y("REMOVED_TASK", r22);
        f3543c = new C.y("CLOSED_EMPTY", r22);
        int r23 = 7;
        f3544d = new C.y("COMPLETING_ALREADY", r23);
        f3545e = new C.y("COMPLETING_WAITING_CHILDREN", r23);
        f3546f = new C.y("COMPLETING_RETRY", r23);
        g = new C.y("TOO_LATE_TO_CANCEL", r23);
        f3547h = new C.y("SEALED", r23);
        f3548i = new U(false);
        j = new U(true);
    }

    public static final void A(C0309n r22, InterfaceC1690d r32, boolean r42) {
        Object r02 = C0309n.f3617l.get(r22);
        Throwable r12 = r22.d(r02);
        if (r12 == null) goto L5;
        Object r23 = K2.h.s(r12);
    L6:
        if (r42 == false) goto L22;
        kotlin.jvm.internal.l.e(r32, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>");
        Q5.f r33 = (Q5.f) r32;
        InterfaceC1690d r43 = r33.f5968e;
        InterfaceC1696j r03 = r43.getContext();
        Object r34 = Q5.a.n(r03, r33.f5970l);
        if (r34 == Q5.a.f5958d) goto L10;
        L0 r13 = F(r43, r03, r34);
    L24:
        r43.resumeWith(r23);     // Catch: Throwable -> L16
        if (r13 != null) goto L14;
    L15:
        Q5.a.g(r03, r34);
        return;
    L14:
        if (r13.b0() == true) goto L15;
        return;
    L16:
        th = move-exception;
        if (r13 != null) goto L19;
    L20:
        Q5.a.g(r03, r34);
    L21:
        throw th;
    L19:
        if (r13.b0() == false) goto L21;
    L10:
        r13 = null;
        goto L24
    L22:
        r32.resumeWith(r23);
        return;
    L5:
        r23 = r22.e(r02);
        goto L6
    }

    public static final Object B(InterfaceC1696j r6, B5.e r7) {
        Thread r02 = Thread.currentThread();
        InterfaceC1695i r12 = C1691e.f15463a;
        InterfaceC1692f r22 = (InterfaceC1692f) r6.get(r12);
        C1697k r32 = C1697k.f15469a;
        if (r22 != null) goto L10;
        AbstractC0284a0 r23 = G0.a();
        InterfaceC1696j r62 = k(r32, r6.plus(r23), true);
        S5.e r33 = P.f3565a;
        if (r62 != r33) goto L7;
    L17:
        C0297h r13 = new C0297h(r62, r02, r23);
        r13.Z(E.f3536a, r13, r7);
        AbstractC0284a0 r72 = r13.f3604e;
        if (r72 == null) goto L46;
        int r03 = AbstractC0284a0.f3580d;
        r72.n(false);
    L46:
    L24:
        th = move-exception;
        if (r72 == null) goto L45;
        int r14 = AbstractC0284a0.f3580d;
        r72.e(false);
    L45:
        throw th;
    L21:
        if (Thread.interrupted() == true) goto L41;
        if (r72 == null) goto L26;
        long r24 = r72.p();     // Catch: Throwable -> L24
    L28:
        if (r13.H() == true) goto L31;
        LockSupport.parkNanos(r13, r24);     // Catch: Throwable -> L24
        goto L46
    L31:
        if (r72 == null) goto L33;
        int r04 = AbstractC0284a0.f3580d;
        r72.e(false);
    L33:
        Object r63 = E(v0.f3647a.get(r13));
        if ((r63 instanceof C0318w) == false) goto L36;
        C0318w r73 = (C0318w) r63;
    L37:
        if (r73 != null) goto L40;
        return r63;
    L40:
        throw r73.f3650a;
    L36:
        r73 = null;
        goto L37
    L26:
        r24 = Long.MAX_VALUE;
        goto L28
    L41:
        InterruptedException r05 = new InterruptedException();     // Catch: Throwable -> L24
        r13.q(r05);     // Catch: Throwable -> L24
        throw r05;     // Catch: Throwable -> L24
    L7:
        if (r62.get(r12) != null) goto L17;
        r62 = r62.plus(r33);
        goto L17
    L10:
        if ((r22 instanceof AbstractC0284a0) == false) goto L12;
        AbstractC0284a0 r25 = (AbstractC0284a0) r22;
    L12:
        r23 = (AbstractC0284a0) G0.f3551a.get();
        r62 = k(r32, r6, true);
        S5.e r34 = P.f3565a;
        if (r62 == r34) goto L17;
        if (r62.get(r12) != null) goto L17;
        r62 = r62.plus(r34);
        goto L17
    }

    public static final Object C(I0 r42, B5.e r52) {
        r(r42, true, new T(m(r42.f5995d.getContext()).d(r42.f3554e, r42, r42.f3579c), 0));
    L6:
        th = move-exception;
        Object r53 = new C0318w(th, false);
    L11:
        EnumC1740a r02 = EnumC1740a.f15587a;
        if (r53 == r02) goto L36;
        Object r12 = r42.K(r53);
        if (r12 != f3545e) goto L18;
        return r02;
    L18:
        if ((r12 instanceof C0318w) == false) goto L29;
        Throwable r03 = ((C0318w) r12).f3650a;
        if ((r03 instanceof H0) == true) goto L22;
        throw r03;
    L22:
        if (((H0) r03).f3553a == r42) goto L24;
        throw r03;
    L24:
        if ((r53 instanceof C0318w) == false) goto L31;
        throw ((C0318w) r53).f3650a;
    L31:
        return r53;
    L29:
        r53 = E(r12);
        goto L31
    L36:
        return r02;
    L4:
        if ((r52 instanceof AbstractC1781a) == true) goto L8;
        r53 = AbstractC1693g.T(r52, r42, r42);     // Catch: Throwable -> L6
    L32:
        goto L11
    L8:
        kotlin.jvm.internal.A.d(2, r52);     // Catch: Throwable -> L6
        r53 = r52.invoke(r42, r42);     // Catch: Throwable -> L6
        goto L32
    }

    public static final String D(InterfaceC1690d r32) {
        if ((r32 instanceof Q5.f) == false) goto L16;
        return ((Q5.f) r32).toString();
    L16:
        Object r12 = r32 + '@' + n(r32);     // Catch: Throwable -> L8
    L11:
        if (C1510j.a(r12) == null) goto L15;
        r12 = r32.getClass().getName() + '@' + n(r32);
    L15:
        return (String) r12;
    L8:
        th = move-exception;
        r12 = K2.h.s(th);
        goto L11
    }

    public static final Object E(Object r12) {
        if ((r12 instanceof C0298h0) == false) goto L5;
        C0298h0 r02 = (C0298h0) r12;
    L6:
        if (r02 == null) goto L12;
        InterfaceC0296g0 r03 = r02.f3605a;
        if (r03 != null) goto L11;
        return r12;
    L11:
        return r03;
    L12:
        return r12;
    L5:
        r02 = null;
        goto L6
    }

    public static final L0 F(InterfaceC1690d r22, InterfaceC1696j r32, Object r42) {
        L0 r12 = null;
        if ((r22 instanceof InterfaceC1784d) == true) goto L6;
        return null;
    L6:
        if (r32.get(M0.f3562a) == null) goto L19;
        InterfaceC1784d r23 = (InterfaceC1784d) r22;
    L9:
        if ((r23 instanceof M) == true) goto L17;
        r23 = r23.getCallerFrame();
        if (r23 == null) goto L17;
        if ((r23 instanceof L0) == false) goto L9;
        r12 = (L0) r23;
    L17:
        if (r12 == null) goto L19;
        r12.d0(r32, r42);
    L19:
        return r12;
    }

    public static final Object G(InterfaceC1696j r42, B5.e r52, InterfaceC1690d r6) {
        byte r02 = 0;
        InterfaceC1696j r12 = r6.getContext();
        if (((Boolean) r42.fold(Boolean.FALSE, new C0319x(r02, r02))).booleanValue() == true) goto L5;
        InterfaceC1696j r43 = r12.plus(r42);
    L6:
        j(r43);
        if (r43 != r12) goto L9;
        Q5.q r03 = new Q5.q(r6, r43);
        Object r44 = T3.A.I(r03, r03, r52);
    L33:
        EnumC1740a r53 = EnumC1740a.f15587a;
        return r44;
    L9:
        C1691e r22 = C1691e.f15463a;
        if (kotlin.jvm.internal.l.c(r43.get(r22), r12.get(r22)) == false) goto L17;
        L0 r04 = new L0(r6, r43);
        InterfaceC1696j r62 = r04.f3579c;
        Object r45 = Q5.a.n(r62, null);
        Object r54 = T3.A.I(r04, r04, r52);     // Catch: Throwable -> L14
        Q5.a.g(r62, r45);
        r44 = r54;
    L14:
        th = move-exception;
        Q5.a.g(r62, r45);
        throw th;
    L17:
        M r13 = new M(r6, r43);
        InterfaceC1690d r46 = AbstractC1693g.H(AbstractC1693g.u(r52, r13, r13));     // Catch: Throwable -> L35
        Q5.a.h(C1514n.f14137a, r46);     // Catch: Throwable -> L35
    L19:
        AtomicIntegerFieldUpdater r47 = M.f3561e;
        int r55 = r47.get(r13);
        if (r55 != 0) goto L22;
        if (r47.compareAndSet(r13, 0, 1) == false) goto L19;
        r44 = EnumC1740a.f15587a;
        goto L33
    L22:
        if (r55 != 2) goto L29;
        r44 = E(v0.f3647a.get(r13));
        if ((r44 instanceof C0318w) == false) goto L33;
        throw ((C0318w) r44).f3650a;
    L29:
        throw new IllegalStateException("Already suspended");
    L35:
        th = th;
        if ((th instanceof L) == false) goto L39;
        th = ((L) th).f3559a;
    L39:
        r13.resumeWith(K2.h.s(th));
        throw th;
    L5:
        r43 = k(r12, r42, false);
        goto L6
    }

    public static final Object H(long r22, B5.e r42, AbstractC1783c r52) {
        if (r22 <= 0) goto L7;
        Object r23 = C(new I0(r22, r52), r42);
        EnumC1740a r32 = EnumC1740a.f15587a;
        return r23;
    L7:
        throw new H0("Timed out immediately", null);
    }

    public static final Object I(long r7, B5.e r9, AbstractC1783c r10) {
        if ((r10 instanceof J0) == false) goto L7;
        J0 r02 = (J0) r10;
        int r12 = r02.f3557c;
        if ((r12 & Integer.MIN_VALUE) == 0) goto L7;
        r02.f3557c = r12 - Integer.MIN_VALUE;
    L8:
        Object r102 = r02.f3556b;
        EnumC1740a r13 = EnumC1740a.f15587a;
        int r22 = r02.f3557c;
        if (r22 == 0) goto L18;
        if (r22 != 1) goto L17;
        kotlin.jvm.internal.x r72 = r02.f3555a;
        K2.h.R(r102);     // Catch: H0 -> L14
    L25:
        return r102;
    L14:
        e = e;
    L29:
        if (e.f3553a != r72.f12981a) goto L31;
        return null;
    L31:
        throw e;
    L17:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L18:
        K2.h.R(r102);
        if (r7 > 0) goto L21;
        return null;
    L21:
        kotlin.jvm.internal.x r103 = new kotlin.jvm.internal.x();
        r02.f3555a = r103;     // Catch: H0 -> L26
        r02.f3557c = 1;     // Catch: H0 -> L26
        I0 r23 = new I0(r7, r02);     // Catch: H0 -> L26
        r103.f12981a = r23;     // Catch: H0 -> L26
        r102 = C(r23, r9);     // Catch: H0 -> L26
        if (r102 != r13) goto L25;
        return r13;
    L26:
        e = e;
        r72 = r103;
    L7:
        r02 = new J0(r10);
        goto L8
    }

    public static C0316u a() {
        C0316u r02 = new C0316u(true);
        r02.F(null);
        return r02;
    }

    public static final Q5.c b(InterfaceC1696j r32) {
        if (r32.get(A.f3530b) != null) goto L7;
        r32 = r32.plus(new C0306l0(null));
    L7:
        return new Q5.c(r32);
    }

    public static E0 c() {
        return new E0(null);
    }

    public static J d(D r32, B5.e r42) {
        C1697k r02 = C1697k.f15469a;
        E r12 = E.f3536a;
        InterfaceC1696j r33 = y(r32, r02);
        E r03 = E.f3536a;
        J r04 = new J(r33, true);
        r04.Z(r12, r04, r42);
        return r04;
    }

    public static final Object e(I[] r8, AbstractC1789i r9) {
        if (r8.length == 0) goto L5;
        C0291e r12 = new C0291e(r8);
        C0309n r22 = new C0309n(1, AbstractC1693g.H(r9));
        r22.s();
        int r92 = r8.length;
        C0287c[] r32 = new C0287c[r92];
        int r42 = 0;
        int r52 = 0;
    L7:
        if (r52 >= r92) goto L9;
        I r6 = r8[r52];
        r6.start();
        C0287c r7 = new C0287c(r12, r22);
        r7.f3587f = r(r6, true, r7);
        r32[r52] = r7;
        r52 = r52 + 1;
        goto L7
    L9:
        C0289d r82 = new C0289d(r32);
    L10:
        if (r42 >= r92) goto L13;
        C0287c r13 = r32[r42];
        r13.getClass();
        C0287c.f3585m.set(r13, r82);
        r42 = r42 + 1;
        goto L10
    L13:
        if ((C0309n.f3617l.get(r22) instanceof A0) == true) goto L15;
        r82.b();
    L16:
        Object r83 = r22.r();
        EnumC1740a r93 = EnumC1740a.f15587a;
        return r83;
    L15:
        r22.v(r82);
        goto L16
    L5:
        return C1553s.f14914a;
    }

    public static final void f(D r22, CancellationException r32) {
        InterfaceC0302j0 r02 = (InterfaceC0302j0) r22.d().get(A.f3530b);
        if (r02 == null) goto L7;
        r02.cancel(r32);
        return;
    L7:
        throw new IllegalStateException(("Scope cannot be cancelled because it does not have a job: " + r22).toString());
    }

    public static final Object g(InterfaceC0302j0 r12, AbstractC1789i r22) {
        r12.cancel(null);
        Object r13 = r12.join(r22);
        if (r13 != EnumC1740a.f15587a) goto L6;
        return r13;
    L6:
        return C1514n.f14137a;
    }

    public static final Object h(B5.e r22, InterfaceC1690d r32) {
        Q5.q r02 = new Q5.q(r32, r32.getContext());
        Object r23 = T3.A.I(r02, r02, r22);
        EnumC1740a r33 = EnumC1740a.f15587a;
        return r23;
    }

    public static final Object i(long r42, InterfaceC1690d r6) {
        C1514n r12 = C1514n.f14137a;
        if (r42 > 0) goto L5;
        return r12;
    L5:
        C0309n r02 = new C0309n(1, AbstractC1693g.H(r6));
        r02.s();
        if (r42 >= Long.MAX_VALUE) goto L8;
        m(r02.f3620e).c(r42, r02);
    L8:
        Object r43 = r02.r();
        if (r43 != EnumC1740a.f15587a) goto L11;
        return r43;
    L11:
        return r12;
    }

    public static final void j(InterfaceC1696j r12) {
        InterfaceC0302j0 r13 = (InterfaceC0302j0) r12.get(A.f3530b);
        if (r13 != null) goto L5;
        return;
    L5:
        if (r13.isActive() == false) goto L8;
        return;
    L8:
        throw r13.getCancellationException();
    }

    public static final InterfaceC1696j k(InterfaceC1696j r42, InterfaceC1696j r52, boolean r6) {
        Boolean r62 = Boolean.FALSE;
        boolean r02 = ((Boolean) r42.fold(r62, new C0319x(0, 0))).booleanValue();
        boolean r63 = ((Boolean) r52.fold(r62, new C0319x(0, 0))).booleanValue();
        if (r02 == true) goto L7;
        if (r63 == true) goto L7;
        return r42.plus(r52);
    L7:
        C1697k r03 = C1697k.f15469a;
        InterfaceC1696j r43 = (InterfaceC1696j) r42.fold(r03, new C0319x(1, 0));
        Object r53 = r52;
        if (r63 == false) goto L11;
        r53 = r52.fold(r03, new C0319x(2, 0));
    L11:
        return r43.plus((InterfaceC1696j) r53);
    }

    public static final AbstractC0321z l(Executor r12) {
        if ((r12 instanceof O) == false) goto L5;
        O r02 = (O) r12;
    L6:
        if (r02 == null) goto L10;
        AbstractC0321z r03 = r02.f3564a;
        if (r03 == null) goto L10;
        return r03;
    L10:
        return new C0290d0(r12);
    L5:
        r02 = null;
        goto L6
    }

    public static final K m(InterfaceC1696j r12) {
        InterfaceC1694h r13 = r12.get(C1691e.f15463a);
        if ((r13 instanceof K) == false) goto L5;
        K r14 = (K) r13;
    L6:
        if (r14 == null) goto L8;
        return r14;
    L8:
        return H.f3552a;
    L5:
        r14 = null;
        goto L6
    }

    public static final String n(Object r02) {
        return Integer.toHexString(System.identityHashCode(r02));
    }

    public static final InterfaceC0302j0 o(InterfaceC1696j r32) {
        InterfaceC0302j0 r02 = (InterfaceC0302j0) r32.get(A.f3530b);
        if (r02 == null) goto L6;
        return r02;
    L6:
        throw new IllegalStateException(("Current context doesn't contain Job in it: " + r32).toString());
    }

    public static final C0309n p(InterfaceC1690d r6) {
        if ((r6 instanceof Q5.f) == false) goto L5;
        Q5.f r02 = (Q5.f) r6;
    L7:
        AtomicReferenceFieldUpdater r12 = Q5.f.f5966m;
        Object r22 = r12.get(r02);
        C.y r32 = Q5.a.f5957c;
        C0309n r42 = null;
        if (r22 == null) goto L9;
        if ((r22 instanceof C0309n) == true) goto L13;
        if (r22 == r32) goto L7;
        if ((r22 instanceof Throwable) == true) goto L7;
        throw new IllegalStateException(("Inconsistent state " + r22).toString());
    L13:
        if (r12.compareAndSet(r02, r22, r32) == true) goto L14;
        if (r12.get(r02) == r22) goto L13;
    L14:
        C0309n r23 = (C0309n) r22;
    L15:
        if (r23 == null) goto L26;
        AtomicReferenceFieldUpdater r03 = C0309n.f3617l;
        Object r13 = r03.get(r23);
        if ((r13 instanceof C0317v) == true) goto L19;
    L21:
        C0309n.f3616f.set(r23, 536870911);
        r03.set(r23, C0285b.f3584a);
        r42 = r23;
    L22:
        if (r42 == null) goto L26;
        return r42;
    L19:
        if (((C0317v) r13).f3645d == null) goto L21;
        r23.n();
    L26:
        return new C0309n(2, r6);
    L9:
        r12.set(r02, r32);
        r23 = null;
        goto L15
    L5:
        return new C0309n(1, r6);
    }

    public static final void q(Throwable r32, InterfaceC1696j r42) {
        if ((r32 instanceof L) == false) goto L18;
        r32 = ((L) r32).f3559a;
    L18:
        B r02 = (B) r42.get(A.f3529a);     // Catch: Throwable -> L9
        if (r02 == null) goto L11;
        r02.k(r32);     // Catch: Throwable -> L9
        return;
    L11:
        Q5.a.d(r32, r42);
        return;
    L9:
        th = move-exception;
        if (r32 == th) goto L16;
        RuntimeException r12 = new RuntimeException("Exception while trying to handle coroutine exception", th);
        D5.b.i(r12, r32);
        r32 = r12;
    L16:
        Q5.a.d(r32, r42);
    }

    public static final S r(InterfaceC0302j0 r10, boolean r11, AbstractC0308m0 r12) {
        if ((r10 instanceof v0) == true) goto L7;
        int r22 = 1;
        Class<AbstractC0308m0> r42 = AbstractC0308m0.class;
        String r52 = "invoke";
        return r10.invokeOnCompletion(r12.j(), r11, new E0.r(r22, r12, r42, r52, "invoke(Ljava/lang/Throwable;)V", 0, 3));
    L7:
        return ((v0) r10).G(r11, r12);
    }

    public static final boolean s(D r12) {
        InterfaceC0302j0 r13 = (InterfaceC0302j0) r12.d().get(A.f3530b);
        if (r13 != null) goto L7;
        return true;
    L7:
        return r13.isActive();
    }

    public static final boolean t(InterfaceC1696j r12) {
        InterfaceC0302j0 r13 = (InterfaceC0302j0) r12.get(A.f3530b);
        if (r13 != null) goto L7;
        return true;
    L7:
        return r13.isActive();
    }

    public static final boolean u(int r22) {
        if (r22 != 1) goto L5;
        return true;
    L5:
        if (r22 == 2) goto L10;
        return false;
    L10:
        return true;
    }

    public static final Object v(List r42, AbstractC1783c r52) {
        if ((r52 instanceof C0295g) == false) goto L7;
        C0295g r02 = (C0295g) r52;
        int r12 = r02.f3602c;
        if ((r12 & Integer.MIN_VALUE) == 0) goto L7;
        r02.f3602c = r12 - Integer.MIN_VALUE;
    L8:
        Object r53 = r02.f3601b;
        EnumC1740a r13 = EnumC1740a.f15587a;
        int r22 = r02.f3602c;
        if (r22 == 0) goto L14;
        if (r22 != 1) goto L13;
        Iterator r43 = r02.f3600a;
        K2.h.R(r53);
    L16:
        if (r43.hasNext() == false) goto L21;
        InterfaceC0302j0 r54 = (InterfaceC0302j0) r43.next();
        r02.f3600a = r43;
        r02.f3602c = 1;
        if (r54.join(r02) != r13) goto L16;
        return r13;
    L21:
        return C1514n.f14137a;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        K2.h.R(r53);
        r43 = r42.iterator();
    L7:
        r02 = new C0295g(r52);
        goto L8
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0050 -> B:19:0x0053). Please report as a decompilation issue!!! */
    public static final Object w(InterfaceC0302j0[] r6, AbstractC1783c r7) {
        if ((r7 instanceof C0293f) == false) goto L7;
        C0293f r02 = (C0293f) r7;
        int r12 = r02.f3598e;
        if ((r12 & Integer.MIN_VALUE) == 0) goto L7;
        r02.f3598e = r12 - Integer.MIN_VALUE;
    L8:
        Object r72 = r02.f3597d;
        EnumC1740a r13 = EnumC1740a.f15587a;
        int r22 = r02.f3598e;
        if (r22 == 0) goto L14;
        if (r22 != 1) goto L13;
        int r62 = r02.f3596c;
        int r23 = r02.f3595b;
        InterfaceC0302j0[] r42 = (InterfaceC0302j0[]) r02.f3594a;
        K2.h.R(r72);
        InterfaceC0302j0[] r73 = r42;
    L19:
        r23 = r23 + 1;
    L15:
        if (r23 >= r62) goto L21;
        InterfaceC0302j0 r43 = r73[r23];
        r02.f3594a = r73;
        r02.f3595b = r23;
        r02.f3596c = r62;
        r02.f3598e = 1;
        if (r43.join(r02) != r13) goto L19;
        return r13;
    L21:
        return C1514n.f14137a;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        K2.h.R(r72);
        r23 = 0;
        r73 = r6;
        r62 = r6.length;
    L7:
        r02 = new C0293f(r7);
        goto L8
    }

    public static D0 x(D r22, AbstractC1687a r32, B5.e r42, int r52) {
        E r02 = E.f3539d;
        InterfaceC1696j r33 = r32;
        if ((r52 & 1) == 0) goto L6;
        r33 = C1697k.f15469a;
    L6:
        if ((r52 & 2) == 0) goto L8;
        r02 = E.f3536a;
    L8:
        InterfaceC1696j r23 = y(r22, r33);
        if (r02 != E.f3537b) goto L11;
        D0 r34 = new w0(r23, r42);
    L12:
        r34.Z(r02, r34, r42);
        return r34;
    L11:
        r34 = new D0(r23, true);
        goto L12
    }

    public static final InterfaceC1696j y(D r12, InterfaceC1696j r22) {
        InterfaceC1696j r13 = k(r12.d(), r22, true);
        S5.e r23 = P.f3565a;
        if (r13 != r23) goto L5;
        return r13;
    L5:
        if (r13.get(C1691e.f15463a) == null) goto L7;
        return r13;
    L7:
        return r13.plus(r23);
    }

    public static final Object z(Object r12) {
        if ((r12 instanceof C0318w) == true) goto L5;
        return r12;
    L5:
        return K2.h.s(((C0318w) r12).f3650a);
    }
}
