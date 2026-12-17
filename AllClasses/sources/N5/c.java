package N5;

import A.AbstractC0028w;
import C.y;
import L5.C0309n;
import L5.F;
import L5.InterfaceC0305l;
import L5.N0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.A;
import o5.C1514n;
import p5.AbstractC1546l;
import s5.AbstractC1693g;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public class c implements g {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f4302b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f4303c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f4304d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f4305e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f4306f = null;

    /* renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f4307l = null;

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f4308m = null;

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f4309n = null;

    /* renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f4310o = null;
    private volatile /* synthetic */ Object _closeCause$volatile;

    /* renamed from: a, reason: collision with root package name */
    public final int f4311a;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;

    static {
        f4302b = AtomicLongFieldUpdater.newUpdater(c.class, "sendersAndCloseStatus$volatile");
        f4303c = AtomicLongFieldUpdater.newUpdater(c.class, "receivers$volatile");
        f4304d = AtomicLongFieldUpdater.newUpdater(c.class, "bufferEnd$volatile");
        f4305e = AtomicLongFieldUpdater.newUpdater(c.class, "completedExpandBuffersAndPauseFlag$volatile");
        f4306f = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "sendSegment$volatile");
        f4307l = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "receiveSegment$volatile");
        f4308m = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "bufferEndSegment$volatile");
        f4309n = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_closeCause$volatile");
        f4310o = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "closeHandler$volatile");
    }

    public c(int r9) {
        this.f4311a = r9;
        if (r9 < 0) goto L17;
        k r02 = e.f4313a;
        if (r9 != 0) goto L7;
        long r03 = 0;
    L11:
        this.bufferEnd$volatile = r03;
        this.completedExpandBuffersAndPauseFlag$volatile = f4304d.get(this);
        k r92 = new k(0, null, this, 3);
        this.sendSegment$volatile = r92;
        this.receiveSegment$volatile = r92;
        if (w() == false) goto L14;
        r92 = e.f4313a;
        kotlin.jvm.internal.l.e(r92, "null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>");
    L14:
        this.bufferEndSegment$volatile = r92;
        this._closeCause$volatile = e.f4329s;
        return;
    L7:
        if (r9 == Integer.MAX_VALUE) goto L9;
        r03 = r9;
        goto L11
    L9:
        r03 = Long.MAX_VALUE;
        goto L11
    L17:
        throw new IllegalArgumentException(AbstractC0028w.o("Invalid channel capacity: ", r9, ", should be >=0").toString());
    }

    public static boolean B(Object r32) {
        if ((r32 instanceof InterfaceC0305l) == false) goto L7;
        kotlin.jvm.internal.l.e(r32, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
        return e.a((InterfaceC0305l) r32, C1514n.f14137a, null);
    L7:
        throw new IllegalStateException(("Unexpected waiter: " + r32).toString());
    }

    public static final k b(c r12, long r13, k r15) {
        r12.getClass();
        k r02 = e.f4313a;
        d r03 = d.f4312a;
    L3:
        Object r14 = Q5.a.b(r15, r13, r03);
        if (Q5.a.e(r14) == true) goto L22;
        Q5.r r22 = Q5.a.c(r14);
    L6:
        AtomicReferenceFieldUpdater r32 = f4306f;
        Q5.r r42 = (Q5.r) r32.get(r12);
        if (r42.f5997c >= r22.f5997c) goto L22;
        if (r22.j() == false) goto L3;
    L13:
        if (r32.compareAndSet(r12, r42, r22) == true) goto L15;
        if (r32.get(r12) == r42) goto L13;
        if (r22.f() == false) goto L6;
        r22.e();
        goto L6
    L15:
        if (r42.f() == false) goto L22;
        r42.e();
    L22:
        boolean r04 = Q5.a.e(r14);
        AtomicLongFieldUpdater r33 = f4303c;
        if (r04 == false) goto L27;
        r12.u();
        if ((r15.f5997c * e.f4314b) >= r33.get(r12)) goto L53;
        r15.b();
        return null;
    L53:
        return null;
    L27:
        k r152 = (k) Q5.a.c(r14);
        long r05 = r152.f5997c;
        if (r05 <= r13) goto L39;
        long r132 = e.f4314b * r05;
    L30:
        AtomicLongFieldUpdater r43 = f4302b;
        long r6 = r43.get(r12);
        long r8 = 1152921504606846975L & r6;
        if (r8 >= r132) goto L36;
        if (r43.compareAndSet(r12, r6, r8 + (((int) (r6 >> 60)) << 60)) == false) goto L30;
    L36:
        if ((r05 * e.f4314b) >= r33.get(r12)) goto L55;
        r152.b();
        return null;
    L55:
        return null;
    L39:
        return r152;
    }

    public static final void d(c r02, Object r12, C0309n r22) {
        r02.getClass();
        r22.resumeWith(K2.h.s(r02.q()));
    }

    public static final int f(c r42, k r52, int r6, Object r7, long r8, Object r10, boolean r11) {
        r42.getClass();
        r52.n(r6, r7);
        if (r11 == true) goto L28;
        Object r02 = r52.l(r6);
        if (r02 != null) goto L18;
        if (r42.h(r8) == true) goto L10;
        if (r10 != null) goto L15;
        return 3;
    L15:
        if (r52.k(r6, null, r10) == false) goto L27;
        return 2;
    L27:
        return r42.D(r52, r6, r7, r8, r10, r11);
    L10:
        if (r52.k(r6, null, e.f4316d) == false) goto L27;
        return 1;
    L18:
        if ((r02 instanceof N0) == false) goto L27;
        r52.n(r6, null);
        if (r42.A(r02, r7) == false) goto L22;
        r52.o(r6, e.f4320i);
        return 0;
    L22:
        y r43 = e.f4321k;
        if (r52.f4337f.getAndSet((r6 * 2) + 1, r43) == r43) goto L25;
        r52.m(r6, true);
    L25:
        return 5;
    L28:
        return r42.D(r52, r6, r7, r8, r10, r11);
    }

    public static void s(c r7) {
        r7.getClass();
        AtomicLongFieldUpdater r02 = f4305e;
        if ((r02.addAndGet(r7, 1) & 4611686018427387904L) != 0) goto L5;
        return;
    L5:
        if ((r02.get(r7) & 4611686018427387904L) != 0) goto L5;
    }

    public final boolean A(Object r32, Object r42) {
        if ((r32 instanceof b) == false) goto L6;
        kotlin.jvm.internal.l.e(r32, "null cannot be cast to non-null type kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator<E of kotlinx.coroutines.channels.BufferedChannel>");
        b r33 = (b) r32;
        C0309n r02 = r33.f4300b;
        kotlin.jvm.internal.l.d(r02);
        r33.f4300b = null;
        r33.f4299a = r42;
        Boolean r43 = Boolean.TRUE;
        r33.f4301c.getClass();
        return e.a(r02, r43, null);
    L6:
        if ((r32 instanceof InterfaceC0305l) == false) goto L10;
        kotlin.jvm.internal.l.e(r32, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<E of kotlinx.coroutines.channels.BufferedChannel>");
        return e.a((InterfaceC0305l) r32, r42, null);
    L10:
        throw new IllegalStateException(("Unexpected receiver type: " + r32).toString());
    }

    public final Object C(k r9, int r10, long r11, Object r13) {
        Object r02 = r9.l(r10);
        AtomicReferenceArray r22 = r9.f4337f;
        AtomicLongFieldUpdater r52 = f4302b;
        if (r02 != null) goto L14;
        if (r11 < (r52.get(this) & 1152921504606846975L)) goto L19;
        if (r13 != null) goto L10;
        return e.f4324n;
    L10:
        if (r9.k(r10, r02, r13) == false) goto L19;
        m();
        return e.f4323m;
    L19:
        Object r03 = r9.l(r10);
        if (r03 == null) goto L53;
        if (r03 == e.f4317e) goto L53;
        if (r03 == e.f4316d) goto L27;
        y r6 = e.j;
        if (r03 == r6) goto L87;
        if (r03 == e.f4319h) goto L88;
        if (r03 == e.f4322l) goto L37;
        if (r03 == e.g) goto L19;
        if (r9.k(r10, r03, e.f4318f) == false) goto L19;
        boolean r112 = r03 instanceof v;
        if (r112 == false) goto L46;
        r03 = ((v) r03).f4349a;
    L46:
        if (B(r03) == false) goto L48;
        r9.o(r10, e.f4320i);
        m();
        Object r113 = r22.get(r10 * 2);
        r9.n(r10, null);
        return r113;
    L48:
        r9.o(r10, r6);
        r9.i();
        if (r112 == false) goto L91;
        m();
    L91:
        return e.f4325o;
    L37:
        m();
        return e.f4325o;
    L88:
        return e.f4325o;
    L87:
        return e.f4325o;
    L27:
        if (r9.k(r10, r03, e.f4320i) == false) goto L19;
        m();
        Object r114 = r22.get(r10 * 2);
        r9.n(r10, null);
        return r114;
    L53:
        if (r11 < (r52.get(this) & 1152921504606846975L)) goto L55;
        if (r13 == null) goto L93;
        if (r9.k(r10, r03, r13) == false) goto L19;
        m();
        return e.f4323m;
    L93:
        return e.f4324n;
    L55:
        if (r9.k(r10, r03, e.f4319h) == false) goto L19;
        m();
        return e.f4325o;
    L14:
        if (r02 != e.f4316d) goto L19;
        if (r9.k(r10, r02, e.f4320i) == false) goto L19;
        m();
        Object r115 = r22.get(r10 * 2);
        r9.n(r10, null);
        return r115;
    }

    public final int D(k r6, int r7, Object r8, long r9, Object r11, boolean r12) {
    L2:
        Object r02 = r6.l(r7);
        if (r02 == null) goto L5;
        if (r02 != e.f4317e) goto L27;
        if (r6.k(r7, r02, e.f4316d) == false) goto L2;
        return 1;
    L27:
        y r92 = e.f4321k;
        if (r02 != r92) goto L32;
        r6.n(r7, null);
        return 5;
    L32:
        if (r02 != e.f4319h) goto L36;
        r6.n(r7, null);
        return 5;
    L36:
        if (r02 != e.f4322l) goto L39;
        r6.n(r7, null);
        u();
        return 4;
    L39:
        r6.n(r7, null);
        if ((r02 instanceof v) == false) goto L43;
        r02 = ((v) r02).f4349a;
    L43:
        if (A(r02, r8) == false) goto L46;
        r6.o(r7, e.f4320i);
        return 0;
    L46:
        if (r6.f4337f.getAndSet((r7 * 2) + 1, r92) == r92) goto L68;
        r6.m(r7, true);
        return 5;
    L68:
        return 5;
    L5:
        if (h(r9) == false) goto L10;
        if (r12 == true) goto L10;
        if (r6.k(r7, null, e.f4316d) == false) goto L2;
        return 1;
    L10:
        if (r12 == true) goto L12;
        if (r11 == null) goto L16;
        if (r6.k(r7, null, r11) == false) goto L2;
        return 2;
    L16:
        return 3;
    L12:
        if (r6.k(r7, null, e.j) == false) goto L2;
        r6.i();
        return 4;
    }

    public final void E(long r19) {
        if (w() == false) goto L5;
        return;
    L5:
        AtomicLongFieldUpdater r7 = f4304d;
        if (r7.get(this) <= r19) goto L5;
        int r02 = e.f4315c;
        int r12 = 0;
    L8:
        AtomicLongFieldUpdater r9 = f4305e;
        if (r12 >= r02) goto L16;
        long r22 = r7.get(this);
        if (r22 != (r9.get(this) & 4611686018427387903L)) goto L15;
        if (r22 != r7.get(this)) goto L15;
        return;
    L15:
        r12 = r12 + 1;
    L16:
        long r23 = r9.get(this);
        if (r9.compareAndSet(this, r23, 4611686018427387904L + (r23 & 4611686018427387903L)) == false) goto L16;
    L18:
        long r03 = r7.get(this);
        long r24 = r9.get(this);
        long r42 = r24 & 4611686018427387903L;
        if ((r24 & 4611686018427387904L) == 0) goto L21;
        boolean r14 = true;
    L23:
        if (r03 == r42) goto L25;
    L29:
        if (r14 == true) goto L18;
        r9.compareAndSet(this, r24, r42 + 4611686018427387904L);
        goto L18
    L25:
        if (r03 != r7.get(this)) goto L29;
    L26:
        long r25 = r9.get(this);
        if (r9.compareAndSet(this, r25, r25 & 4611686018427387903L) == false) goto L26;
        return;
    L21:
        r14 = false;
        goto L23
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [L5.n] */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r17v0, types: [N5.c, java.lang.Object] */
    @Override // N5.t
    public final Object a(AbstractC1789i r18) {
        AtomicReferenceFieldUpdater r02 = f4307l;
        k r12 = (k) r02.get(this);
    L3:
        AtomicLongFieldUpdater r8 = f4302b;
        if (t(r8.get(this), true) == true) goto L69;
        AtomicLongFieldUpdater r10 = f4303c;
        long r11 = r10.getAndIncrement(this);
        long r22 = e.f4314b;
        long r42 = r11 / r22;
        int r13 = (int) (r11 % r22);
        if (r12.f5997c == r42) goto L11;
        k r23 = n(r42, r12);
        if (r23 == null) goto L3;
        k r14 = r23;
    L12:
        Object r15 = C(r14, r13, r11, null);
        y r152 = e.f4323m;
        if (r15 == r152) goto L68;
        y r43 = e.f4325o;
        if (r15 != r43) goto L21;
        if (r11 >= r()) goto L19;
        r14.b();
    L19:
        r12 = r14;
        goto L3
    L21:
        if (r15 != e.f4324n) goto L65;
        C0309n r52 = F.p(AbstractC1693g.H(r18));
        Object r16 = C(r14, r13, r11, r52);     // Catch: Throwable -> L61
        if (r16 != r152) goto L27;
        C0309n r153 = r52;
        r153.a(r14, r13);     // Catch: Throwable -> L32
    L60:
        Object r17 = r153.r();
        EnumC1740a r03 = EnumC1740a.f15587a;
        return r17;
    L27:
        r153 = r52;
        if (r16 == r43) goto L30;
        r14.b();     // Catch: Throwable -> L32
    L55:
        r153.j(r16, null);     // Catch: Throwable -> L32
        goto L60
    L30:
        if (r11 >= r()) goto L34;
        r14.b();     // Catch: Throwable -> L32
    L34:
        k r04 = (k) r02.get(this);     // Catch: Throwable -> L32
    L36:
        if (t(r8.get(this), true) == true) goto L37;
        long r112 = r10.getAndIncrement(this);     // Catch: Throwable -> L32
        long r19 = e.f4314b;     // Catch: Throwable -> L32
        long r32 = r112 / r19;     // Catch: Throwable -> L32
        int r142 = (int) (r112 % r19);     // Catch: Throwable -> L32
        if (r04.f5997c == r32) goto L44;
        k r110 = n(r32, r04);     // Catch: Throwable -> L32
        if (r110 == null) goto L36;
        r04 = r110;
    L44:
        r16 = C(r04, r142, r112, r153);     // Catch: Throwable -> L32
        if (r16 == e.f4323m) goto L46;
        if (r16 != e.f4325o) goto L53;
        if (r112 >= r()) goto L36;
        r04.b();     // Catch: Throwable -> L32
        goto L36
    L53:
        if (r16 == e.f4324n) goto L57;
        r04.b();     // Catch: Throwable -> L32
        goto L55
    L57:
        throw new IllegalStateException("unexpected");     // Catch: Throwable -> L32
    L46:
        r153.a(r04, r142);     // Catch: Throwable -> L32
        goto L60
    L37:
        r153.resumeWith(K2.h.s(p()));     // Catch: Throwable -> L32
    L32:
        th = th;
        ?? r154 = r152;
    L63:
        r154.A();
        throw th;
    L61:
        th = th;
        r154 = r52;
        goto L63
    L65:
        r14.b();
        return r15;
    L68:
        throw new IllegalStateException("unexpected");
    L11:
        r14 = r12;
        goto L12
    L69:
        Throwable r05 = p();
        int r111 = Q5.s.f5998a;
        throw r05;
    }

    @Override // N5.u
    public final boolean c(Throwable r22) {
        return j(r22, false);
    }

    @Override // N5.t
    public final void cancel(CancellationException r22) {
        if (r22 != null) goto L4;
        r22 = new CancellationException("Channel was cancelled");
    L4:
        j(r22, true);
    }

    @Override // N5.t
    public final Object e() {
        AtomicLongFieldUpdater r02 = f4303c;
        long r12 = r02.get(this);
        AtomicLongFieldUpdater r32 = f4302b;
        long r42 = r32.get(this);
        if (t(r42, true) == true) goto L5;
        long r43 = r42 & 1152921504606846975L;
        Object r22 = j.f4334b;
        if (r12 < r43) goto L9;
        return r22;
    L9:
        Object r13 = e.f4321k;
        k r44 = (k) f4307l.get(this);
    L11:
        if (t(r32.get(this), true) == true) goto L50;
        long r132 = r02.getAndIncrement(this);
        long r7 = e.f4314b;
        long r9 = r132 / r7;
        int r52 = (int) (r132 % r7);
        if (r44.f5997c == r9) goto L19;
        k r72 = n(r9, r44);
        if (r72 == null) goto L11;
        r44 = r72;
    L19:
        Object r73 = C(r44, r52, r132, r13);
        if (r73 == e.f4323m) goto L22;
        if (r73 != e.f4325o) goto L34;
        if (r132 >= r()) goto L11;
        r44.b();
        goto L11
    L34:
        if (r73 == e.f4324n) goto L39;
        r44.b();
        r22 = r73;
    L37:
        return r22;
    L39:
        throw new IllegalStateException("unexpected");
    L22:
        if ((r13 instanceof N0) == false) goto L24;
        N0 r14 = (N0) r13;
    L25:
        if (r14 == null) goto L27;
        r14.a(r44, r52);
    L27:
        E(r132);
        r44.i();
        goto L37
    L24:
        r14 = null;
        goto L25
    L50:
        return new h(o());
    L5:
        return new h(o());
    }

    @Override // N5.u
    public Object g(Object r23) {
        AtomicLongFieldUpdater r9 = f4302b;
        long r02 = r9.get(this);
        if (t(r02, false) == false) goto L5;
        boolean r03 = false;
    L6:
        i r14 = j.f4334b;
        if (r03 == false) goto L9;
        return r14;
    L9:
        I1.i r15 = e.j;
        k r04 = (k) f4306f.get(this);
    L10:
        long r12 = r9.getAndIncrement(this);
        long r16 = r12 & 1152921504606846975L;
        boolean r18 = t(r12, false);
        int r7 = e.f4314b;
        long r13 = r7;
        long r32 = r16 / r13;
        int r6 = (int) (r16 % r13);
        if (r04.f5997c == r32) goto L17;
        k r17 = b(this, r32, r04);
        if (r17 == null) goto L14;
        k r42 = r17;
    L18:
        k r19 = r42;
        int r05 = f(this, r42, r6, r23, r16, r15, r18);
        C1514n r110 = C1514n.f14137a;
        if (r05 == 0) goto L49;
        if (r05 == 1) goto L66;
        if (r05 == 2) goto L38;
        if (r05 == 3) goto L37;
        if (r05 == 4) goto L33;
        if (r05 != 5) goto L31;
        r19.b();
    L31:
        r04 = r19;
        goto L10
    L33:
        if (r16 >= f4303c.get(this)) goto L63;
        r19.b();
    L63:
        return new h(q());
    L37:
        throw new IllegalStateException("unexpected");
    L38:
        if (r18 == false) goto L41;
        r19.i();
        return new h(q());
    L41:
        if ((r15 instanceof N0) == false) goto L43;
        N0 r152 = (N0) r15;
    L44:
        if (r152 == null) goto L46;
        k r06 = r19;
        r152.a(r06, r6 + r7);
    L47:
        r06.i();
        return r14;
    L46:
        r06 = r19;
        goto L47
    L43:
        r152 = null;
    L66:
        return r110;
    L49:
        r19.b();
        goto L66
    L14:
        if (r18 == false) goto L10;
        return new h(q());
    L17:
        r42 = r04;
        goto L18
    L5:
        r03 = !h(r02 & 1152921504606846975L);
        goto L6
    }

    public final boolean h(long r52) {
        if (r52 >= f4304d.get(this)) goto L5;
    L8:
        return true;
    L5:
        if (r52 < (f4303c.get(this) + this.f4311a)) goto L8;
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // N5.u
    public Object i(Object r27, InterfaceC1690d r28) {
        AtomicReferenceFieldUpdater r10 = f4306f;
        k r12 = (k) r10.get(this);
    L3:
        AtomicLongFieldUpdater r11 = f4302b;
        long r22 = r11.getAndIncrement(this);
        long r14 = r22 & 1152921504606846975L;
        boolean r16 = t(r22, false);
        int r7 = e.f4314b;
        long r23 = r7;
        long r42 = r14 / r23;
        int r6 = (int) (r14 % r23);
        long r24 = r12.f5997c;
        C1514n r32 = C1514n.f14137a;
        if (r24 == r42) goto L12;
        k r25 = b(this, r42, r12);
        if (r25 == null) goto L7;
        k r52 = r25;
    L13:
        k r20 = r52;
        int r13 = f(this, r52, r6, r27, r14, null, r16);
        if (r13 == 0) goto L114;
        if (r13 == 1) goto L149;
        if (r13 == 2) goto L110;
        AtomicLongFieldUpdater r53 = f4303c;
        if (r13 == 3) goto L33;
        if (r13 == 4) goto L27;
        if (r13 != 5) goto L25;
        r20.b();
    L25:
        r12 = r20;
        goto L3
    L27:
        if (r14 >= r53.get(this)) goto L29;
        r20.b();
    L29:
        Object r33 = y(r27, r28);
        if (r33 != EnumC1740a.f15587a) goto L149;
        return r33;
    L33:
        C0309n r282 = F.p(AbstractC1693g.H(r28));
        int r15 = f(this, r20, r6, r27, r14, r282, false);     // Catch: Throwable -> L74
        if (r15 == 0) goto L99;
        if (r15 != 1) goto L38;
    L89:
        C0309n r17 = r282;
        C1514n r34 = r32;
        r17.resumeWith(r34);     // Catch: Throwable -> L83
    L101:
        Object r02 = r17.r();
        EnumC1740a r18 = EnumC1740a.f15587a;
        if (r02 == r18) goto L105;
        r02 = r34;
    L105:
        if (r02 == r18) goto L148;
        return r34;
    L148:
        return r02;
    L38:
        if (r15 != 2) goto L40;
        r17 = r282;
        r34 = r32;
        r17.a(r20, r6 + r7);     // Catch: Throwable -> L83
        goto L101
    L40:
        if (r15 != 4) goto L42;
        r17 = r282;
        r34 = r32;
        if (r14 >= r53.get(this)) goto L97;
        r20.b();     // Catch: Throwable -> L83
    L97:
        d(this, r27, r17);     // Catch: Throwable -> L83
        goto L101
    L42:
        if (r15 != 5) goto L93;
        r20.b();     // Catch: Throwable -> L74
        k r19 = (k) r10.get(this);     // Catch: Throwable -> L74
    L44:
        long r26 = r11.getAndIncrement(this);     // Catch: Throwable -> L74
        long r232 = r26 & 1152921504606846975L;     // Catch: Throwable -> L74
        boolean r162 = t(r26, false);     // Catch: Throwable -> L74
        int r8 = e.f4314b;     // Catch: Throwable -> L74
        long r29 = r8;
        long r43 = r232 / r29;     // Catch: Throwable -> L74
        int r72 = (int) (r232 % r29);     // Catch: Throwable -> L74
        if (r19.f5997c == r43) goto L59;
        k r210 = b(this, r43, r19);     // Catch: Throwable -> L57
        if (r210 != null) goto L56;
        if (r162 == false) goto L44;
        C0309n r54 = r282;
        d(this, r27, r54);     // Catch: Throwable -> L54
        r17 = r54;
    L53:
        r34 = r32;
    L54:
        th = th;
    L55:
        C0309n r110 = r54;
    L107:
        r110.A();
        throw th;
    L56:
        C0309n r55 = r282;
        k r62 = r210;
    L60:
        r282 = r55;
        k r21 = r62;
        int r111 = f(this, r62, r72, r27, r232, r282, r162);     // Catch: Throwable -> L74
        if (r111 == 0) goto L90;
        if (r111 == 1) goto L89;
        if (r111 == 2) goto L85;
        if (r111 == 3) goto L82;
        if (r111 == 4) goto L77;
        if (r111 != 5) goto L73;
        r21.b();     // Catch: Throwable -> L74
    L73:
        r19 = r21;
        goto L44
    L77:
        if (r232 >= r53.get(this)) goto L79;
        r21.b();     // Catch: Throwable -> L74
    L79:
        r17 = r282;
    L80:
        d(this, r27, r17);     // Catch: Throwable -> L83
        goto L53
    L82:
        throw new IllegalStateException("unexpected");     // Catch: Throwable -> L83
    L85:
        r17 = r282;
        if (r162 == false) goto L88;
        r21.i();     // Catch: Throwable -> L83
        goto L80
    L88:
        r17.a(r21, r72 + r8);     // Catch: Throwable -> L83
        goto L53
    L90:
        r17 = r282;
        r34 = r32;
        r21.b();     // Catch: Throwable -> L83
    L91:
        r17.resumeWith(r34);     // Catch: Throwable -> L83
    L57:
        th = th;
        r54 = r282;
        goto L55
    L59:
        r55 = r282;
        r62 = r19;
        goto L60
    L93:
        throw new IllegalStateException("unexpected");     // Catch: Throwable -> L83
    L99:
        r17 = r282;
        r34 = r32;
        r20.b();     // Catch: Throwable -> L83
    L83:
        th = th;
        r110 = r15;
    L74:
        th = th;
        r110 = r282;
        goto L107
    L110:
        if (r16 == false) goto L151;
        r20.i();
        r02 = y(r27, r28);
        if (r02 == EnumC1740a.f15587a) goto L148;
        return r32;
    L151:
        return r32;
    L149:
        return r32;
    L114:
        r20.b();
        return r32;
    L7:
        if (r16 == false) goto L3;
        r02 = y(r27, r28);
        if (r02 == EnumC1740a.f15587a) goto L148;
        return r32;
    L12:
        r52 = r12;
        goto L13
    }

    @Override // N5.t
    public final b iterator() {
        return new b(this);
    }

    public final boolean j(Throwable r14, boolean r15) {
        AtomicLongFieldUpdater r9 = f4302b;
        if (r15 == false) goto L8;
    L4:
        long r52 = r9.get(this);
        if (((int) (r52 >> 60)) != 0) goto L8;
        k r7 = e.f4313a;
        if (r9.compareAndSet(this, r52, (1 << 60) + (r52 & 1152921504606846975L)) == false) goto L4;
    L8:
        y r32 = e.f4329s;
    L9:
        AtomicReferenceFieldUpdater r42 = f4309n;
        if (r42.compareAndSet(this, r32, r14) == true) goto L11;
        if (r42.get(this) == r32) goto L9;
        boolean r11 = false;
    L16:
        if (r15 == false) goto L20;
    L17:
        long r53 = r9.get(this);
        if (r9.compareAndSet(this, r53, (3 << 60) + (r53 & 1152921504606846975L)) == false) goto L17;
    L29:
        u();
        if (r11 == false) goto L43;
    L31:
        AtomicReferenceFieldUpdater r142 = f4310o;
        Object r152 = r142.get(this);
        if (r152 != null) goto L34;
        y r02 = e.f4327q;
    L36:
        if (r142.compareAndSet(this, r152, r02) == true) goto L37;
        if (r142.get(this) == r152) goto L36;
    L37:
        if (r152 == null) goto L43;
        A.d(1, r152);
        ((B5.c) r152).invoke(o());
        goto L43
    L34:
        r02 = e.f4328r;
    L43:
        return r11;
    L20:
        long r54 = r9.get(this);
        int r143 = (int) (r54 >> 60);
        if (r143 == 0) goto L26;
        if (r143 != 1) goto L29;
        long r144 = r54 & 1152921504606846975L;
        long r33 = 3;
    L28:
        if (r9.compareAndSet(this, r54, (r33 << 60) + r144) == false) goto L20;
    L26:
        r144 = r54 & 1152921504606846975L;
        r33 = 2;
        goto L28
    L11:
        r11 = true;
        goto L16
    }

    public final k k(long r13) {
        Object r02 = f4308m.get(this);
        k r12 = (k) f4306f.get(this);
        if (r12.f5997c <= ((k) r02).f5997c) goto L5;
        r02 = r12;
    L5:
        k r14 = (k) f4307l.get(this);
        if (r14.f5997c <= ((k) r02).f5997c) goto L8;
        r02 = r14;
    L8:
        Q5.b r03 = (Q5.b) r02;
    L9:
        r03.getClass();
        Object r15 = Q5.b.f5961a.get(r03);
        y r22 = Q5.a.f5955a;
        Object r32 = null;
        if (r15 == r22) goto L16;
        Q5.b r16 = (Q5.b) r15;
        if (r16 == null) goto L14;
        r03 = r16;
    L14:
        AtomicReferenceFieldUpdater r17 = Q5.b.f5961a;
        if (r17.compareAndSet(r03, null, r22) == true) goto L16;
        if (r17.get(r03) == null) goto L14;
    L16:
        k r04 = (k) r03;
        if (v() == false) goto L43;
        k r18 = r04;
    L19:
        int r52 = e.f4314b - 1;
    L21:
        if ((-1) >= r52) goto L37;
        long r10 = (r18.f5997c * e.f4314b) + r52;
        if (r10 < f4303c.get(this)) goto L24;
    L25:
        Object r8 = r18.l(r52);
        if (r8 == null) goto L34;
        if (r8 == e.f4317e) goto L34;
        if (r8 != e.f4316d) goto L36;
    L41:
        if (r10 == (-1)) goto L43;
        l(r10);
    L36:
        r52 = r52 - 1;
    L34:
        if (r18.k(r52, r8, e.f4322l) == false) goto L25;
        r18.i();
    L24:
        r10 = -1;
        goto L41
    L37:
        r18 = (k) ((Q5.b) Q5.b.f5962b.get(r18));
        if (r18 != null) goto L19;
    L43:
        k r19 = r04;
    L44:
        if (r19 == null) goto L69;
        int r53 = e.f4314b - 1;
    L46:
        if ((-1) >= r53) goto L68;
        if (((r19.f5997c * e.f4314b) + r53) < r13) goto L69;
    L49:
        Object r6 = r19.l(r53);
        if (r6 == null) goto L65;
        if (r6 == e.f4317e) goto L65;
        if ((r6 instanceof v) == true) goto L57;
        if ((r6 instanceof N0) == false) goto L67;
        if (r19.k(r53, r6, e.f4322l) == false) goto L49;
        r32 = Q5.a.f(r32, r6);
        r19.m(r53, true);
    L67:
        r53 = r53 - 1;
        goto L46
    L57:
        if (r19.k(r53, r6, e.f4322l) == false) goto L49;
        r32 = Q5.a.f(r32, ((v) r6).f4349a);
        r19.m(r53, true);
    L65:
        if (r19.k(r53, r6, e.f4322l) == false) goto L49;
        r19.i();
        goto L67
    L68:
        r19 = (k) ((Q5.b) Q5.b.f5962b.get(r19));
    L69:
        if (r32 != null) goto L71;
    L76:
        return r04;
    L71:
        if ((r32 instanceof ArrayList) == true) goto L73;
        z((N0) r32, true);
        goto L76
    L73:
        ArrayList r33 = (ArrayList) r32;
        int r132 = r33.size() - 1;
    L74:
        if ((-1) >= r132) goto L76;
        z((N0) r33.get(r132), true);
        r132 = r132 - 1;
        goto L74
    }

    public final void l(long r11) {
        k r02 = (k) f4307l.get(this);
    L3:
        AtomicLongFieldUpdater r12 = f4303c;
        long r8 = r12.get(this);
        if (r11 < Math.max(this.f4311a + r8, f4304d.get(this))) goto L5;
        if (r12.compareAndSet(this, r8, r8 + 1) == false) goto L3;
        long r13 = e.f4314b;
        long r32 = r8 / r13;
        int r14 = (int) (r8 % r13);
        if (r02.f5997c == r32) goto L15;
        k r22 = n(r32, r02);
        if (r22 == null) goto L3;
        r02 = r22;
    L15:
        if (C(r02, r14, r8, null) == e.f4325o) goto L17;
        r02.b();
        goto L3
    L17:
        if (r8 >= r()) goto L3;
        r02.b();
        goto L3
    }

    public final void m() {
        if (w() == false) goto L5;
        return;
    L5:
        AtomicReferenceFieldUpdater r7 = f4308m;
        k r8 = (k) r7.get(this);
    L6:
        long r9 = f4304d.getAndIncrement(this);
        long r02 = r9 / e.f4314b;
        if (r() <= r9) goto L9;
        if (r8.f5997c == r02) goto L54;
        d r22 = d.f4312a;
    L18:
        Object r32 = Q5.a.b(r8, r02, r22);
        if (Q5.a.e(r32) == true) goto L37;
        Q5.r r42 = Q5.a.c(r32);
    L21:
        Q5.r r52 = (Q5.r) r7.get(this);
        if (r52.f5997c >= r42.f5997c) goto L37;
        if (r42.j() == false) goto L18;
    L28:
        if (r7.compareAndSet(this, r52, r42) == true) goto L30;
        if (r7.get(this) == r52) goto L28;
        if (r42.f() == false) goto L21;
        r42.e();
        goto L21
    L30:
        if (r52.f() == false) goto L37;
        r52.e();
    L37:
        k r11 = null;
        if (Q5.a.e(r32) == false) goto L40;
        u();
        x(r02, r8);
        s(this);
    L51:
        if (r11 == null) goto L6;
        r8 = r11;
        goto L54
    L40:
        k r23 = (k) Q5.a.c(r32);
        long r33 = r23.f5997c;
        if (r33 <= r02) goto L50;
        long r14 = r33 * e.f4314b;
        if (f4304d.compareAndSet(this, r9 + 1, r14) == false) goto L49;
        AtomicLongFieldUpdater r03 = f4305e;
        if ((r03.addAndGet(this, r14 - r9) & 4611686018427387904L) == 0) goto L51;
    L47:
        if ((r03.get(this) & 4611686018427387904L) == 0) goto L51;
    L49:
        s(this);
        goto L51
    L50:
        r11 = r23;
    L54:
        int r04 = (int) (r9 % e.f4314b);
        Object r12 = r8.l(r04);
        boolean r24 = r12 instanceof N0;
        AtomicLongFieldUpdater r34 = f4303c;
        if (r24 == false) goto L64;
        if (r9 < r34.get(this)) goto L64;
        if (r8.k(r04, r12, e.g) == false) goto L64;
        if (B(r12) == true) goto L62;
        r8.o(r04, e.j);
        r8.i();
    L79:
        s(this);
        goto L6
    L62:
        r8.o(r04, e.f4316d);
    L102:
        s(this);
        return;
    L64:
        Object r13 = r8.l(r04);
        if ((r13 instanceof N0) == true) goto L67;
        if (r13 == e.j) goto L79;
        if (r13 == null) goto L82;
        if (r13 == e.f4316d) goto L102;
        if (r13 == e.f4319h) goto L102;
        if (r13 == e.f4320i) goto L102;
        if (r13 == e.f4321k) goto L102;
        if (r13 == e.f4322l) goto L102;
        if (r13 == e.f4318f) goto L64;
        throw new IllegalStateException(("Unexpected cell state: " + r13).toString());
    L82:
        if (r8.k(r04, r13, e.f4317e) == false) goto L64;
    L67:
        if (r9 < r34.get(this)) goto L69;
        if (r8.k(r04, r13, e.g) == false) goto L64;
        if (B(r13) == true) goto L75;
        r8.o(r04, e.j);
        r8.i();
        goto L79
    L75:
        r8.o(r04, e.f4316d);
        goto L102
    L69:
        if (r8.k(r04, r13, new v((N0) r13)) == false) goto L64;
    L9:
        if (r8.f5997c < r02) goto L11;
    L13:
        s(this);
        return;
    L11:
        if (r8.c() == null) goto L13;
        x(r02, r8);
        goto L13
    }

    public final k n(long r12, k r14) {
        k r02 = e.f4313a;
        d r03 = d.f4312a;
    L3:
        Object r13 = Q5.a.b(r14, r12, r03);
        if (Q5.a.e(r13) == true) goto L23;
        Q5.r r22 = Q5.a.c(r13);
    L6:
        AtomicReferenceFieldUpdater r32 = f4307l;
        Q5.r r42 = (Q5.r) r32.get(this);
        if (r42.f5997c >= r22.f5997c) goto L23;
        if (r22.j() == false) goto L3;
    L13:
        if (r32.compareAndSet(this, r42, r22) == true) goto L15;
        if (r32.get(this) == r42) goto L13;
        if (r22.f() == false) goto L6;
        r22.e();
        goto L6
    L15:
        if (r42.f() == false) goto L23;
        r42.e();
    L23:
        if (Q5.a.e(r13) == false) goto L27;
        u();
        if ((r14.f5997c * e.f4314b) >= r()) goto L80;
        r14.b();
        return null;
    L80:
        return null;
    L27:
        k r142 = (k) Q5.a.c(r13);
        boolean r04 = w();
        long r33 = r142.f5997c;
        if (r04 == true) goto L46;
        if (r12 > (f4304d.get(this) / e.f4314b)) goto L46;
    L31:
        AtomicReferenceFieldUpdater r05 = f4308m;
        Q5.r r15 = (Q5.r) r05.get(this);
        if (r15.f5997c >= r33) goto L46;
        if (r142.j() == false) goto L46;
    L36:
        if (r05.compareAndSet(this, r15, r142) == true) goto L38;
        if (r05.get(this) == r15) goto L36;
        if (r142.f() == false) goto L31;
        r142.e();
        goto L31
    L38:
        if (r15.f() == false) goto L46;
        r15.e();
    L46:
        if (r33 <= r12) goto L57;
        long r122 = e.f4314b * r33;
    L48:
        AtomicLongFieldUpdater r52 = f4303c;
        long r7 = r52.get(this);
        if (r7 >= r122) goto L54;
        if (r52.compareAndSet(this, r7, r122) == false) goto L48;
    L54:
        if ((r33 * e.f4314b) >= r()) goto L82;
        r142.b();
        return null;
    L82:
        return null;
    L57:
        return r142;
    }

    public final Throwable o() {
        return (Throwable) f4309n.get(this);
    }

    public final Throwable p() {
        Throwable r02 = o();
        if (r02 == null) goto L5;
        return r02;
    L5:
        return new m("Channel was closed");
    }

    public final Throwable q() {
        Throwable r02 = o();
        if (r02 == null) goto L5;
        return r02;
    L5:
        return new n("Channel was closed");
    }

    public final long r() {
        return f4302b.get(this) & 1152921504606846975L;
    }

    public final boolean t(long r15, boolean r17) {
        int r02 = (int) (r15 >> 60);
        if (r02 != 0) goto L5;
        return false;
    L5:
        if (r02 == 1) goto L155;
        AtomicLongFieldUpdater r9 = f4303c;
        if (r02 != 2) goto L9;
        k(r15 & 1152921504606846975L);
        if (r17 == false) goto L156;
    L67:
        AtomicReferenceFieldUpdater r03 = f4307l;
        k r12 = (k) r03.get(this);
        long r22 = r9.get(this);
        if (r() <= r22) goto L156;
        long r42 = e.f4314b;
        long r10 = r22 / r42;
        if (r12.f5997c == r10) goto L77;
        r12 = n(r10, r12);
        if (r12 != null) goto L77;
        if (((k) r03.get(this)).f5997c >= r10) goto L67;
    L77:
        r12.b();
        int r04 = (int) (r22 % r42);
    L78:
        Object r43 = r12.l(r04);
        if (r43 == null) goto L108;
        if (r43 == e.f4317e) goto L108;
        if (r43 == e.f4316d) goto L157;
        if (r43 != e.j) goto L90;
    L110:
        f4303c.compareAndSet(this, r22, r22 + 1);
        goto L67
    L90:
        if (r43 == e.f4322l) goto L110;
        if (r43 == e.f4320i) goto L110;
        if (r43 == e.f4319h) goto L110;
        if (r43 == e.g) goto L158;
        if (r43 == e.f4318f) goto L110;
        if (r22 != r9.get(this)) goto L110;
        return false;
    L158:
        return false;
    L157:
        return false;
    L108:
        if (r12.k(r04, r43, e.f4319h) == false) goto L78;
        m();
    L156:
        return true;
    L9:
        if (r02 != 3) goto L64;
        k r05 = k(r15 & 1152921504606846975L);
        Object r23 = null;
    L11:
        int r32 = e.f4314b - 1;
    L13:
        if ((-1) >= r32) goto L53;
        long r122 = (r05.f5997c * e.f4314b) + r32;
    L15:
        Object r52 = r05.l(r32);
        if (r52 == e.f4320i) goto L55;
        if (r52 == e.f4316d) goto L20;
        if (r52 == e.f4317e) goto L50;
        if (r52 == null) goto L50;
        if ((r52 instanceof N0) == true) goto L41;
        if ((r52 instanceof v) == true) goto L41;
        y r102 = e.g;
        if (r52 == r102) goto L55;
        if (r52 == e.f4318f) goto L55;
        if (r52 == r102) goto L15;
    L52:
        r32 = r32 - 1;
    L41:
        if (r122 < r9.get(this)) goto L55;
        if ((r52 instanceof v) == false) goto L45;
        N0 r103 = ((v) r52).f4349a;
    L47:
        if (r05.k(r32, r52, e.f4322l) == false) goto L15;
        r23 = Q5.a.f(r23, r103);
        r05.n(r32, null);
        r05.i();
        goto L52
    L45:
        r103 = (N0) r52;
    L50:
        if (r05.k(r32, r52, e.f4322l) == false) goto L15;
        r05.i();
        goto L52
    L20:
        if (r122 < r9.get(this)) goto L55;
        if (r05.k(r32, r52, e.f4322l) == false) goto L15;
        r05.n(r32, null);
        r05.i();
    L55:
        if (r23 == null) goto L156;
        if ((r23 instanceof ArrayList) == true) goto L59;
        z((N0) r23, false);
        goto L156
    L59:
        ArrayList r24 = (ArrayList) r23;
        int r06 = r24.size() - 1;
    L60:
        if ((-1) >= r06) goto L156;
        z((N0) r24.get(r06), false);
        r06 = r06 - 1;
        goto L60
    L53:
        r05 = (k) ((Q5.b) Q5.b.f5962b.get(r05));
        if (r05 != null) goto L11;
    L64:
        throw new IllegalStateException(f5.f.q(r02, "unexpected close status: ").toString());
    L155:
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        StringBuilder r12 = new StringBuilder();
        int r22 = (int) (f4302b.get(this) >> 60);
        if (r22 == 2) goto L7;
        if (r22 != 3) goto L8;
        r12.append("cancelled,");
    L8:
        r12.append("capacity=" + this.f4311a + ',');
        r12.append("data=[");
        int r6 = 0;
        List r23 = AbstractC1546l.e0(new k[]{f4307l.get(this), f4306f.get(this), f4308m.get(this)});
        ArrayList r32 = new ArrayList();
        Iterator r24 = r23.iterator();
    L10:
        if (r24.hasNext() == false) goto L14;
        Object r42 = r24.next();
        if (((k) r42) == e.f4313a) goto L10;
        r32.add(r42);
        goto L10
    L14:
        Iterator r25 = r32.iterator();
        if (r25.hasNext() == false) goto L83;
        Object r33 = r25.next();
        if (r25.hasNext() == false) goto L25;
        long r8 = ((k) r33).f5997c;
    L20:
        Object r43 = r25.next();
        long r10 = ((k) r43).f5997c;
        if (r8 <= r10) goto L24;
        r33 = r43;
        r8 = r10;
    L24:
        if (r25.hasNext() == true) goto L20;
    L25:
        k r34 = (k) r33;
        long r102 = f4303c.get(this);
        long r122 = r();
    L26:
        int r26 = e.f4314b;
        int r44 = r6;
    L27:
        if (r44 >= r26) goto L70;
        long r82 = (r34.f5997c * e.f4314b) + r44;
        if (r82 >= r122) goto L31;
    L32:
        Object r15 = r34.l(r44);
        Object r62 = r34.f4337f.get(r44 * 2);
        if ((r15 instanceof InterfaceC0305l) == false) goto L43;
        if (r82 >= r102) goto L38;
        if (r82 < r122) goto L38;
        String r7 = "receive";
    L66:
        if (r62 == null) goto L68;
        r12.append("(" + r7 + ',' + r62 + "),");
    L69:
        r44 = r44 + 1;
        goto L27
    L68:
        r12.append(r7 + ',');
    L38:
        if (r82 >= r122) goto L41;
        if (r82 < r102) goto L41;
        r7 = "send";
    L41:
        r7 = "cont";
        goto L66
    L43:
        if ((r15 instanceof v) == false) goto L46;
        r7 = "EB(" + r15 + ')';
        goto L66
    L46:
        if (kotlin.jvm.internal.l.c(r15, e.f4318f) == false) goto L48;
    L65:
        r7 = "resuming_sender";
        goto L66
    L48:
        if (kotlin.jvm.internal.l.c(r15, e.g) == true) goto L65;
        if (r15 == null) goto L69;
        if (r15.equals(e.f4317e) == true) goto L69;
        if (r15.equals(e.f4320i) == true) goto L69;
        if (r15.equals(e.f4319h) == true) goto L69;
        if (r15.equals(e.f4321k) == true) goto L69;
        if (r15.equals(e.j) == true) goto L69;
        if (r15.equals(e.f4322l) == true) goto L69;
        r7 = r15.toString();
        goto L66
    L31:
        if (r82 < r102) goto L32;
    L73:
        if (r12.length() == 0) goto L80;
        if (r12.charAt(K5.f.o0(r12)) != ',') goto L77;
        kotlin.jvm.internal.l.f(r12.deleteCharAt(r12.length() - 1), "deleteCharAt(...)");
    L77:
        r12.append("]");
        return r12.toString();
    L80:
        throw new NoSuchElementException("Char sequence is empty.");
    L70:
        r34 = (k) r34.c();
        if (r34 == null) goto L73;
        r6 = 0;
        goto L26
    L83:
        throw new NoSuchElementException();
    L7:
        r12.append("closed,");
        goto L8
    }

    public final boolean u() {
        return t(f4302b.get(this), false);
    }

    public boolean v() {
        return false;
    }

    public final boolean w() {
        long r02 = f4304d.get(this);
        if (r02 != 0) goto L5;
    L8:
        return true;
    L5:
        if (r02 == Long.MAX_VALUE) goto L8;
        return false;
    }

    public final void x(long r52, k r7) {
    L3:
        if (r7.f5997c >= r52) goto L9;
        k r02 = (k) r7.c();
        if (r02 == null) goto L9;
        r7 = r02;
    L9:
        if (r7.d() == false) goto L14;
        k r53 = (k) r7.c();
        if (r53 == null) goto L14;
        r7 = r53;
    L14:
        AtomicReferenceFieldUpdater r54 = f4308m;
        Q5.r r6 = (Q5.r) r54.get(this);
        if (r6.f5997c >= r7.f5997c) goto L50;
        if (r7.j() == false) goto L9;
    L21:
        if (r54.compareAndSet(this, r6, r7) == true) goto L23;
        if (r54.get(this) == r6) goto L21;
        if (r7.f() == false) goto L14;
        r7.e();
        goto L14
    L23:
        if (r6.f() == false) goto L49;
        r6.e();
        return;
    L49:
        return;
    }

    public final Object y(Object r22, InterfaceC1690d r32) {
        C0309n r23 = new C0309n(1, AbstractC1693g.H(r32));
        r23.s();
        r23.resumeWith(K2.h.s(q()));
        Object r24 = r23.r();
        if (r24 != EnumC1740a.f15587a) goto L6;
        return r24;
    L6:
        return C1514n.f14137a;
    }

    public final void z(N0 r32, boolean r42) {
        if ((r32 instanceof InterfaceC0305l) == false) goto L10;
        InterfaceC1690d r33 = (InterfaceC1690d) r32;
        if (r42 == false) goto L7;
        Throwable r43 = p();
    L8:
        r33.resumeWith(K2.h.s(r43));
        return;
    L7:
        r43 = q();
        goto L8
    L10:
        if ((r32 instanceof b) == false) goto L17;
        b r34 = (b) r32;
        C0309n r44 = r34.f4300b;
        kotlin.jvm.internal.l.d(r44);
        r34.f4300b = null;
        r34.f4299a = e.f4322l;
        Throwable r35 = r34.f4301c.o();
        if (r35 != null) goto L14;
        r44.resumeWith(Boolean.FALSE);
        return;
    L14:
        r44.resumeWith(K2.h.s(r35));
        return;
    L17:
        throw new IllegalStateException(("Unexpected waiter: " + r32).toString());
    }
}
