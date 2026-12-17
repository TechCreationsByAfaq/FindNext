package S2;

import K2.b;
import K2.f;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.common.d;
import com.google.android.gms.common.e;
import com.google.android.gms.common.g;
import com.google.android.gms.common.internal.I;
import com.google.android.gms.internal.common.zzh;
import com.google.android.gms.internal.common.zzi;
import com.google.android.gms.internal.common.zzj;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final d f6729a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final Object f6730b = null;

    /* renamed from: c, reason: collision with root package name */
    public static Method f6731c;

    /* renamed from: d, reason: collision with root package name */
    public static boolean f6732d;

    static {
        f6729a = d.getInstance();
        f6730b = new Object();
        f6731c = null;
        f6732d = false;
    }

    public static void a(Context r13) {
        I.h(r13, "Context must not be null");
        f6729a.verifyGooglePlayServicesIsAvailable(r13, 11925000);
        long r22 = SystemClock.uptimeMillis();
        Object r42 = f6730b;
        monitor-enter(r42);
        Context r6 = null;
        if (f6732d == false) goto L41;
    L17:
        boolean r52 = f6732d;     // Catch: Throwable -> L9
        int r8 = g.f10324e;     // Catch: Throwable -> L9
        Context r82 = r13.createPackageContext("com.google.android.gms", 3);     // Catch: Throwable -> L9 PackageManager.NameNotFoundException -> L20
    L21:
        if (r82 == null) goto L30;
        f6732d = true;     // Catch: Throwable -> L9
        if (r52 == false) goto L43;
    L29:
        r6 = r82;
        goto L30
    L43:
        zzj.zzb("com.google.android.gms.common.security.ProviderInstallerImpl", "reportRequestStats2", r82.getClassLoader(), new zzi[]{zzi.zzb(Context.class, r13), zzh.zza(r22), zzh.zza(SystemClock.uptimeMillis())});     // Catch: Throwable -> L9 Exception -> L27
    L27:
        e = move-exception;
        Log.w("ProviderInstaller", "Failed to report request stats: ".concat(e.toString()));     // Catch: Throwable -> L9
    L30:
        if (r6 == null) goto L34;
        b(r6, "com.google.android.gms.common.security.ProviderInstallerImpl");     // Catch: Throwable -> L9
        monitor-exit(r42);     // Catch: Throwable -> L9
        return;
    L34:
        Log.e("ProviderInstaller", "Failed to get remote context");     // Catch: Throwable -> L9
        throw new e();     // Catch: Throwable -> L9
    L20:
        r82 = null;
        goto L21
    L41:
        Context r53 = f.b(r13, f.f3454c, "com.google.android.gms.providerinstaller.dynamite").f3463a;     // Catch: Throwable -> L9 b -> L11
    L13:
        if (r53 == null) goto L17;
        b(r53, "com.google.android.gms.providerinstaller.ProviderInstallerImpl");     // Catch: Throwable -> L9
        monitor-exit(r42);     // Catch: Throwable -> L9
        return;
    L11:
        e = move-exception;
        Log.w("ProviderInstaller", "Failed to load providerinstaller module: ".concat(String.valueOf(e.getMessage())));     // Catch: Throwable -> L9
        r53 = null;
    L9:
        th = move-exception;
        throw th;
    }

    public static void b(Context r52, String r6) {
    L6:
        e = move-exception;
        Throwable r62 = e.getCause();
        if (Log.isLoggable("ProviderInstaller", 6) == false) goto L17;
        if (r62 != null) goto L14;
        String r53 = e.toString();
    L15:
        Log.e("ProviderInstaller", "Failed to install provider: ".concat(String.valueOf(r53)));
        goto L17
    L14:
        r53 = r62.toString();
    L17:
        throw new e();
    L4:
        if (f6731c != null) goto L8;
        f6731c = r52.getClassLoader().loadClass(r6).getMethod("insertProvider", new Class[]{Context.class});     // Catch: Exception -> L6
    L8:
        f6731c.invoke(null, new Object[]{r52});     // Catch: Exception -> L6
    }
}
