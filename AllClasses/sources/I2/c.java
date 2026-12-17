package I2;

import android.content.Context;
import x2.i;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: b, reason: collision with root package name */
    public static final c f3001b = null;

    /* renamed from: a, reason: collision with root package name */
    public i f3002a;

    static {
        c r02 = new c();
        r02.f3002a = null;
        f3001b = r02;
    }

    public static i a(Context r32) {
        c r02 = f3001b;
        monitor-enter(r02);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (r02.f3002a == null) goto L7;
    L12:
        i r33 = r02.f3002a;     // Catch: Throwable -> L9
        monitor-exit(r02);
        return r33;
    L7:
        if (r32.getApplicationContext() == null) goto L11;
        r32 = r32.getApplicationContext();     // Catch: Throwable -> L9
    L11:
        r02.f3002a = new i(r32, 4);     // Catch: Throwable -> L9
        goto L12
    }
}
