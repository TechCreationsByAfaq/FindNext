package L5;

import d4.AbstractC0984a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import o5.C1514n;
import s5.AbstractC1693g;
import s5.InterfaceC1690d;
import s5.InterfaceC1694h;
import s5.InterfaceC1695i;
import s5.InterfaceC1696j;
import t5.EnumC1740a;

/* loaded from: classes.dex */
public class v0 implements InterfaceC0302j0, InterfaceC0314s, B0 {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f3647a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f3648b = null;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    static {
        f3647a = AtomicReferenceFieldUpdater.newUpdater(v0.class, Object.class, "_state$volatile");
        f3648b = AtomicReferenceFieldUpdater.newUpdater(v0.class, Object.class, "_parentHandle$volatile");
    }

    public v0(boolean r12) {
        if (r12 == false) goto L5;
        U r13 = F.j;
    L6:
        this._state$volatile = r13;
        return;
    L5:
        r13 = F.f3548i;
        goto L6
    }

    public static r M(Q5.i r22) {
    L3:
        if (r22.h() == false) goto L12;
        Q5.i r02 = r22.e();
        if (r02 == null) goto L6;
        r22 = r02;
        goto L3
    L6:
        AtomicReferenceFieldUpdater r12 = Q5.i.f5980b;
        Object r23 = r12.get(r22);
    L7:
        r22 = (Q5.i) r23;
        if (r22.h() == false) goto L3;
        r23 = r12.get(r22);
    L12:
        r22 = r22.g();
        if (r22.h() == true) goto L12;
        if ((r22 instanceof r) == true) goto L17;
        if ((r22 instanceof x0) == false) goto L12;
        return null;
    L17:
        return (r) r22;
    }

    public static String T(Object r22) {
        if ((r22 instanceof p0) == false) goto L11;
        p0 r23 = (p0) r22;
        if (r23.d() == false) goto L8;
        return "Cancelling";
    L8:
        if (p0.f3629b.get(r23) != 1) goto L22;
        return "Completing";
    L22:
        return "Active";
    L11:
        if ((r22 instanceof InterfaceC0296g0) == false) goto L17;
        if (((InterfaceC0296g0) r22).isActive() == true) goto L26;
        return "New";
    L26:
        return "Active";
    L17:
        if ((r22 instanceof C0318w) == false) goto L19;
        return "Cancelled";
    L19:
        return "Completed";
    }

    public static CancellationException U(v0 r22, Throwable r32) {
        r22.getClass();
        if ((r32 instanceof CancellationException) == false) goto L5;
        CancellationException r02 = (CancellationException) r32;
    L6:
        if (r02 == null) goto L8;
        return r02;
    L8:
        return new C0304k0(r22.t(), r32, r22);
    L5:
        r02 = null;
        goto L6
    }

    public boolean A() {
        return true;
    }

    public boolean B() {
        return this instanceof C0316u;
    }

    public final x0 C(InterfaceC0296g0 r42) {
        x0 r02 = r42.c();
        if (r02 == null) goto L5;
        return r02;
    L5:
        if ((r42 instanceof U) == false) goto L8;
        return new x0();
    L8:
        if ((r42 instanceof AbstractC0308m0) == false) goto L11;
        R((AbstractC0308m0) r42);
        return null;
    L11:
        throw new IllegalStateException(("State should have list: " + r42).toString());
    }

    public boolean D(Throwable r12) {
        return false;
    }

    public final void F(InterfaceC0302j0 r42) {
        z0 r02 = z0.f3654a;
        AtomicReferenceFieldUpdater r12 = f3648b;
        if (r42 != null) goto L6;
        r12.set(this, r02);
        return;
    L6:
        r42.start();
        InterfaceC0313q r43 = r42.attachChild(this);
        r12.set(this, r43);
        if (H() == false) goto L10;
        r43.a();
        r12.set(this, r02);
        return;
    }

    public final S G(boolean r8, AbstractC0308m0 r9) {
        r9.f3615d = this;
    L3:
        AtomicReferenceFieldUpdater r02 = f3647a;
        Object r12 = r02.get(this);
        boolean r22 = r12 instanceof U;
        z0 r32 = z0.f3654a;
        boolean r42 = true;
        Throwable r52 = null;
        if (r22 == true) goto L5;
        if ((r12 instanceof InterfaceC0296g0) == false) goto L36;
        InterfaceC0296g0 r23 = (InterfaceC0296g0) r12;
        x0 r6 = r23.c();
        if (r6 == null) goto L18;
        if (r9.j() == true) goto L22;
        boolean r13 = r6.d(r9, 1);
    L34:
        if (r13 == false) goto L3;
    L37:
        if (r42 == false) goto L39;
        return r9;
    L39:
        if (r8 == false) goto L47;
        Object r82 = r02.get(this);
        if ((r82 instanceof C0318w) == false) goto L43;
        C0318w r83 = (C0318w) r82;
    L44:
        if (r83 == null) goto L46;
        r52 = r83.f3650a;
    L46:
        r9.k(r52);
        goto L47
    L43:
        r83 = null;
    L47:
        return r32;
    L22:
        if ((r23 instanceof p0) == false) goto L24;
        p0 r24 = (p0) r23;
    L25:
        if (r24 == null) goto L27;
        Throwable r14 = r24.b();
    L28:
        if (r14 != null) goto L30;
        r13 = r6.d(r9, 5);
        goto L34
    L30:
        if (r8 == false) goto L32;
        r9.k(r14);
    L32:
        return r32;
    L27:
        r14 = null;
        goto L28
    L24:
        r24 = null;
        goto L25
    L18:
        kotlin.jvm.internal.l.e(r12, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
        R((AbstractC0308m0) r12);
        goto L3
    L36:
        r42 = false;
        goto L37
    L5:
        U r25 = (U) r12;
        if (r25.f3569a == true) goto L8;
        Q(r25);
    L8:
        if (r02.compareAndSet(this, r12, r9) == true) goto L37;
        if (r02.get(this) == r12) goto L8;
        goto L3
    }

    public final boolean H() {
        return !(f3647a.get(this) instanceof InterfaceC0296g0);
    }

    public boolean I() {
        return this instanceof C0297h;
    }

    public final boolean J(Object r42) {
    L2:
        Object r02 = V(f3647a.get(this), r42);
        if (r02 == F.f3544d) goto L4;
        if (r02 == F.f3545e) goto L8;
        if (r02 == F.f3546f) goto L2;
        l(r02);
        return true;
    L8:
        return true;
    L4:
        return false;
    }

    public final Object K(Object r52) {
    L2:
        Object r02 = V(f3647a.get(this), r52);
        if (r02 == F.f3544d) goto L7;
        if (r02 == F.f3546f) goto L2;
        return r02;
    L7:
        String r12 = "Job " + this + " is already complete or completing, but is being completed with " + r52;
        Throwable r32 = null;
        if ((r52 instanceof C0318w) == false) goto L10;
        C0318w r53 = (C0318w) r52;
    L11:
        if (r53 == null) goto L14;
        r32 = r53.f3650a;
    L14:
        throw new IllegalStateException(r12, r32);
    L10:
        r53 = null;
        goto L11
    }

    public String L() {
        return getClass().getSimpleName();
    }

    public final void N(x0 r6, Throwable r7) {
        r6.d(new Q5.h(4), 4);
        Object r02 = Q5.i.f5979a.get(r6);
        kotlin.jvm.internal.l.e(r02, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        Q5.i r03 = (Q5.i) r02;
        I0.f r12 = null;
    L4:
        if (r03.equals(r6) == true) goto L16;
        if ((r03 instanceof AbstractC0308m0) == false) goto L15;
        if (((AbstractC0308m0) r03).j() == false) goto L15;
        ((AbstractC0308m0) r03).k(r7);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        if (r12 == null) goto L14;
        D5.b.i(r12, th);
        goto L15
    L14:
        r12 = new I0.f("Exception in completion handler " + r03 + " for " + this, th);
    L15:
        r03 = r03.g();
        goto L4
    L16:
        if (r12 == null) goto L18;
        E(r12);
    L18:
        s(r7);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [L5.f0] */
    public final void Q(U r42) {
        x0 r02 = new x0();
        if (r42.f3569a == true) goto L6;
        r02 = new C0294f0(r02);
    L6:
        AtomicReferenceFieldUpdater r12 = f3647a;
        if (r12.compareAndSet(this, r42, r02) == true) goto L11;
        if (r12.get(this) == r42) goto L6;
        return;
    }

    public final void R(AbstractC0308m0 r42) {
        x0 r02 = new x0();
        r42.getClass();
        Q5.i.f5980b.set(r02, r42);
        AtomicReferenceFieldUpdater r12 = Q5.i.f5979a;
        r12.set(r02, r42);
    L4:
        if (r12.get(r42) != r42) goto L9;
    L7:
        if (r12.compareAndSet(r42, r42, r02) == true) goto L8;
        if (r12.get(r42) == r42) goto L7;
    L8:
        r02.f(r42);
    L9:
        Q5.i r22 = r42.g();
    L10:
        AtomicReferenceFieldUpdater r03 = f3647a;
        if (r03.compareAndSet(this, r42, r22) == true) goto L15;
        if (r03.get(this) == r42) goto L10;
        return;
    }

    public final int S(Object r6) {
        boolean r02 = r6 instanceof U;
        AtomicReferenceFieldUpdater r32 = f3647a;
        if (r02 == false) goto L16;
        if (((U) r6).f3569a == false) goto L7;
        return 0;
    L7:
        U r03 = F.j;
    L9:
        if (r32.compareAndSet(this, r6, r03) == true) goto L10;
        if (r32.get(this) == r6) goto L9;
        return -1;
    L10:
        P();
        return 1;
    L16:
        if ((r6 instanceof C0294f0) == false) goto L25;
        x0 r04 = ((C0294f0) r6).f3599a;
    L19:
        if (r32.compareAndSet(this, r6, r04) == true) goto L20;
        if (r32.get(this) == r6) goto L19;
        return -1;
    L20:
        P();
        return 1;
    L25:
        return 0;
    }

    public final Object V(Object r7, Object r8) {
        if ((r7 instanceof InterfaceC0296g0) == true) goto L7;
        return F.f3544d;
    L7:
        if ((r7 instanceof U) == true) goto L11;
        if ((r7 instanceof AbstractC0308m0) == true) goto L11;
    L26:
        InterfaceC0296g0 r72 = (InterfaceC0296g0) r7;
        x0 r02 = C(r72);
        if (r02 == null) goto L91;
        Throwable r22 = null;
        if ((r72 instanceof p0) == false) goto L32;
        p0 r12 = (p0) r72;
    L33:
        if (r12 != null) goto L35;
        r12 = new p0(r02, null);
    L35:
        monitor-enter(r12);
        AtomicIntegerFieldUpdater r32 = p0.f3629b;     // Catch: Throwable -> L58
        if (r32.get(r12) != 1) goto L39;
        boolean r42 = true;
    L40:
        if (r42 == false) goto L44;
        C.y r73 = F.f3544d;     // Catch: Throwable -> L58
        monitor-exit(r12);
        return r73;
    L44:
        r32.set(r12, 1);     // Catch: Throwable -> L58
        if (r12 == r72) goto L55;
        AtomicReferenceFieldUpdater r33 = f3647a;     // Catch: Throwable -> L58
    L48:
        if (r33.compareAndSet(this, r72, r12) == true) goto L55;
        if (r33.get(this) == r72) goto L48;
        C.y r74 = F.f3546f;     // Catch: Throwable -> L58
        monitor-exit(r12);
        return r74;
    L55:
        boolean r75 = r12.d();     // Catch: Throwable -> L58
        if ((r8 instanceof C0318w) == false) goto L60;
        C0318w r34 = (C0318w) r8;     // Catch: Throwable -> L58
    L61:
        if (r34 == null) goto L63;
        r12.a(r34.f3650a);     // Catch: Throwable -> L58
    L63:
        Throwable r35 = r12.b();     // Catch: Throwable -> L58
        if (r75 == true) goto L66;
        r22 = r35;
    L66:
        monitor-exit(r12);
        if (r22 == null) goto L69;
        N(r02, r22);
    L69:
        r r76 = M(r02);
        if (r76 != null) goto L72;
    L74:
        r02.d(new Q5.h(2), 2);
        r r77 = M(r02);
        if (r77 == null) goto L80;
        if (W(r12, r77, r8) == false) goto L80;
        return F.f3545e;
    L80:
        return x(r12, r8);
    L72:
        if (W(r12, r76, r8) == false) goto L74;
        return F.f3545e;
    L60:
        r34 = null;
        goto L61
    L39:
        r42 = false;
    L58:
        th = move-exception;
        throw th;
    L32:
        r12 = null;
        goto L33
    L91:
        return F.f3546f;
    L11:
        if ((r7 instanceof r) == true) goto L26;
        if ((r8 instanceof C0318w) == true) goto L26;
        InterfaceC0296g0 r03 = (InterfaceC0296g0) r7;
        if ((r8 instanceof InterfaceC0296g0) == false) goto L17;
        Object r13 = new C0298h0((InterfaceC0296g0) r8);
    L18:
        AtomicReferenceFieldUpdater r78 = f3647a;
        if (r78.compareAndSet(this, r03, r13) == true) goto L20;
        if (r78.get(this) == r03) goto L18;
        return F.f3546f;
    L20:
        O(r8);
        v(r03, r8);
        return r8;
    L17:
        r13 = r8;
        goto L18
    }

    public final boolean W(p0 r42, r r52, Object r6) {
    L2:
        o0 r02 = new o0(this, r42, r52, r6);
        if (F.r(r52.f3633e, false, r02) != z0.f3654a) goto L4;
        r52 = M(r52);
        if (r52 != null) goto L2;
        return false;
    L4:
        return true;
    }

    @Override // L5.InterfaceC0302j0
    public final InterfaceC0313q attachChild(InterfaceC0314s r6) {
        r r02 = new r(r6);
        r02.f3615d = this;
    L3:
        AtomicReferenceFieldUpdater r62 = f3647a;
        Object r12 = r62.get(this);
        if ((r12 instanceof U) == true) goto L5;
        boolean r22 = r12 instanceof InterfaceC0296g0;
        z0 r32 = z0.f3654a;
        Throwable r42 = null;
        if (r22 == false) goto L35;
        x0 r23 = ((InterfaceC0296g0) r12).c();
        if (r23 != null) goto L20;
        kotlin.jvm.internal.l.e(r12, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
        R((AbstractC0308m0) r12);
        goto L3
    L20:
        if (r23.d(r02, 7) == true) goto L33;
        boolean r13 = r23.d(r02, 3);
        Object r63 = r62.get(this);
        if ((r63 instanceof p0) == false) goto L26;
        r42 = ((p0) r63).b();
    L31:
        r02.k(r42);
        if (r13 == true) goto L33;
        return r32;
    L26:
        if ((r63 instanceof C0318w) == false) goto L28;
        C0318w r64 = (C0318w) r63;
    L29:
        if (r64 == null) goto L31;
        r42 = r64.f3650a;
        goto L31
    L28:
        r64 = null;
    L33:
        return r02;
    L35:
        Object r65 = r62.get(this);
        if ((r65 instanceof C0318w) == false) goto L38;
        C0318w r66 = (C0318w) r65;
    L39:
        if (r66 == null) goto L41;
        r42 = r66.f3650a;
    L41:
        r02.k(r42);
        return r32;
    L38:
        r66 = null;
        goto L39
    L5:
        U r24 = (U) r12;
        if (r24.f3569a == true) goto L8;
        Q(r24);
    L8:
        if (r62.compareAndSet(this, r12, r02) == true) goto L33;
        if (r62.get(this) == r12) goto L8;
        goto L3
    }

    @Override // L5.InterfaceC0302j0
    public void cancel(CancellationException r32) {
        if (r32 != null) goto L4;
        r32 = new C0304k0(t(), null, this);
    L4:
        r(r32);
    }

    @Override // s5.InterfaceC1696j
    public final Object fold(Object r12, B5.e r22) {
        return r22.invoke(r12, this);
    }

    @Override // s5.InterfaceC1696j
    public final InterfaceC1694h get(InterfaceC1695i r12) {
        return AbstractC0984a.D(this, r12);
    }

    @Override // L5.InterfaceC0302j0
    public final CancellationException getCancellationException() {
        Object r02 = f3647a.get(this);
        CancellationException r22 = null;
        if ((r02 instanceof p0) == false) goto L17;
        Throwable r03 = ((p0) r02).b();
        if (r03 == null) goto L15;
        String r12 = getClass().getSimpleName().concat(" is cancelling");
        if ((r03 instanceof CancellationException) == false) goto L9;
        r22 = (CancellationException) r03;
    L9:
        if (r22 == null) goto L11;
        return r22;
    L11:
        if (r12 != null) goto L26;
        r12 = t();
    L26:
        return new C0304k0(r12, r03, this);
    L15:
        throw new IllegalStateException(("Job is still new or active: " + this).toString());
    L17:
        if ((r02 instanceof InterfaceC0296g0) == true) goto L24;
        if ((r02 instanceof C0318w) == false) goto L22;
        return U(this, ((C0318w) r02).f3650a);
    L22:
        return new C0304k0(getClass().getSimpleName().concat(" has completed normally"), null, this);
    L24:
        throw new IllegalStateException(("Job is still new or active: " + this).toString());
    }

    @Override // L5.InterfaceC0302j0
    public final J5.i getChildren() {
        return new J5.l(new r0(this, null));
    }

    public Object getCompleted() {
        return y();
    }

    public final Throwable getCompletionExceptionOrNull() {
        Object r02 = f3647a.get(this);
        if ((r02 instanceof InterfaceC0296g0) == true) goto L12;
        if ((r02 instanceof C0318w) == false) goto L7;
        C0318w r03 = (C0318w) r02;
    L8:
        if (r03 != null) goto L10;
        return null;
    L10:
        return r03.f3650a;
    L7:
        r03 = null;
        goto L8
    L12:
        throw new IllegalStateException("This job has not completed yet");
    }

    @Override // s5.InterfaceC1694h
    public final InterfaceC1695i getKey() {
        return A.f3530b;
    }

    @Override // L5.InterfaceC0302j0
    public final S invokeOnCompletion(B5.c r32) {
        return G(true, new T(r32, 1));
    }

    @Override // L5.InterfaceC0302j0
    public boolean isActive() {
        Object r02 = f3647a.get(this);
        if ((r02 instanceof InterfaceC0296g0) == true) goto L5;
    L7:
        return false;
    L5:
        if (((InterfaceC0296g0) r02).isActive() == false) goto L7;
        return true;
    }

    @Override // L5.InterfaceC0302j0
    public final Object join(InterfaceC1690d r52) {
    L2:
        Object r02 = f3647a.get(this);
        if ((r02 instanceof InterfaceC0296g0) == false) goto L4;
        if (S(r02) < 0) goto L2;
        boolean r03 = true;
    L8:
        C1514n r12 = C1514n.f14137a;
        if (r03 == true) goto L12;
        F.j(r52.getContext());
        return r12;
    L12:
        C0309n r04 = new C0309n(1, AbstractC1693g.H(r52));
        r04.s();
        r04.v(new C0301j(F.r(this, true, new C0312p(r04, 1)), 2));
        Object r53 = r04.r();
        EnumC1740a r05 = EnumC1740a.f15587a;
        if (r53 == r05) goto L16;
        r53 = r12;
    L16:
        if (r53 != r05) goto L18;
        return r53;
    L18:
        return r12;
    L4:
        r03 = false;
        goto L8
    }

    @Override // s5.InterfaceC1696j
    public final InterfaceC1696j minusKey(InterfaceC1695i r12) {
        return AbstractC0984a.K(this, r12);
    }

    public void n(Object r12) {
        l(r12);
    }

    public final Object p(InterfaceC1690d r42) {
    L2:
        Object r02 = f3647a.get(this);
        if ((r02 instanceof InterfaceC0296g0) == false) goto L5;
        if (S(r02) < 0) goto L2;
        C0310n0 r03 = new C0310n0(this, AbstractC1693g.H(r42));
        r03.s();
        r03.v(new C0301j(F.r(this, true, new T(r03, 3)), 2));
        Object r43 = r03.r();
        EnumC1740a r04 = EnumC1740a.f15587a;
        return r43;
    L5:
        if ((r02 instanceof C0318w) == true) goto L9;
        return F.E(r02);
    L9:
        throw ((C0318w) r02).f3650a;
    }

    @Override // s5.InterfaceC1696j
    public final InterfaceC1696j plus(InterfaceC1696j r12) {
        return AbstractC0984a.M(this, r12);
    }

    public final boolean q(Object r10) {
        Object r02 = F.f3544d;
        if (B() == false) goto L19;
    L4:
        Object r03 = f3647a.get(this);
        if ((r03 instanceof InterfaceC0296g0) == false) goto L14;
        if ((r03 instanceof p0) == false) goto L11;
        p0 r12 = (p0) r03;
        r12.getClass();
        if (p0.f3629b.get(r12) == 1) goto L14;
    L11:
        r02 = V(r03, new C0318w(w(r10), false));
        if (r02 == F.f3546f) goto L4;
    L16:
        if (r02 != F.f3545e) goto L19;
        return true;
    L14:
        r02 = F.f3544d;
    L19:
        if (r02 != F.f3544d) goto L71;
        Throwable r04 = null;
        Throwable r13 = null;
    L21:
        Object r42 = f3647a.get(this);
        if ((r42 instanceof p0) == true) goto L23;
        if ((r42 instanceof InterfaceC0296g0) == false) goto L69;
        if (r13 != null) goto L50;
        r13 = w(r10);
    L50:
        InterfaceC0296g0 r52 = (InterfaceC0296g0) r42;
        if (r52.isActive() == true) goto L52;
        Object r53 = V(r42, new C0318w(r13, false));
        if (r53 == F.f3544d) goto L68;
        if (r53 == F.f3546f) goto L21;
        r02 = r53;
        goto L71
    L68:
        throw new IllegalStateException(("Cannot happen in " + r42).toString());
    L52:
        x0 r6 = C(r52);
        if (r6 == null) goto L21;
        p0 r7 = new p0(r6, r13);
    L56:
        AtomicReferenceFieldUpdater r43 = f3647a;
        if (r43.compareAndSet(this, r52, r7) == true) goto L58;
        if (r43.get(this) == r52) goto L56;
    L58:
        N(r6, r13);
        C.y r102 = F.f3544d;
    L31:
        r02 = r102;
        goto L71
    L69:
        r102 = F.g;
        goto L31
    L23:
        monitor-enter(r42);
        p0 r54 = (p0) r42;     // Catch: Throwable -> L35
        r54.getClass();     // Catch: Throwable -> L35
        if (p0.f3631d.get(r54) != F.f3547h) goto L27;
        boolean r55 = true;
    L28:
        if (r55 == false) goto L32;
        r102 = F.g;     // Catch: Throwable -> L35
        monitor-exit(r42);
        goto L31
    L32:
        boolean r56 = ((p0) r42).d();     // Catch: Throwable -> L35
        if (r13 != null) goto L37;
        r13 = w(r10);     // Catch: Throwable -> L35
    L37:
        ((p0) r42).a(r13);     // Catch: Throwable -> L35
        Throwable r103 = ((p0) r42).b();     // Catch: Throwable -> L35
        if (r56 == true) goto L40;
        r04 = r103;
    L40:
        monitor-exit(r42);
        if (r04 == null) goto L43;
        N(((p0) r42).f3632a, r04);
    L43:
        r102 = F.f3544d;
        goto L31
    L27:
        r55 = false;
    L35:
        th = move-exception;
        throw th;
    L71:
        if (r02 != F.f3544d) goto L74;
    L80:
        return true;
    L74:
        if (r02 == F.f3545e) goto L80;
        if (r02 == F.g) goto L99;
        l(r02);
        goto L80
    L99:
        return false;
    }

    public void r(CancellationException r12) {
        q(r12);
    }

    public final boolean s(Throwable r52) {
        if (I() == false) goto L5;
        return true;
    L5:
        boolean r02 = r52 instanceof CancellationException;
        InterfaceC0313q r22 = (InterfaceC0313q) f3648b.get(this);
        if (r22 != null) goto L8;
    L16:
        return r02;
    L8:
        if (r22 == z0.f3654a) goto L16;
        if (r22.b(r52) == true) goto L17;
        if (r02 == true) goto L18;
        return false;
    L18:
        return true;
    L17:
        return true;
    }

    @Override // L5.InterfaceC0302j0
    public final boolean start() {
    L2:
        int r02 = S(f3647a.get(this));
        if (r02 == 0) goto L8;
        if (r02 != 1) goto L2;
        return true;
    L8:
        return false;
    }

    public String t() {
        return "Job was cancelled";
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder();
        r02.append(L() + '{' + T(f3647a.get(this)) + '}');
        r02.append('@');
        r02.append(F.n(this));
        return r02.toString();
    }

    public boolean u(Throwable r32) {
        if ((r32 instanceof CancellationException) == false) goto L6;
        return true;
    L6:
        if (q(r32) == true) goto L8;
    L10:
        return false;
    L8:
        if (A() == false) goto L10;
        return true;
    }

    public final void v(InterfaceC0296g0 r7, Object r8) {
        AtomicReferenceFieldUpdater r02 = f3648b;
        InterfaceC0313q r12 = (InterfaceC0313q) r02.get(this);
        if (r12 == null) goto L5;
        r12.a();
        r02.set(this, z0.f3654a);
    L5:
        I0.f r13 = null;
        if ((r8 instanceof C0318w) == false) goto L8;
        C0318w r82 = (C0318w) r8;
    L9:
        if (r82 == null) goto L11;
        Throwable r83 = r82.f3650a;
    L13:
        if ((r7 instanceof AbstractC0308m0) == true) goto L36;
        x0 r72 = r7.c();
        if (r72 == null) goto L46;
        r72.d(new Q5.h(1), 1);
        Object r03 = Q5.i.f5979a.get(r72);
        kotlin.jvm.internal.l.e(r03, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        Q5.i r04 = (Q5.i) r03;
    L22:
        if (r04.equals(r72) == true) goto L33;
        if ((r04 instanceof AbstractC0308m0) == false) goto L32;
        AbstractC0308m0 r42 = (AbstractC0308m0) r04;
        ((AbstractC0308m0) r04).k(r83);     // Catch: Throwable -> L28
    L28:
        th = move-exception;
        if (r13 == null) goto L31;
        D5.b.i(r13, th);
        goto L32
    L31:
        r13 = new I0.f("Exception in completion handler " + r04 + " for " + this, th);
    L32:
        r04 = r04.g();
        goto L22
    L33:
        if (r13 == null) goto L47;
        E(r13);
        return;
    L47:
        return;
    L46:
        return;
    L36:
        ((AbstractC0308m0) r7).k(r83);     // Catch: Throwable -> L16
        return;
    L16:
        th = move-exception;
        E(new I0.f("Exception in completion handler " + r7 + " for " + this, th));
        return;
    L11:
        r83 = null;
        goto L13
    L8:
        r82 = null;
        goto L9
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Throwable] */
    public final Throwable w(Object r52) {
        if ((r52 instanceof Throwable) == true) goto L23;
        v0 r53 = (v0) ((B0) r52);
        Object r02 = f3647a.get(r53);
        CancellationException r22 = null;
        if ((r02 instanceof p0) == false) goto L9;
        CancellationException r12 = ((p0) r02).b();
    L15:
        if ((r12 instanceof CancellationException) == false) goto L17;
        r22 = r12;
    L17:
        if (r22 != null) goto L20;
        r22 = new C0304k0("Parent job is ".concat(T(r02)), r12, r53);
    L20:
        return r22;
    L9:
        if ((r02 instanceof C0318w) == false) goto L12;
        r12 = ((C0318w) r02).f3650a;
        goto L15
    L12:
        if ((r02 instanceof InterfaceC0296g0) == true) goto L22;
        r12 = null;
        goto L15
    L22:
        throw new IllegalStateException(("Cannot be cancelling child in this state: " + r02).toString());
    L23:
        return (Throwable) r52;
    }

    public final Object x(p0 r8, Object r9) {
        Throwable r12 = null;
        if ((r9 instanceof C0318w) == false) goto L5;
        C0318w r02 = (C0318w) r9;
    L6:
        if (r02 == null) goto L8;
        r12 = r02.f3650a;
    L8:
        monitor-enter(r8);
        r8.d();     // Catch: Throwable -> L50
        ArrayList r03 = r8.e(r12);     // Catch: Throwable -> L50
        Throwable r22 = z(r8, r03);     // Catch: Throwable -> L50
        if (r22 != null) goto L12;
    L26:
        monitor-exit(r8);
        if (r22 == null) goto L33;
        if (r22 == r12) goto L33;
        r9 = new C0318w(r22, false);
    L33:
        if (r22 != null) goto L35;
    L39:
        O(r9);
        AtomicReferenceFieldUpdater r04 = f3647a;
        if ((r9 instanceof InterfaceC0296g0) == false) goto L42;
        Object r13 = new C0298h0((InterfaceC0296g0) r9);
    L44:
        if (r04.compareAndSet(this, r8, r13) == true) goto L48;
        if (r04.get(this) == r8) goto L44;
    L48:
        v(r8, r9);
        return r9;
    L42:
        r13 = r9;
        goto L44
    L35:
        if (s(r22) == false) goto L37;
    L38:
        kotlin.jvm.internal.l.e(r9, "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
        C0318w.f3649b.compareAndSet((C0318w) r9, 0, 1);
        goto L39
    L37:
        if (D(r22) == false) goto L39;
    L12:
        if (r03.size() <= 1) goto L26;
        Set r42 = Collections.newSetFromMap(new IdentityHashMap(r03.size()));     // Catch: Throwable -> L50
        Iterator r05 = r03.iterator();     // Catch: Throwable -> L50
    L15:
        if (r05.hasNext() == false) goto L26;
        Throwable r52 = (Throwable) r05.next();     // Catch: Throwable -> L50
        if (r52 == r22) goto L15;
        if (r52 == r22) goto L15;
        if ((r52 instanceof CancellationException) == true) goto L15;
        if (r42.add(r52) == false) goto L15;
        D5.b.i(r22, r52);     // Catch: Throwable -> L50
    L50:
        th = move-exception;
        throw th;
    L5:
        r02 = null;
        goto L6
    }

    public final Object y() {
        Object r02 = f3647a.get(this);
        if ((r02 instanceof InterfaceC0296g0) == true) goto L11;
        if ((r02 instanceof C0318w) == true) goto L9;
        return F.E(r02);
    L9:
        throw ((C0318w) r02).f3650a;
    L11:
        throw new IllegalStateException("This job has not completed yet");
    }

    public final Throwable z(p0 r42, ArrayList r52) {
        Object r12 = null;
        if (r52.isEmpty() == true) goto L5;
        Iterator r43 = r52.iterator();
    L11:
        if (r43.hasNext() == false) goto L15;
        Object r02 = r43.next();
        if ((((Throwable) r02) instanceof CancellationException) == true) goto L11;
    L16:
        Throwable r03 = (Throwable) r02;
        if (r03 == null) goto L19;
        return r03;
    L19:
        Throwable r44 = (Throwable) r52.get(0);
        if ((r44 instanceof H0) == false) goto L32;
        Iterator r53 = r52.iterator();
    L23:
        if (r53.hasNext() == false) goto L29;
        Object r04 = r53.next();
        Throwable r22 = (Throwable) r04;
        if (r22 == r44) goto L23;
        if ((r22 instanceof H0) == false) goto L23;
        r12 = r04;
    L29:
        Throwable r13 = (Throwable) r12;
        if (r13 == null) goto L32;
        return r13;
    L32:
        return r44;
    L15:
        r02 = null;
        goto L16
    L5:
        if (r42.d() == true) goto L7;
        return null;
    L7:
        return new C0304k0(t(), null, this);
    }

    @Override // L5.InterfaceC0302j0
    public final S invokeOnCompletion(boolean r22, boolean r32, B5.c r42) {
        if (r22 == false) goto L4;
        AbstractC0308m0 r23 = new C0300i0(r42);
    L6:
        return G(r32, r23);
    L4:
        r23 = new T(r42, 1);
        goto L6
    }

    public void P() {
    }

    public void E(I0.f r12) {
        throw r12;
    }

    public void O(Object r12) {
    }

    public void l(Object r12) {
    }
}
