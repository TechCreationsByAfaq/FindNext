package Y5;

import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
public final class d implements z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7538a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f7539b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f7540c;

    public /* synthetic */ d(int r12, Object r22, Object r32) {
        this.f7538a = r12;
        this.f7539b = r22;
        this.f7540c = r32;
    }

    @Override // Y5.z
    public final B a() {
        switch(this.f7538a) {
            case 0: goto L7;
            default: goto L5;
        };
    L5:
        return (B) this.f7540c;
    L7:
        return (y) this.f7539b;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        switch(this.f7538a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        ((InputStream) this.f7539b).close();
        return;
    L6:
        d r02 = (d) this.f7540c;
        y r12 = (y) this.f7539b;
        r12.i();
        r02.close();     // Catch: Throwable -> L13 IOException -> L15
    L9:
        if (r12.j() == true) goto L12;
        return;
    L12:
        throw r12.l(null);
    L15:
        e = move-exception;
        if (r12.j() == true) goto L20;
        throw e;     // Catch: Throwable -> L13
    L20:
        throw r12.l(e);     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        r12.j();
        throw th;
    }

    @Override // Y5.z
    public final long g(long r42, g r6) {
        switch(this.f7538a) {
            case 0: goto L26;
            default: goto L4;
        };
    L4:
        kotlin.jvm.internal.l.g(r6, "sink");
        if (r42 == 0) goto L48;
        if (r42 < 0) goto L25;
        ((B) this.f7540c).f();     // Catch: AssertionError -> L13
        u r02 = r6.D(1);     // Catch: AssertionError -> L13
        int r43 = ((InputStream) this.f7539b).read(r02.f7583a, r02.f7585c, (int) Math.min(r42, 8192 - r02.f7585c));     // Catch: AssertionError -> L13
        if (r43 == (-1)) goto L11;
        r02.f7585c += r43;
        long r44 = r43;
        r6.f7555b += r44;
        return r44;
    L11:
        if (r02.f7584b != r02.f7585c) goto L47;
        r6.f7554a = r02.a();     // Catch: AssertionError -> L13
        v.a(r02);     // Catch: AssertionError -> L13
    L47:
        return -1;
    L13:
        e = move-exception;
        if (AbstractC0551b.f(e) == true) goto L22;
        throw e;
    L22:
        throw new IOException(e);
    L25:
        throw new IllegalArgumentException(S0.r.p("byteCount < 0: ", r42).toString());
    L48:
        return 0;
    L26:
        kotlin.jvm.internal.l.g(r6, "sink");
        d r03 = (d) this.f7540c;
        y r12 = (y) this.f7539b;
        r12.i();
        long r45 = r03.g(r42, r6);     // Catch: Throwable -> L33 IOException -> L35
    L29:
        if (r12.j() == true) goto L32;
        return r45;
    L32:
        throw r12.l(null);
    L35:
        e = move-exception;
        if (r12.j() == true) goto L40;
        throw e;     // Catch: Throwable -> L33
    L40:
        throw r12.l(e);     // Catch: Throwable -> L33
    L33:
        th = move-exception;
        r12.j();
        throw th;
    }

    public final String toString() {
        switch(this.f7538a) {
            case 0: goto L7;
            default: goto L5;
        };
    L5:
        return "source(" + ((InputStream) this.f7539b) + ')';
    L7:
        return "AsyncTimeout.source(" + ((d) this.f7540c) + ')';
    }
}
