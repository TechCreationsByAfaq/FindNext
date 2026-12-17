package n1;

import android.os.Build;
import android.os.Trace;
import android.util.Log;

/* loaded from: classes.dex */
public abstract class m {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f13615a = 0;

    static {
        if (Build.VERSION.SDK_INT >= 29) goto L11;
        Trace.class.getField("TRACE_TAG_APP").getLong(null);     // Catch: Exception -> L6
        Class r7 = Long.TYPE;     // Catch: Exception -> L6
        Trace.class.getMethod("isTagEnabled", new Class[]{r7});     // Catch: Exception -> L6
        Class r8 = Integer.TYPE;     // Catch: Exception -> L6
        Trace.class.getMethod("asyncTraceBegin", new Class[]{r7, String.class, r8});     // Catch: Exception -> L6
        Trace.class.getMethod("asyncTraceEnd", new Class[]{r7, String.class, r8});     // Catch: Exception -> L6
        Trace.class.getMethod("traceCounter", new Class[]{r7, String.class, r8});     // Catch: Exception -> L6
        return;
    L6:
        e = move-exception;
        Log.i("TraceCompat", "Unable to initialize via reflection.", e);
        return;
    }
}
