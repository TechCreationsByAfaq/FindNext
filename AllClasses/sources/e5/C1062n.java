package e5;

import c5.AbstractC0816d;
import c5.C0810D;
import c5.C0837z;
import c5.EnumC0836y;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.Logger;

/* renamed from: e5.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1062n {

    /* renamed from: c, reason: collision with root package name */
    public static final Logger f11736c = null;

    /* renamed from: a, reason: collision with root package name */
    public final Object f11737a;

    /* renamed from: b, reason: collision with root package name */
    public final C0810D f11738b;

    static {
        f11736c = Logger.getLogger(AbstractC0816d.class.getName());
    }

    public C1062n(C0810D r8, long r9, String r11) {
        this.f11737a = new Object();
        v0.c.t(r11, "description");
        this.f11738b = r8;
        String r22 = r11.concat(" created");
        EnumC0836y r32 = EnumC0836y.f10057a;
        v0.c.t(r22, "description");
        b(new C0837z(r22, r32, r9, null));
    }

    public static void a(C0810D r42, Level r52, String r6) {
        Logger r02 = f11736c;
        if (r02.isLoggable(r52) == false) goto L6;
        LogRecord r12 = new LogRecord(r52, "[" + r42 + "] " + r6);
        r12.setLoggerName(r02.getName());
        r12.setSourceClassName(r02.getName());
        r12.setSourceMethodName("log");
        r02.log(r12);
        return;
    }

    public final void b(C0837z r32) {
        int r02 = r32.f10062b.ordinal();
        if (r02 != 2) goto L5;
        Level r03 = Level.FINER;
    L9:
        Object r12 = this.f11737a;
        monitor-enter(r12);
        monitor-exit(r12);     // Catch: Throwable -> L14
        a(this.f11738b, r03, r32.f10061a);
        return;
    L14:
        th = move-exception;
        throw th;
    L5:
        if (r02 == 3) goto L7;
        r03 = Level.FINEST;
        goto L9
    L7:
        r03 = Level.FINE;
        goto L9
    }
}
