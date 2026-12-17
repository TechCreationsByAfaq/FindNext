package Y5;

import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import java.util.zip.CRC32;
import java.util.zip.Inflater;

/* loaded from: classes.dex */
public final class o implements z {

    /* renamed from: a, reason: collision with root package name */
    public byte f7566a;

    /* renamed from: b, reason: collision with root package name */
    public final t f7567b;

    /* renamed from: c, reason: collision with root package name */
    public final Inflater f7568c;

    /* renamed from: d, reason: collision with root package name */
    public final p f7569d;

    /* renamed from: e, reason: collision with root package name */
    public final CRC32 f7570e;

    public o(z r32) {
        kotlin.jvm.internal.l.g(r32, "source");
        t r02 = new t(r32);
        this.f7567b = r02;
        Inflater r33 = new Inflater(true);
        this.f7568c = r33;
        this.f7569d = new p(r02, r33);
        this.f7570e = new CRC32();
    }

    public static void b(int r42, int r52, String r6) {
        if (r52 != r42) goto L6;
        return;
    L6:
        throw new IOException(String.format("%s: actual 0x%08x != expected 0x%08x", Arrays.copyOf(new Object[]{r6, Integer.valueOf(r52), Integer.valueOf(r42)}, 3)));
    }

    @Override // Y5.z
    public final B a() {
        return this.f7567b.f7580a.a();
    }

    public final void c(g r52, long r6, long r8) {
        u r53 = r52.f7554a;
        kotlin.jvm.internal.l.d(r53);
    L3:
        int r02 = r53.f7585c;
        int r12 = r53.f7584b;
        if (r6 < (r02 - r12)) goto L7;
        r6 = r6 - (r02 - r12);
        r53 = r53.f7588f;
        kotlin.jvm.internal.l.d(r53);
    L7:
        if (r8 <= 0) goto L9;
        int r7 = (int) Math.min(r53.f7585c - r6, r8);
        this.f7570e.update(r53.f7583a, (int) (r53.f7584b + r6), r7);
        r8 = r8 - r7;
        r53 = r53.f7588f;
        kotlin.jvm.internal.l.d(r53);
        r6 = 0;
        goto L7
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f7569d.close();
    }

    @Override // Y5.z
    public final long g(long r27, g r29) {
        kotlin.jvm.internal.l.g(r29, "sink");
        if (r27 < 0) goto L64;
        if (r27 != 0) goto L6;
        return 0;
    L6:
        byte r02 = this.f7566a;
        CRC32 r10 = this.f7570e;
        t r15 = this.f7567b;
        if (r02 != 0) goto L47;
        r15.q(10);
        g r14 = r15.f7581b;
        byte r20 = r14.n(3);
        if (((r20 >> 1) & 1) != 1) goto L11;
        boolean r21 = true;
    L12:
        if (r21 == false) goto L14;
        c(r14, 0, 10);
    L14:
        b(8075, r15.n(), "ID1ID2");
        r15.r(8);
        if (((r20 >> 2) & 1) != 1) goto L25;
        r15.q(2);
        if (r21 == false) goto L19;
        c(r14, 0, 2);
    L19:
        short r03 = r14.x();
        long r42 = ((short) (((r03 & 255) << 8) | ((r03 & 65280) >>> 8))) & 65535;
        r15.q(r42);
        if (r21 == false) goto L22;
        c(r14, 0, r42);
        long r04 = r42;
    L23:
        r15.r(r04);
        goto L25
    L22:
        r04 = r42;
    L25:
        if (((r20 >> 3) & 1) != 1) goto L34;
        g r25 = r14;
        long r142 = r15.c((byte) 0, 0, Long.MAX_VALUE);
        if (r142 == (-1)) goto L33;
        if (r21 == false) goto L30;
        t r12 = r15;
        c(r25, 0, r142 + 1);
    L31:
        r12.r(r142 + 1);
    L36:
        if (((r20 >> 4) & 1) != 1) goto L44;
        long r13 = r12.c((byte) 0, 0, Long.MAX_VALUE);
        if (r13 == (-1)) goto L43;
        if (r21 == false) goto L41;
        c(r25, 0, r13 + 1);
    L41:
        r12.r(r13 + 1);
        goto L44
    L43:
        throw new EOFException();
    L44:
        if (r21 == false) goto L46;
        r12.q(2);
        short r05 = r25.x();
        b((short) (((r05 & 255) << 8) | ((r05 & 65280) >>> 8)), (short) r10.getValue(), "FHCRC");
        r10.reset();
    L46:
        this.f7566a = 1;
    L49:
        if (this.f7566a != 1) goto L56;
        long r22 = r29.f7555b;
        long r7 = this.f7569d.g(r27, r29);
        if (r7 == (-1)) goto L54;
        c(r29, r22, r7);
        return r7;
    L54:
        this.f7566a = 2;
    L56:
        if (this.f7566a != 2) goto L59;
        b(r12.m(), (int) r10.getValue(), "CRC");
        b(r12.m(), (int) this.f7568c.getBytesWritten(), "ISIZE");
        this.f7566a = 3;
        if (r12.b() == false) goto L61;
        return -1;
    L61:
        throw new IOException("gzip finished without exhausting source");
    L59:
        return -1;
    L30:
        r12 = r15;
        goto L31
    L33:
        throw new EOFException();
    L34:
        r25 = r14;
        r12 = r15;
        goto L36
    L11:
        r21 = false;
        goto L12
    L47:
        r12 = r15;
        goto L49
    L64:
        throw new IllegalArgumentException(S0.r.p("byteCount < 0: ", r27).toString());
    }
}
