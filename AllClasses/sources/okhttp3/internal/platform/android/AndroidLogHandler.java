package okhttp3.internal.platform.android;

import K5.f;
import android.util.Log;
import java.util.logging.Handler;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class AndroidLogHandler extends Handler {

    /* renamed from: a, reason: collision with root package name */
    public static final AndroidLogHandler f14751a = null;

    static {
        f14751a = new AndroidLogHandler();
    }

    private AndroidLogHandler() {
    }

    @Override // java.util.logging.Handler
    public final void close() {
    }

    @Override // java.util.logging.Handler
    public final void flush() {
    }

    @Override // java.util.logging.Handler
    public final void publish(LogRecord r10) {
        l.g(r10, "record");
        AndroidLog r02 = AndroidLog.f14748a;
        String r12 = r10.getLoggerName();
        l.f(r12, "record.loggerName");
        int r22 = r10.getLevel().intValue();
        Level r32 = Level.INFO;
        if (r22 <= r32.intValue()) goto L6;
        int r23 = 5;
    L9:
        String r33 = r10.getMessage();
        l.f(r33, "record.message");
        Throwable r102 = r10.getThrown();
        r02.getClass();
        String r03 = (String) AndroidLog.f14750c.get(r12);
        if (r03 != null) goto L13;
        r03 = f.B0(23, r12);
    L13:
        if (Log.isLoggable(r03, r23) == true) goto L15;
        return;
    L15:
        if (r102 == null) goto L17;
        r33 = r33 + '\n' + Log.getStackTraceString(r102);
    L17:
        int r103 = r33.length();
        int r42 = 0;
    L18:
        if (r42 >= r103) goto L31;
        int r6 = f.r0(r33, '\n', r42, 4);
        if (r6 != (-1)) goto L23;
        r6 = r103;
    L23:
        int r7 = Math.min(r6, r42 + 4000);
        String r43 = r33.substring(r42, r7);
        l.f(r43, "this as java.lang.String…ing(startIndex, endIndex)");
        Log.println(r23, r03, r43);
        if (r7 >= r6) goto L25;
        r42 = r7;
        goto L23
    L25:
        r42 = r7 + 1;
        goto L18
    L31:
        return;
    L6:
        if (r10.getLevel().intValue() != r32.intValue()) goto L8;
        r23 = 4;
        goto L9
    L8:
        r23 = 3;
        goto L9
    }
}
