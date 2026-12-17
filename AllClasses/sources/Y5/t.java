package Y5;

import java.io.EOFException;
import java.nio.ByteBuffer;
import s5.AbstractC1693g;

/* loaded from: classes.dex */
public final class t implements i {

    /* renamed from: a, reason: collision with root package name */
    public final z f7580a;

    /* renamed from: b, reason: collision with root package name */
    public final g f7581b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f7582c;

    public t(z r22) {
        kotlin.jvm.internal.l.g(r22, "source");
        this.f7580a = r22;
        this.f7581b = new g();
    }

    @Override // Y5.z
    public final B a() {
        return this.f7580a.a();
    }

    public final boolean b() {
        if (this.f7582c == true) goto L12;
        g r02 = this.f7581b;
        if (r02.m() == true) goto L7;
    L9:
        return false;
    L7:
        if (this.f7580a.g(8192, r02) != (-1)) goto L9;
        return true;
    L12:
        throw new IllegalStateException("closed");
    }

    public final long c(byte r10, long r11, long r13) {
        if (this.f7582c == true) goto L21;
        long r112 = 0;
        if (0 > r13) goto L19;
    L7:
        if (r112 >= r13) goto L26;
        g r02 = this.f7581b;
        long r12 = r02.o(r10, r112, r13);
        if (r12 != (-1)) goto L17;
        long r14 = r02.f7555b;
        if (r14 >= r13) goto L27;
        if (this.f7580a.g(8192, r02) == (-1)) goto L28;
        r112 = Math.max(r112, r14);
        goto L7
    L28:
        return -1;
    L27:
        return -1;
    L17:
        return r12;
    L26:
        return -1;
    L19:
        throw new IllegalArgumentException(S0.r.p("fromIndex=0 toIndex=", r13).toString());
    L21:
        throw new IllegalStateException("closed");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() {
        if (this.f7582c == true) goto L6;
        this.f7582c = true;
        this.f7580a.close();
        this.f7581b.b();
        return;
    }

    public final byte d() {
        q(1);
        return this.f7581b.s();
    }

    public final j e(long r22) {
        q(r22);
        return this.f7581b.u(r22);
    }

    public final void f(long r52, g r7) {
        g r02 = this.f7581b;
        q(r52);     // Catch: EOFException -> L10
        long r12 = r02.f7555b;
        if (r12 < r52) goto L8;
        r7.i(r52, r02);
        return;
    L8:
        r7.i(r12, r02);
        throw new EOFException();
    L10:
        e = move-exception;
        r7.j(r02);
        throw e;
    }

    @Override // Y5.z
    public final long g(long r6, g r8) {
        kotlin.jvm.internal.l.g(r8, "sink");
        if (r6 < 0) goto L16;
        if (this.f7582c == true) goto L14;
        g r22 = this.f7581b;
        if (r22.f7555b != 0) goto L12;
        if (this.f7580a.g(8192, r22) != (-1)) goto L12;
        return -1;
    L12:
        return r22.g(Math.min(r6, r22.f7555b), r8);
    L14:
        throw new IllegalStateException("closed");
    L16:
        throw new IllegalArgumentException(S0.r.p("byteCount < 0: ", r6).toString());
    }

    public final long h() {
        q(1);
        int r11 = 0;
    L3:
        int r12 = r11 + 1;
        boolean r13 = p(r12);
        g r14 = this.f7581b;
        if (r13 == false) goto L18;
        byte r9 = r14.n(r11);
        if (r9 < 48) goto L8;
        if (r9 > 57) goto L8;
    L13:
        r11 = r12;
    L8:
        if (r9 < 97) goto L10;
        if (r9 <= 102) goto L13;
    L10:
        if (r9 < 65) goto L14;
        if (r9 <= 70) goto L13;
    L14:
        if (r11 != 0) goto L18;
        AbstractC1693g.p(16);
        AbstractC1693g.p(16);
        String r32 = Integer.toString(r9, 16);
        kotlin.jvm.internal.l.f(r32, "toString(this, checkRadix(radix))");
        throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(r32));
    L18:
        long r112 = 0;
        if (r14.f7555b == 0) goto L56;
        long r92 = 0;
        int r16 = 0;
        boolean r17 = false;
    L21:
        u r132 = r14.f7554a;
        kotlin.jvm.internal.l.d(r132);
        int r15 = r132.f7584b;
        int r18 = r132.f7585c;
        int r19 = r16;
    L22:
        if (r15 >= r18) goto L44;
        byte r113 = r132.f7583a[r15];
        if (r113 < 48) goto L27;
        if (r113 > 57) goto L27;
        int r122 = r113 - 48;
    L34:
        if ((r92 & (-1152921504606846976L)) != 0) goto L36;
        r92 = (r92 << 4) | r122;
        r15 = r15 + 1;
        r19 = r19 + 1;
        r112 = 0;
        goto L22
    L36:
        g r110 = new g();
        r110.I(r92);
        r110.H(r113);
        throw new NumberFormatException("Number too large: ".concat(r110.z()));
    L27:
        if (r113 < 97) goto L30;
        if (r113 > 102) goto L30;
        r122 = r113 - 87;
    L30:
        if (r113 < 65) goto L38;
        if (r113 > 70) goto L38;
        r122 = r113 - 55;
    L38:
        int r123 = r19;
        long r20 = 0;
        if (r123 == 0) goto L42;
        r17 = true;
    L45:
        if (r15 != r18) goto L47;
        r14.f7554a = r132.a();
        v.a(r132);
    L48:
        if (r17 == true) goto L53;
        if (r14.f7554a == null) goto L53;
        r16 = r123;
        r112 = r20;
    L53:
        r14.f7555b -= r123;
        return r92;
    L47:
        r132.f7584b = r15;
        goto L48
    L42:
        char[] r33 = Z5.b.f7625a;
        throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(new String(new char[]{r33[(r113 >> 4) & 15], r33[r113 & 15]})));
    L44:
        r20 = r112;
        r123 = r19;
        goto L45
    L56:
        throw new EOFException();
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.f7582c;
    }

    public final int k() {
        q(4);
        return this.f7581b.w();
    }

    public final int m() {
        q(4);
        int r02 = this.f7581b.w();
        int r12 = ((((-16777216) & r02) >>> 24) | ((16711680 & r02) >>> 8)) | ((65280 & r02) << 8);
        return ((r02 & 255) << 24) | r12;
    }

    public final short n() {
        q(2);
        return this.f7581b.x();
    }

    public final String o(long r22) {
        if (r22 < 0) goto L26;
        if (r22 != Long.MAX_VALUE) goto L7;
        long r13 = Long.MAX_VALUE;
    L8:
        long r02 = c((byte) 10, 0, r13);
        g r32 = this.f7581b;
        if (r02 == (-1)) goto L12;
        return Z5.a.a(r02, r32);
    L12:
        if (r13 < Long.MAX_VALUE) goto L14;
    L23:
        g r03 = new g();
        r32.h(r03, 0, Math.min(32, r32.f7555b));
        throw new EOFException("\\n not found: limit=" + Math.min(r32.f7555b, r22) + " content=" + r03.u(r03.f7555b).d() + 8230);
    L14:
        if (p(r13) == false) goto L23;
        if (r32.n(r13 - 1) != 13) goto L23;
        if (p(1 + r13) == false) goto L23;
        if (r32.n(r13) != 10) goto L23;
        return Z5.a.a(r13, r32);
    L7:
        r13 = r22 + 1;
        goto L8
    L26:
        throw new IllegalArgumentException(S0.r.p("limit < 0: ", r22).toString());
    }

    public final boolean p(long r52) {
        if (r52 < 0) goto L16;
        if (this.f7582c == true) goto L14;
    L6:
        g r02 = this.f7581b;
        if (r02.f7555b >= r52) goto L11;
        if (this.f7580a.g(8192, r02) != (-1)) goto L6;
        return false;
    L11:
        return true;
    L14:
        throw new IllegalStateException("closed");
    L16:
        throw new IllegalArgumentException(S0.r.p("byteCount < 0: ", r52).toString());
    }

    public final void q(long r12) {
        if (p(r12) == false) goto L6;
        return;
    L6:
        throw new EOFException();
    }

    public final void r(long r6) {
        if (this.f7582c == true) goto L16;
    L5:
        if (r6 <= 0) goto L14;
        g r22 = this.f7581b;
        if (r22.f7555b != 0) goto L13;
        if (this.f7580a.g(8192, r22) != (-1)) goto L13;
        throw new EOFException();
    L13:
        long r02 = Math.min(r6, r22.f7555b);
        r22.A(r02);
        r6 = r6 - r02;
        goto L5
    L14:
        return;
    L16:
        throw new IllegalStateException("closed");
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer r6) {
        kotlin.jvm.internal.l.g(r6, "sink");
        g r02 = this.f7581b;
        if (r02.f7555b != 0) goto L9;
        if (this.f7580a.g(8192, r02) != (-1)) goto L9;
        return -1;
    L9:
        return r02.read(r6);
    }

    public final String toString() {
        return "buffer(" + this.f7580a + ')';
    }
}
