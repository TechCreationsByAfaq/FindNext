package f5;

import A.AbstractC0028w;
import Y5.AbstractC0551b;
import e5.AbstractC1032d;
import java.io.EOFException;
import java.io.OutputStream;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class r extends AbstractC1032d {

    /* renamed from: a, reason: collision with root package name */
    public final Y5.g f12099a;

    public r(Y5.g r12) {
        this.f12099a = r12;
    }

    @Override // e5.AbstractC1032d, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f12099a.b();
    }

    @Override // e5.AbstractC1032d
    public final AbstractC1032d e(int r52) {
        Y5.g r02 = new Y5.g();
        r02.i(r52, this.f12099a);
        return new r(r02);
    }

    @Override // e5.AbstractC1032d
    public final void f(OutputStream r11, int r12) {
        long r6 = r12;
        Y5.g r122 = this.f12099a;
        r122.getClass();
        kotlin.jvm.internal.l.g(r11, "out");
        AbstractC0551b.e(r122.f7555b, 0, r6);
        Y5.u r02 = r122.f7554a;
    L4:
        if (r6 <= 0) goto L8;
        kotlin.jvm.internal.l.d(r02);
        int r13 = (int) Math.min(r6, r02.f7585c - r02.f7584b);
        r11.write(r02.f7583a, r02.f7584b, r13);
        int r22 = r02.f7584b + r13;
        r02.f7584b = r22;
        long r8 = r13;
        r122.f7555b -= r8;
        r6 = r6 - r8;
        if (r22 != r02.f7585c) goto L4;
        Y5.u r14 = r02.a();
        r122.f7554a = r14;
        Y5.v.a(r02);
        r02 = r14;
        goto L4
    }

    @Override // e5.AbstractC1032d
    public final void h(ByteBuffer r12) {
        throw new UnsupportedOperationException();
    }

    @Override // e5.AbstractC1032d
    public final void k(byte[] r32, int r42, int r52) {
    L2:
        if (r52 <= 0) goto L8;
        int r02 = this.f12099a.q(r32, r42, r52);
        if (r02 == (-1)) goto L7;
        r52 = r52 - r02;
        r42 = r42 + r02;
        goto L2
    L7:
        throw new IndexOutOfBoundsException(AbstractC0028w.o("EOF trying to read ", r52, " bytes"));
    }

    @Override // e5.AbstractC1032d
    public final int m() {
        return this.f12099a.s() & 255;
    L5:
        e = move-exception;
        throw new IndexOutOfBoundsException(e.getMessage());
    }

    @Override // e5.AbstractC1032d
    public final int n() {
        return (int) this.f12099a.f7555b;
    }

    @Override // e5.AbstractC1032d
    public final void p(int r42) {
        this.f12099a.A(r42);     // Catch: EOFException -> L4
        return;
    L4:
        e = move-exception;
        throw new IndexOutOfBoundsException(e.getMessage());
    }
}
