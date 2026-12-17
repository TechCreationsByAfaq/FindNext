package com.google.android.gms.internal.auth;

/* loaded from: classes.dex */
final class zzen {
    private static final zzel zza = null;
    private static final zzel zzb = null;

    static {
        zza = new zzem();
        zzel r02 = (zzel) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);     // Catch: Exception -> L5
    L6:
        zzb = r02;
        return;
    L5:
        r02 = null;
        goto L6
    }

    public static zzel zza() {
        zzel r02 = zzb;
        if (r02 == null) goto L6;
        return r02;
    L6:
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    public static zzel zzb() {
        return zza;
    }
}
