package Y5;

import java.util.zip.Deflater;

/* loaded from: classes.dex */
public final class k implements x {

    /* renamed from: a, reason: collision with root package name */
    public final s f7560a;

    /* renamed from: b, reason: collision with root package name */
    public final Deflater f7561b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f7562c;

    public k(g r12, Deflater r22) {
        this.f7560a = AbstractC0551b.c(r12);
        this.f7561b = r22;
    }

    @Override // Y5.x
    public final B a() {
        return this.f7560a.f7577a.a();
    }

    public final void b(boolean r9) {
        s r02 = this.f7560a;
        g r12 = r02.f7578b;
    L3:
        u r22 = r12.D(1);
        Deflater r32 = this.f7561b;
        byte[] r42 = r22.f7583a;
        if (r9 == false) goto L6;
        int r52 = r22.f7585c;
        int r43 = r32.deflate(r42, r52, 8192 - r52, 2);
    L7:
        if (r43 > 0) goto L8;
        if (r32.needsInput() == false) goto L3;
        if (r22.f7584b != r22.f7585c) goto L21;
        r12.f7554a = r22.a();
        v.a(r22);
        return;
    L21:
        return;
    L8:
        r22.f7585c += r43;
        r12.f7555b += r43;
        r02.b();
        goto L3
    L6:
        int r53 = r22.f7585c;
        r43 = r32.deflate(r42, r53, 8192 - r53);
        goto L7
    }

    @Override // Y5.x, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Deflater r02 = this.f7561b;
        if (this.f7562c == false) goto L22;
        return;
    L22:
        r02.finish();     // Catch: Throwable -> L7
        b(false);     // Catch: Throwable -> L7
        th = null;
    L24:
        r02.end();     // Catch: Throwable -> L10
    L26:
        this.f7560a.close();     // Catch: Throwable -> L15
    L18:
        this.f7562c = true;
        if (th != null) goto L21;
        return;
    L21:
        throw th;
    L15:
        th = move-exception;
        if (th != null) goto L18;
        th = th;
    L10:
        th = move-exception;
        if (th != null) goto L26;
        th = th;
    L7:
        th = th;
        goto L24
    }

    @Override // Y5.x, java.io.Flushable
    public final void flush() {
        b(true);
        this.f7560a.flush();
    }

    @Override // Y5.x
    public final void i(long r7, g r9) {
        AbstractC0551b.e(r9.f7555b, 0, r7);
    L4:
        if (r7 <= 0) goto L9;
        u r02 = r9.f7554a;
        kotlin.jvm.internal.l.d(r02);
        int r12 = (int) Math.min(r7, r02.f7585c - r02.f7584b);
        this.f7561b.setInput(r02.f7583a, r02.f7584b, r12);
        b(false);
        long r42 = r12;
        r9.f7555b -= r42;
        int r22 = r02.f7584b + r12;
        r02.f7584b = r22;
        if (r22 != r02.f7585c) goto L8;
        r9.f7554a = r02.a();
        v.a(r02);
    L8:
        r7 = r7 - r42;
        goto L4
    }

    public final String toString() {
        return "DeflaterSink(" + this.f7560a + ')';
    }
}
