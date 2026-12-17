package com.google.android.gms.internal.common;

/* loaded from: classes.dex */
public final class zzj {
    public static Object zza(Class r22, String r32, zzi... r42) {
        return zzc(r22, "isIsolated", null, false, r42);
    }

    public static Object zzb(String r12, String r22, ClassLoader r32, zzi... r42) {
        return zzc(r32.loadClass("com.google.android.gms.common.security.ProviderInstallerImpl"), "reportRequestStats2", null, false, r42);
    }

    private static Object zzc(Class r22, String r32, Object r42, boolean r52, zzi... r6) {
        int r43 = r6.length;
        Class<?>[] r53 = new Class[r43];
        Object[] r44 = new Object[r43];
        int r02 = 0;
    L4:
        if (r02 >= r6.length) goto L7;
        zzi r12 = r6[r02];
        r12.getClass();
        r53[r02] = r12.zzc();
        r44[r02] = r6[r02].zzd();
        r02 = r02 + 1;
        goto L4
    L7:
        return r22.getDeclaredMethod(r32, r53).invoke(null, r44);
    }
}
