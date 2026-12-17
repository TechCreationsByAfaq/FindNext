package F2;

import E0.Q;
import I2.c;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.util.Log;
import com.google.android.gms.common.internal.T;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final Object f2250a = null;

    /* renamed from: b, reason: collision with root package name */
    public static volatile a f2251b;

    static {
        f2250a = new Object();
    }

    public final void a(Context r12, T r22) {
        r12.unbindService(r22);     // Catch: Throwable -> L4
        return;
    }

    public final boolean b(Context r32, String r42, Intent r52, T r6, Executor r7) {
        ComponentName r43 = r52.getComponent();
        if (r43 == null) goto L10;
        String r44 = r43.getPackageName();
        "com.google.android.gms".equals(r44);
        if ((((Context) c.a(r32).f16851b).getPackageManager().getApplicationInfo(r44, 0).flags & 2097152) == 0) goto L10;
        Log.w("ConnectionTracker", "Attempted to bind to a service in a STOPPED package.");
        return false;
    L10:
        if (r7 != null) goto L13;
        r7 = null;
    L13:
        if (Build.VERSION.SDK_INT < 29) goto L17;
        if (r7 == null) goto L17;
        boolean r33 = Q.r(r32, r52, r7, r6);
    L22:
        return r33;
    L17:
        r33 = r32.bindService(r52, r6, 4225);
        goto L22
    }
}
