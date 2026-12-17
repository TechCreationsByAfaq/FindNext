package w2;

import K2.f;
import android.content.Context;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.m;

/* loaded from: classes.dex */
public final class a extends m {

    /* renamed from: a, reason: collision with root package name */
    public static int f16342a = 1;

    public final synchronized int c() {
        monitor-enter(this);
        int r02 = f16342a;     // Catch: Throwable -> L8
        if (r02 != 1) goto L16;
        Context r03 = getApplicationContext();     // Catch: Throwable -> L8
        GoogleApiAvailability r12 = GoogleApiAvailability.getInstance();     // Catch: Throwable -> L8
        int r22 = r12.isGooglePlayServicesAvailable(r03, 12451000);     // Catch: Throwable -> L8
        if (r22 != 0) goto L11;
        r02 = 4;
        f16342a = 4;     // Catch: Throwable -> L8
        goto L16
    L11:
        if (r12.getErrorResolutionIntent(r03, r22, null) == null) goto L13;
    L15:
        r02 = 2;
        f16342a = 2;     // Catch: Throwable -> L8
        goto L16
    L13:
        if (f.a(r03, "com.google.android.gms.auth.api.fallback") == 0) goto L15;
        r02 = 3;
        f16342a = 3;     // Catch: Throwable -> L8
    L16:
        monitor-exit(this);
        return r02;
    L8:
        th = move-exception;
        throw th;
    }
}
