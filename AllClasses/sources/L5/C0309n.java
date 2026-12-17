package L5;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import o5.C1510j;
import o5.C1514n;
import s5.InterfaceC1690d;
import s5.InterfaceC1696j;
import t5.EnumC1740a;
import u5.InterfaceC1784d;

/* renamed from: L5.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0309n extends N implements InterfaceC0305l, InterfaceC1784d, N0 {

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f3616f = null;

    /* renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f3617l = null;

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f3618m = null;
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    /* renamed from: d, reason: collision with root package name */
    public final InterfaceC1690d f3619d;

    /* renamed from: e, reason: collision with root package name */
    public final InterfaceC1696j f3620e;

    static {
        f3616f = AtomicIntegerFieldUpdater.newUpdater(C0309n.class, "_decisionAndIndex$volatile");
        f3617l = AtomicReferenceFieldUpdater.newUpdater(C0309n.class, Object.class, "_state$volatile");
        f3618m = AtomicReferenceFieldUpdater.newUpdater(C0309n.class, Object.class, "_parentHandle$volatile");
    }

    public C0309n(int r12, InterfaceC1690d r22) {
        super(r12);
        this.f3619d = r22;
        this.f3620e = r22.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = C0285b.f3584a;
    }

    public static Object D(A0 r6, Object r7, int r8, B5.f r9) {
        if ((r7 instanceof C0318w) == false) goto L6;
        return r7;
    L6:
        if (F.u(r8) == false) goto L20;
        if (r9 != null) goto L13;
        if ((r6 instanceof InterfaceC0303k) == true) goto L13;
        return r7;
    L13:
        if ((r6 instanceof InterfaceC0303k) == false) goto L16;
        InterfaceC0303k r62 = (InterfaceC0303k) r6;
    L17:
        CancellationException r42 = null;
        return new C0317v(r7, r62, r9, r42, 16);
    L16:
        r62 = null;
        goto L17
    L20:
        return r7;
    }

    public static void y(A0 r32, Object r42) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + r32 + ", already has " + r42).toString());
    }

    public final void A() {
        InterfaceC1690d r02 = this.f3619d;
        Throwable r22 = null;
        if ((r02 instanceof Q5.f) == false) goto L5;
        Q5.f r03 = (Q5.f) r02;
    L6:
        if (r03 == null) goto L31;
    L7:
        AtomicReferenceFieldUpdater r12 = Q5.f.f5966m;
        Object r32 = r12.get(r03);
        C.y r42 = Q5.a.f5957c;
        if (r32 != r42) goto L16;
    L10:
        if (r12.compareAndSet(r03, r42, this) == true) goto L20;
        if (r12.get(r03) == r42) goto L10;
    L20:
        if (r22 == null) goto L39;
        n();
        f(r22);
        return;
    L39:
        return;
    L16:
        if ((r32 instanceof Throwable) == false) goto L30;
    L18:
        if (r12.compareAndSet(r03, r32, null) == true) goto L19;
        if (r12.get(r03) == r32) goto L18;
        throw new IllegalArgumentException("Failed requirement.");
    L19:
        r22 = (Throwable) r32;
        goto L20
    L30:
        throw new IllegalStateException(("Inconsistent state " + r32).toString());
    L31:
        return;
    L5:
        r03 = null;
        goto L6
    }

    public final void B(Object r52, int r6, B5.f r7) {
    L2:
        AtomicReferenceFieldUpdater r02 = f3617l;
        Object r12 = r02.get(this);
        if ((r12 instanceof A0) == false) goto L16;
        Object r22 = D((A0) r12, r52, r6, r7);
    L6:
        if (r02.compareAndSet(this, r12, r22) == true) goto L8;
        if (r02.get(this) == r12) goto L6;
    L8:
        if (x() == true) goto L10;
        n();
    L10:
        p(r6);
        return;
    L16:
        if ((r12 instanceof C0311o) == false) goto L23;
        C0311o r13 = (C0311o) r12;
        r13.getClass();
        if (C0311o.f3622c.compareAndSet(r13, 0, 1) == false) goto L23;
        if (r7 == null) goto L28;
        k(r7, r13.f3650a, r52);
        return;
    L28:
        return;
    L23:
        throw new IllegalStateException(("Already resumed, but proposed with update " + r52).toString());
    }

    public final void C(AbstractC0321z r52) {
        C1514n r02 = C1514n.f14137a;
        InterfaceC1690d r12 = this.f3619d;
        if ((r12 instanceof Q5.f) == false) goto L5;
        Q5.f r13 = (Q5.f) r12;
    L6:
        if (r13 == null) goto L8;
        AbstractC0321z r14 = r13.f5967d;
    L9:
        if (r14 != r52) goto L11;
        int r53 = 4;
    L12:
        B(r02, r53, null);
        return;
    L11:
        r53 = this.f3563c;
        goto L12
    L8:
        r14 = null;
        goto L9
    L5:
        r13 = null;
        goto L6
    }

    public final C.y E(Object r6, B5.f r7) {
    L2:
        AtomicReferenceFieldUpdater r02 = f3617l;
        Object r12 = r02.get(this);
        boolean r22 = r12 instanceof A0;
        C.y r32 = F.f3541a;
        if (r22 == false) goto L14;
        Object r23 = D((A0) r12, r6, this.f3563c, r7);
    L6:
        if (r02.compareAndSet(this, r12, r23) == true) goto L8;
        if (r02.get(this) == r12) goto L6;
    L8:
        if (x() == true) goto L10;
        n();
    L10:
        return r32;
    L14:
        boolean r62 = r12 instanceof C0317v;
        return null;
    }

    @Override // L5.N0
    public final void a(Q5.r r52, int r6) {
    L2:
        AtomicIntegerFieldUpdater r02 = f3616f;
        int r12 = r02.get(this);
        if ((r12 & 536870911) != 536870911) goto L9;
        if (r02.compareAndSet(this, r12, ((r12 >> 29) << 29) + r6) == false) goto L2;
        v(r52);
        return;
    L9:
        throw new IllegalStateException("invokeOnCancellation should be called at most once");
    }

    @Override // L5.N
    public final void b(CancellationException r10) {
    L2:
        AtomicReferenceFieldUpdater r02 = f3617l;
        Object r7 = r02.get(this);
        if ((r7 instanceof A0) == true) goto L34;
        if ((r7 instanceof C0318w) == true) goto L6;
        if ((r7 instanceof C0317v) == true) goto L9;
        C0317v r8 = new C0317v(r7, null, null, r10, 14);
    L28:
        if (r02.compareAndSet(this, r7, r8) == true) goto L29;
        if (r02.get(this) == r7) goto L28;
    L29:
        return;
    L9:
        C0317v r12 = (C0317v) r7;
        if (r12.f3646e != null) goto L25;
        C0317v r22 = C0317v.a(r12, null, r10, 15);
    L13:
        if (r02.compareAndSet(this, r7, r22) == true) goto L14;
        if (r02.get(this) == r7) goto L13;
    L14:
        InterfaceC0303k r03 = r12.f3643b;
        if (r03 == null) goto L17;
        i(r03, r10);
    L17:
        B5.f r04 = r12.f3644c;
        if (r04 == null) goto L47;
        k(r04, r10, r12.f3642a);
        return;
    L47:
        return;
    L25:
        throw new IllegalStateException("Must be called at most once");
    L6:
        return;
    L34:
        throw new IllegalStateException("Not completed");
    }

    @Override // L5.N
    public final InterfaceC1690d c() {
        return this.f3619d;
    }

    @Override // L5.N
    public final Throwable d(Object r12) {
        Throwable r13 = super.d(r12);
        if (r13 != null) goto L7;
        return null;
    L7:
        return r13;
    }

    @Override // L5.N
    public final Object e(Object r22) {
        if ((r22 instanceof C0317v) == true) goto L5;
        return r22;
    L5:
        return ((C0317v) r22).f3642a;
    }

    @Override // L5.InterfaceC0305l
    public final boolean f(Throwable r9) {
    L2:
        AtomicReferenceFieldUpdater r02 = f3617l;
        Object r12 = r02.get(this);
        boolean r32 = false;
        if ((r12 instanceof A0) == false) goto L4;
        if ((r12 instanceof InterfaceC0303k) == false) goto L8;
    L9:
        r32 = true;
    L10:
        if (r9 != null) goto L12;
        Throwable r42 = new CancellationException("Continuation " + this + " was cancelled normally");
    L13:
        C0311o r22 = new C0311o(r42, r32);
    L15:
        if (r02.compareAndSet(this, r12, r22) == true) goto L16;
        if (r02.get(this) == r12) goto L15;
    L16:
        A0 r03 = (A0) r12;
        if ((r03 instanceof InterfaceC0303k) == false) goto L20;
        i((InterfaceC0303k) r12, r9);
    L23:
        if (x() == true) goto L25;
        n();
    L25:
        p(this.f3563c);
        return true;
    L20:
        if ((r03 instanceof Q5.r) == false) goto L23;
        l((Q5.r) r12, r9);
        goto L23
    L12:
        r42 = r9;
        goto L13
    L8:
        if ((r12 instanceof Q5.r) == false) goto L10;
    L4:
        return false;
    }

    @Override // u5.InterfaceC1784d
    public final InterfaceC1784d getCallerFrame() {
        InterfaceC1690d r02 = this.f3619d;
        if ((r02 instanceof InterfaceC1784d) == true) goto L7;
        return null;
    L7:
        return (InterfaceC1784d) r02;
    }

    @Override // s5.InterfaceC1690d
    public final InterfaceC1696j getContext() {
        return this.f3620e;
    }

    @Override // L5.N
    public final Object h() {
        return f3617l.get(this);
    }

    public final void i(InterfaceC0303k r32, Throwable r42) {
        r32.a(r42);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        F.q(new I0.f("Exception in invokeOnCancellation handler for " + this, th), this.f3620e);
    }

    @Override // L5.InterfaceC0305l
    public final void j(Object r22, B5.f r32) {
        B(r22, this.f3563c, r32);
    }

    public final void k(B5.f r32, Throwable r42, Object r52) {
        InterfaceC1696j r02 = this.f3620e;
        r32.invoke(r42, r52, r02);     // Catch: Throwable -> L5
        return;
    L5:
        th = move-exception;
        F.q(new I0.f("Exception in resume onCancellation handler for " + this, th), r02);
    }

    public final void l(Q5.r r42, Throwable r52) {
        InterfaceC1696j r53 = this.f3620e;
        int r02 = f3616f.get(this) & 536870911;
        if (r02 == 536870911) goto L10;
        r42.h(r02, r53);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        F.q(new I0.f("Exception in invokeOnCancellation handler for " + this, th), r53);
        return;
    L10:
        throw new IllegalStateException("The index for Segment.onCancellation(..) is broken");
    }

    @Override // L5.InterfaceC0305l
    public final C.y m(Object r12, B5.f r22) {
        return E(r12, r22);
    }

    public final void n() {
        AtomicReferenceFieldUpdater r02 = f3618m;
        S r12 = (S) r02.get(this);
        if (r12 != null) goto L5;
        return;
    L5:
        r12.a();
        r02.set(this, z0.f3654a);
    }

    @Override // L5.InterfaceC0305l
    public final void o(Object r12) {
        p(this.f3563c);
    }

    public final void p(int r52) {
    L2:
        AtomicIntegerFieldUpdater r02 = f3616f;
        int r12 = r02.get(this);
        int r22 = r12 >> 29;
        if (r22 != 0) goto L5;
        if (r02.compareAndSet(this, r12, 1073741824 + (536870911 & r12)) == false) goto L2;
        return;
    L5:
        if (r22 != 1) goto L35;
        InterfaceC1690d r13 = this.f3619d;
        if (r52 != 4) goto L9;
        boolean r23 = true;
    L10:
        if (r23 == false) goto L12;
    L32:
        F.A(this, r13, r23);
        return;
    L12:
        if ((r13 instanceof Q5.f) == false) goto L32;
        if (F.u(r52) != F.u(this.f3563c)) goto L32;
        Q5.f r53 = (Q5.f) r13;
        AbstractC0321z r24 = r53.f5967d;
        InterfaceC1696j r54 = r53.f5968e.getContext();
        if (Q5.a.j(r24, r54) == false) goto L18;
        Q5.a.i(r24, r54, this);
        return;
    L18:
        AbstractC0284a0 r55 = G0.a();
        if (r55.o() == false) goto L21;
        r55.f(this);
        return;
    L21:
        r55.n(true);
        F.A(this, r13, true);     // Catch: Throwable -> L26
    L23:
        if (r55.q() == true) goto L23;
    L25:
        r55.e(true);
        return;
    L26:
        th = move-exception;
        g(th);     // Catch: Throwable -> L29
    L29:
        th = move-exception;
        r55.e(true);
        throw th;
    L9:
        r23 = false;
        goto L10
    L35:
        throw new IllegalStateException("Already resumed");
    }

    public Throwable q(v0 r12) {
        return r12.getCancellationException();
    }

    public final Object r() {
        boolean r02 = x();
    L3:
        AtomicIntegerFieldUpdater r12 = f3616f;
        int r22 = r12.get(this);
        int r32 = r22 >> 29;
        if (r32 != 0) goto L6;
        if (r12.compareAndSet(this, r22, 536870912 + (536870911 & r22)) == false) goto L3;
        if (((S) f3618m.get(this)) != null) goto L31;
        t();
    L31:
        if (r02 == false) goto L34;
        A();
    L34:
        return EnumC1740a.f15587a;
    L6:
        if (r32 != 2) goto L25;
        if (r02 == false) goto L9;
        A();
    L9:
        Object r03 = f3617l.get(this);
        if ((r03 instanceof C0318w) == true) goto L23;
        if (F.u(this.f3563c) == false) goto L21;
        A r13 = A.f3530b;
        InterfaceC0302j0 r14 = (InterfaceC0302j0) this.f3620e.get(r13);
        if (r14 == null) goto L21;
        if (r14.isActive() == true) goto L21;
        CancellationException r04 = r14.getCancellationException();
        b(r04);
        throw r04;
    L21:
        return e(r03);
    L23:
        throw ((C0318w) r03).f3650a;
    L25:
        throw new IllegalStateException("Already suspended");
    }

    @Override // s5.InterfaceC1690d
    public final void resumeWith(Object r32) {
        Throwable r02 = C1510j.a(r32);
        if (r02 == null) goto L6;
        r32 = new C0318w(r02, false);
    L6:
        B(r32, this.f3563c, null);
    }

    public final void s() {
        S r02 = t();
        if (r02 != null) goto L6;
        return;
    L6:
        if ((f3617l.get(this) instanceof A0) == true) goto L9;
        r02.a();
        z0 r03 = z0.f3654a;
        f3618m.set(this, r03);
        return;
    }

    public final S t() {
        A r02 = A.f3530b;
        InterfaceC0302j0 r03 = (InterfaceC0302j0) this.f3620e.get(r02);
        if (r03 != null) goto L5;
        return null;
    L5:
        S r04 = F.r(r03, true, new C0312p(this, 0));
    L6:
        AtomicReferenceFieldUpdater r22 = f3618m;
        if (r22.compareAndSet(this, null, r04) == true) goto L11;
        if (r22.get(this) == null) goto L6;
    L11:
        return r04;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder();
        r02.append(z());
        r02.append('(');
        r02.append(F.D(this.f3619d));
        r02.append("){");
        Object r12 = f3617l.get(this);
        if ((r12 instanceof A0) == false) goto L6;
        String r13 = "Active";
    L9:
        r02.append(r13);
        r02.append("}@");
        r02.append(F.n(this));
        return r02.toString();
    L6:
        if ((r12 instanceof C0311o) == false) goto L8;
        r13 = "Cancelled";
        goto L9
    L8:
        r13 = "Completed";
        goto L9
    }

    public final void u(B5.c r32) {
        v(new C0301j(r32, 1));
    }

    public final void v(A0 r10) {
    L2:
        AtomicReferenceFieldUpdater r02 = f3617l;
        Object r7 = r02.get(this);
        if ((r7 instanceof C0285b) == true) goto L5;
        Throwable r22 = null;
        if ((r7 instanceof InterfaceC0303k) == true) goto L63;
        if ((r7 instanceof Q5.r) == true) goto L63;
        if ((r7 instanceof C0318w) == true) goto L16;
        if ((r7 instanceof C0317v) == true) goto L35;
        if ((r10 instanceof Q5.r) == true) goto L55;
        C0317v r8 = new C0317v(r7, (InterfaceC0303k) r10, null, null, 28);
    L58:
        if (r02.compareAndSet(this, r7, r8) == true) goto L59;
        if (r02.get(this) == r7) goto L58;
    L59:
        return;
    L55:
        return;
    L35:
        C0317v r12 = (C0317v) r7;
        if (r12.f3643b != null) goto L51;
        if ((r10 instanceof Q5.r) == true) goto L39;
        InterfaceC0303k r32 = (InterfaceC0303k) r10;
        Throwable r42 = r12.f3646e;
        if (r42 != null) goto L42;
        C0317v r13 = C0317v.a(r12, r32, null, 29);
    L46:
        if (r02.compareAndSet(this, r7, r13) == true) goto L47;
        if (r02.get(this) == r7) goto L46;
    L47:
        return;
    L42:
        i(r32, r42);
        return;
    L39:
        return;
    L51:
        y(r10, r7);
        throw null;
    L16:
        C0318w r03 = (C0318w) r7;
        r03.getClass();
        if (C0318w.f3649b.compareAndSet(r03, 0, 1) == true) goto L19;
        y(r10, r7);
        throw null;
    L19:
        if ((r7 instanceof C0311o) == true) goto L21;
        return;
    L21:
        if ((r7 instanceof C0318w) == true) goto L24;
        r03 = null;
    L24:
        if (r03 == null) goto L27;
        r22 = r03.f3650a;
    L27:
        if ((r10 instanceof InterfaceC0303k) == false) goto L29;
        i((InterfaceC0303k) r10, r22);
        return;
    L29:
        l((Q5.r) r10, r22);
        return;
    L63:
        y(r10, r7);
        throw null;
    L5:
        if (r02.compareAndSet(this, r7, r10) == true) goto L6;
        if (r02.get(this) == r7) goto L5;
    }

    public final boolean w() {
        return f3617l.get(this) instanceof A0;
    }

    public final boolean x() {
        if (this.f3563c != 2) goto L7;
        InterfaceC1690d r12 = this.f3619d;
        kotlin.jvm.internal.l.e(r12, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        AtomicReferenceFieldUpdater r02 = Q5.f.f5966m;
        if (r02.get((Q5.f) r12) == null) goto L7;
        return true;
    L7:
        return false;
    }

    public String z() {
        return "CancellableContinuation";
    }
}
