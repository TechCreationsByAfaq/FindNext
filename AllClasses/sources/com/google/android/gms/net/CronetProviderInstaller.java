package com.google.android.gms.net;

import K2.b;
import K2.f;
import L5.C0;
import android.content.Context;
import android.util.Log;
import com.google.android.gms.common.d;
import com.google.android.gms.common.e;
import com.google.android.gms.common.internal.I;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.lang.reflect.Method;
import org.chromium.net.ApiVersion;

/* loaded from: classes.dex */
public class CronetProviderInstaller {
    public static final String PROVIDER_NAME = "Google-Play-Services-Cronet-Provider";
    private static final String zza = "CronetProviderInstaller";
    private static final d zzb = null;
    private static final Object zzc = null;
    private static f zzd;
    private static String zze;

    static {
        zzb = d.getInstance();
        zzc = new Object();
        zzd = null;
        zze = "0";
    }

    private CronetProviderInstaller() {
    }

    public static Task<Void> installProvider(Context r42) {
        I.h(r42, "Context must not be null");
        TaskCompletionSource r02 = new TaskCompletionSource();
        if (isInstalled() == false) goto L6;
        r02.setResult(null);
        return r02.getTask();
    L6:
        new Thread(new C0(2, r42, r02)).start();
        return r02.getTask();
    }

    public static boolean isInstalled() {
        if (zza() == null) goto L6;
        return true;
    L6:
        return false;
    }

    public static f zza() {
        Object r02 = zzc;
        monitor-enter(r02);
        f r12 = zzd;     // Catch: Throwable -> L7
        monitor-exit(r02);     // Catch: Throwable -> L7
        return r12;
    L7:
        th = move-exception;
        throw th;
    }

    public static String zzb() {
        Object r02 = zzc;
        monitor-enter(r02);
        String r12 = zze;     // Catch: Throwable -> L7
        monitor-exit(r02);     // Catch: Throwable -> L7
        return r12;
    L7:
        th = move-exception;
        throw th;
    }

    @Deprecated
    public static void zzc(Context r9) {
        Object r02 = zzc;
        monitor-enter(r02);
    L8:
        th = move-exception;
        throw th;
    L5:
        if (isInstalled() == false) goto L10;
        monitor-exit(r02);     // Catch: Throwable -> L8
        return;
    L10:
        I.h(r9, "Context must not be null");     // Catch: Throwable -> L8
        ClassLoader r12 = CronetProviderInstaller.class.getClassLoader();     // Catch: Throwable -> L8
        I.g(r12);     // Catch: Throwable -> L8
        r12.loadClass("org.chromium.net.CronetEngine");     // Catch: Throwable -> L8 ClassNotFoundException -> L36
        int r13 = ApiVersion.getApiLevel();     // Catch: Throwable -> L8 ClassNotFoundException -> L36
        d r22 = zzb;     // Catch: Throwable -> L8
        r22.verifyGooglePlayServicesIsAvailable(r9, 11925000);     // Catch: Throwable -> L8
        f r32 = f.b(r9, f.f3453b, "com.google.android.gms.cronet_dynamite");     // Catch: Throwable -> L8 b -> L33
        Class<?> r42 = r32.f3463a.getClassLoader().loadClass("org.chromium.net.impl.ImplVersion");     // Catch: Throwable -> L8 Exception -> L27
        if (r42.getClassLoader() == CronetProviderInstaller.class.getClassLoader()) goto L29;
        Method r52 = r42.getMethod("getApiLevel", new Class[0]);     // Catch: Throwable -> L8 Exception -> L27
        Method r43 = r42.getMethod("getCronetVersion", new Class[0]);     // Catch: Throwable -> L8 Exception -> L27
        Integer r53 = (Integer) r52.invoke(null, new Object[0]);     // Catch: Throwable -> L8 Exception -> L27
        I.g(r53);     // Catch: Throwable -> L8 Exception -> L27
        int r54 = r53.intValue();     // Catch: Throwable -> L8 Exception -> L27
        String r44 = (String) r43.invoke(null, new Object[0]);     // Catch: Throwable -> L8 Exception -> L27
        I.g(r44);     // Catch: Throwable -> L8 Exception -> L27
        zze = r44;     // Catch: Throwable -> L8 Exception -> L27
        if (r13 > r54) goto L19;
        zzd = r32;     // Catch: Throwable -> L8
        monitor-exit(r02);     // Catch: Throwable -> L8
        return;
    L19:
        if (r22.getErrorResolutionIntent(r9, 2, "cr") != null) goto L22;
        Log.e(zza, "Unable to fetch error resolution intent");     // Catch: Throwable -> L8
        throw new e();     // Catch: Throwable -> L8
    L22:
        String r23 = zze;     // Catch: Throwable -> L8
        StringBuilder r45 = new StringBuilder(String.valueOf(r23).length() + 174);     // Catch: Throwable -> L8
        r45.append("Google Play Services update is required. The API Level of the client is ");     // Catch: Throwable -> L8
        r45.append(r13);     // Catch: Throwable -> L8
        r45.append(". The API Level of the implementation is ");     // Catch: Throwable -> L8
        r45.append(r54);     // Catch: Throwable -> L8
        r45.append(". The Cronet implementation version is ");     // Catch: Throwable -> L8
        r45.append(r23);     // Catch: Throwable -> L8
        throw new com.google.android.gms.common.f(r45.toString());     // Catch: Throwable -> L8
    L29:
        Log.e(zza, "ImplVersion class is missing from Cronet module.");     // Catch: Throwable -> L8 Exception -> L27
        throw new e();     // Catch: Throwable -> L8 Exception -> L27
    L27:
        e = move-exception;
        Log.e(zza, "Unable to read Cronet version from the Cronet module ", e);     // Catch: Throwable -> L8
        throw ((e) new e().initCause(e));     // Catch: Throwable -> L8
    L33:
        e = move-exception;
        Log.e(zza, "Unable to load Cronet module", e);     // Catch: Throwable -> L8
        throw ((e) new e().initCause(e));     // Catch: Throwable -> L8
    L36:
        e = move-exception;
        Log.e(zza, "Cronet API is not available. Have you included all required dependencies?");     // Catch: Throwable -> L8
        throw ((e) new e().initCause(e));     // Catch: Throwable -> L8
    }
}
