package Y5;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* loaded from: classes.dex */
public final class p implements z {

    /* renamed from: a, reason: collision with root package name */
    public final t f7571a;

    /* renamed from: b, reason: collision with root package name */
    public final Inflater f7572b;

    /* renamed from: c, reason: collision with root package name */
    public int f7573c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f7574d;

    public p(t r12, Inflater r22) {
        this.f7571a = r12;
        this.f7572b = r22;
    }

    @Override // Y5.z
    public final B a() {
        return this.f7571a.f7580a.a();
    }

    public final long b(long r8, g r10) {
        Inflater r02 = this.f7572b;
        kotlin.jvm.internal.l.g(r10, "sink");
        if (r8 < 0) goto L35;
        if (this.f7574d == true) goto L33;
        if (r8 != 0) goto L36;
        return 0;
    L36:
        u r32 = r10.D(1);     // Catch: DataFormatException -> L24
        int r82 = (int) Math.min(r8, 8192 - r32.f7585c);     // Catch: DataFormatException -> L24
        boolean r9 = r02.needsInput();     // Catch: DataFormatException -> L24
        t r42 = this.f7571a;
        if (r9 == true) goto L14;
    L17:
        int r83 = r02.inflate(r32.f7583a, r32.f7585c, r82);     // Catch: DataFormatException -> L24
        int r92 = this.f7573c;     // Catch: DataFormatException -> L24
        if (r92 == 0) goto L21;
        int r93 = r92 - r02.getRemaining();     // Catch: DataFormatException -> L24
        this.f7573c -= r93;
        r42.r(r93);     // Catch: DataFormatException -> L24
    L21:
        if (r83 <= 0) goto L27;
        r32.f7585c += r83;
        long r84 = r83;
        r10.f7555b += r84;
        return r84;
    L27:
        if (r32.f7584b != r32.f7585c) goto L29;
        r10.f7554a = r32.a();     // Catch: DataFormatException -> L24
        v.a(r32);     // Catch: DataFormatException -> L24
    L29:
        return 0;
    L14:
        if (r42.b() == true) goto L17;
        u r94 = r42.f7581b.f7554a;     // Catch: DataFormatException -> L24
        kotlin.jvm.internal.l.d(r94);     // Catch: DataFormatException -> L24
        int r52 = r94.f7585c;     // Catch: DataFormatException -> L24
        int r6 = r94.f7584b;     // Catch: DataFormatException -> L24
        int r53 = r52 - r6;     // Catch: DataFormatException -> L24
        this.f7573c = r53;     // Catch: DataFormatException -> L24
        r02.setInput(r94.f7583a, r6, r53);     // Catch: DataFormatException -> L24
    L24:
        e = move-exception;
        throw new IOException(e);
    L33:
        throw new IllegalStateException("closed");
    L35:
        throw new IllegalArgumentException(S0.r.p("byteCount < 0: ", r8).toString());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f7574d == false) goto L5;
        return;
    L5:
        this.f7572b.end();
        this.f7574d = true;
        this.f7571a.close();
    }

    @Override // Y5.z
    public final long g(long r52, g r7) {
        kotlin.jvm.internal.l.g(r7, "sink");
    L3:
        long r02 = b(r52, r7);
        if (r02 > 0) goto L5;
        Inflater r03 = this.f7572b;
        if (r03.finished() == true) goto L16;
        if (r03.needsDictionary() == true) goto L23;
        if (this.f7571a.b() == false) goto L3;
        throw new EOFException("source exhausted prematurely");
    L23:
        return -1;
    L16:
        return -1;
    L5:
        return r02;
    }
}
