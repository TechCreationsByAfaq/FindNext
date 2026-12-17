package e5;

import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.InvalidMarkException;
import java.util.ArrayDeque;
import java.util.Iterator;

/* renamed from: e5.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1097z extends AbstractC1032d {

    /* renamed from: e, reason: collision with root package name */
    public static final e2 f11845e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final e2 f11846f = null;

    /* renamed from: l, reason: collision with root package name */
    public static final e2 f11847l = null;

    /* renamed from: m, reason: collision with root package name */
    public static final e2 f11848m = null;

    /* renamed from: n, reason: collision with root package name */
    public static final e2 f11849n = null;

    /* renamed from: a, reason: collision with root package name */
    public final ArrayDeque f11850a;

    /* renamed from: b, reason: collision with root package name */
    public ArrayDeque f11851b;

    /* renamed from: c, reason: collision with root package name */
    public int f11852c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f11853d;

    static {
        f11845e = new e2(2);
        f11846f = new e2(3);
        f11847l = new e2(4);
        f11848m = new e2(5);
        f11849n = new e2(6);
    }

    public C1097z() {
        new ArrayDeque(2);
        this.f11850a = new ArrayDeque();
    }

    @Override // e5.AbstractC1032d
    public final void c() {
        ArrayDeque r02 = this.f11851b;
        ArrayDeque r12 = this.f11850a;
        if (r02 != null) goto L6;
        this.f11851b = new ArrayDeque(Math.min(r12.size(), 16));
    L6:
        if (this.f11851b.isEmpty() == true) goto L8;
        ((AbstractC1032d) this.f11851b.remove()).close();
        goto L6
    L8:
        this.f11853d = true;
        AbstractC1032d r03 = (AbstractC1032d) r12.peek();
        if (r03 == null) goto L14;
        r03.c();
        return;
    }

    @Override // e5.AbstractC1032d, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    L2:
        ArrayDeque r02 = this.f11850a;
        if (r02.isEmpty() == true) goto L6;
        ((AbstractC1032d) r02.remove()).close();
        goto L2
    L6:
        if (this.f11851b != null) goto L8;
        return;
    L8:
        if (this.f11851b.isEmpty() == true) goto L13;
        ((AbstractC1032d) this.f11851b.remove()).close();
        goto L8
    }

    @Override // e5.AbstractC1032d
    public final boolean d() {
        Iterator r02 = this.f11850a.iterator();
    L4:
        if (r02.hasNext() == false) goto L9;
        if (((AbstractC1032d) r02.next()).d() == true) goto L4;
        return false;
    L9:
        return true;
    }

    @Override // e5.AbstractC1032d
    public final AbstractC1032d e(int r8) {
        if (r8 <= 0) goto L4;
        b(r8);
        this.f11852c -= r8;
        AbstractC1032d r02 = null;
        C1097z r12 = null;
    L6:
        ArrayDeque r22 = this.f11850a;
        AbstractC1032d r32 = (AbstractC1032d) r22.peek();
        int r42 = r32.n();
        if (r42 <= r8) goto L10;
        AbstractC1032d r82 = r32.e(r8);
        int r33 = 0;
    L14:
        if (r02 != null) goto L16;
        r02 = r82;
    L23:
        if (r33 <= 0) goto L24;
        r8 = r33;
        goto L6
    L24:
        return r02;
    L16:
        if (r12 != null) goto L22;
        int r43 = 2;
        if (r33 == 0) goto L21;
        r43 = Math.min(r22.size() + 2, 16);
    L21:
        r12 = new C1097z(r43);
        r12.q(r02);
        r02 = r12;
    L22:
        r12.q(r82);
        goto L23
    L10:
        if (this.f11853d == false) goto L12;
        AbstractC1032d r34 = r32.e(r42);
        r();
    L13:
        AbstractC1032d r6 = r34;
        r33 = r8 - r42;
        r82 = r6;
        goto L14
    L12:
        r34 = (AbstractC1032d) r22.poll();
        goto L13
    L4:
        return AbstractC1084u1.f11822a;
    }

    @Override // e5.AbstractC1032d
    public final void f(OutputStream r32, int r42) {
        s(f11849n, r42, r32, 0);
    }

    @Override // e5.AbstractC1032d
    public final void h(ByteBuffer r42) {
        t(f11848m, r42.remaining(), r42, 0);
    }

    @Override // e5.AbstractC1032d
    public final void k(byte[] r22, int r32, int r42) {
        t(f11847l, r42, r22, r32);
    }

    @Override // e5.AbstractC1032d
    public final int m() {
        return t(f11845e, 1, null, 0);
    }

    @Override // e5.AbstractC1032d
    public final int n() {
        return this.f11852c;
    }

    @Override // e5.AbstractC1032d
    public final void o() {
        if (this.f11853d == false) goto L12;
        ArrayDeque r02 = this.f11850a;
        AbstractC1032d r12 = (AbstractC1032d) r02.peek();
        if (r12 == null) goto L7;
        int r22 = r12.n();
        r12.o();
        int r32 = this.f11852c;
        this.f11852c = (r12.n() - r22) + r32;
    L7:
        AbstractC1032d r13 = (AbstractC1032d) this.f11851b.pollLast();
        if (r13 == null) goto L10;
        r13.o();
        r02.addFirst(r13);
        int r23 = this.f11852c;
        this.f11852c = r13.n() + r23;
        goto L7
    L10:
        return;
    L12:
        throw new InvalidMarkException();
    }

    @Override // e5.AbstractC1032d
    public final void p(int r42) {
        t(f11846f, r42, null, 0);
    }

    public final void q(AbstractC1032d r6) {
        boolean r02 = this.f11853d;
        ArrayDeque r12 = this.f11850a;
        if (r02 == true) goto L5;
    L7:
        boolean r03 = false;
    L9:
        if ((r6 instanceof C1097z) == true) goto L11;
        r12.add(r6);
        this.f11852c = r6.n() + this.f11852c;
    L16:
        if (r03 == false) goto L20;
        ((AbstractC1032d) r12.peek()).c();
        return;
    L20:
        return;
    L11:
        C1097z r62 = (C1097z) r6;
    L13:
        if (r62.f11850a.isEmpty() == true) goto L15;
        r12.add((AbstractC1032d) r62.f11850a.remove());
        goto L13
    L15:
        this.f11852c += r62.f11852c;
        r62.f11852c = 0;
        r62.close();
        goto L16
    L5:
        if (r12.isEmpty() == false) goto L7;
        r03 = true;
        goto L9
    }

    public final void r() {
        boolean r02 = this.f11853d;
        ArrayDeque r12 = this.f11850a;
        if (r02 == false) goto L7;
        this.f11851b.add((AbstractC1032d) r12.remove());
        AbstractC1032d r03 = (AbstractC1032d) r12.peek();
        if (r03 == null) goto L9;
        r03.c();
        return;
    L9:
        return;
    L7:
        ((AbstractC1032d) r12.remove()).close();
    }

    public final int s(InterfaceC1094y r42, int r52, Object r6, int r7) {
        b(r52);
        ArrayDeque r02 = this.f11850a;
        if (r02.isEmpty() == true) goto L7;
        if (((AbstractC1032d) r02.peek()).n() != 0) goto L7;
        r();
    L7:
        if (r52 <= 0) goto L13;
        if (r02.isEmpty() == true) goto L13;
        AbstractC1032d r12 = (AbstractC1032d) r02.peek();
        int r22 = Math.min(r52, r12.n());
        r7 = r42.b(r12, r22, r6, r7);
        r52 = r52 - r22;
        this.f11852c -= r22;
        if (((AbstractC1032d) r02.peek()).n() != 0) goto L7;
        r();
    L13:
        if (r52 > 0) goto L16;
        return r7;
    L16:
        throw new AssertionError("Failed executing read operation");
    }

    public final int t(e2 r12, int r22, Object r32, int r42) {
        return s(r12, r22, r32, r42);
    L4:
        e = move-exception;
        throw new AssertionError(e);
    }

    public C1097z(int r32) {
        new ArrayDeque(2);
        this.f11850a = new ArrayDeque(r32);
    }
}
