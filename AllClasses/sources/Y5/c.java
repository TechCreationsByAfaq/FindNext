package Y5;

import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes.dex */
public final class c implements x {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7535a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f7536b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f7537c;

    public /* synthetic */ c(int r12, Object r22, Object r32) {
        this.f7535a = r12;
        this.f7536b = r22;
        this.f7537c = r32;
    }

    @Override // Y5.x
    public final B a() {
        switch(this.f7535a) {
            case 0: goto L7;
            default: goto L5;
        };
    L5:
        return (B) this.f7537c;
    L7:
        return (y) this.f7536b;
    }

    @Override // Y5.x, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        switch(this.f7535a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        ((OutputStream) this.f7536b).close();
        return;
    L6:
        c r02 = (c) this.f7537c;
        y r12 = (y) this.f7536b;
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

    @Override // Y5.x, java.io.Flushable
    public final void flush() {
        switch(this.f7535a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        ((OutputStream) this.f7536b).flush();
        return;
    L6:
        c r02 = (c) this.f7537c;
        y r12 = (y) this.f7536b;
        r12.i();
        r02.flush();     // Catch: Throwable -> L13 IOException -> L15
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

    @Override // Y5.x
    public final void i(long r9, g r11) {
        switch(this.f7535a) {
            case 0: goto L11;
            default: goto L4;
        };
    L4:
        AbstractC0551b.e(r11.f7555b, 0, r9);
    L6:
        if (r9 <= 0) goto L10;
        ((B) this.f7537c).f();
        u r02 = r11.f7554a;
        kotlin.jvm.internal.l.d(r02);
        int r12 = (int) Math.min(r9, r02.f7585c - r02.f7584b);
        ((OutputStream) this.f7536b).write(r02.f7583a, r02.f7584b, r12);
        int r22 = r02.f7584b + r12;
        r02.f7584b = r22;
        long r32 = r12;
        r9 = r9 - r32;
        r11.f7555b -= r32;
        if (r22 != r02.f7585c) goto L6;
        r11.f7554a = r02.a();
        v.a(r02);
        goto L6
    L10:
        return;
    L11:
        AbstractC0551b.e(r11.f7555b, 0, r9);
    L12:
        long r03 = 0;
        if (r9 <= 0) goto L38;
        u r23 = r11.f7554a;
        kotlin.jvm.internal.l.d(r23);
    L16:
        if (r03 >= 65536) goto L21;
        r03 = r03 + (r23.f7585c - r23.f7584b);
        if (r03 >= r9) goto L19;
        r23 = r23.f7588f;
        kotlin.jvm.internal.l.d(r23);
        goto L16
    L19:
        r03 = r9;
    L21:
        c r24 = (c) this.f7537c;
        y r33 = (y) this.f7536b;
        r33.i();
        r24.i(r03, r11);     // Catch: Throwable -> L28 IOException -> L30
    L24:
        if (r33.j() == true) goto L27;
        r9 = r9 - r03;
        goto L12
    L27:
        throw r33.l(null);
    L28:
        th = move-exception;
        r33.j();
        throw th;
    L30:
        e = move-exception;
        if (r33.j() == true) goto L35;
        throw e;     // Catch: Throwable -> L28
    L35:
        throw r33.l(e);     // Catch: Throwable -> L28
    }

    public final String toString() {
        switch(this.f7535a) {
            case 0: goto L7;
            default: goto L5;
        };
    L5:
        return "sink(" + ((OutputStream) this.f7536b) + ')';
    L7:
        return "AsyncTimeout.sink(" + ((c) this.f7537c) + ')';
    }
}
