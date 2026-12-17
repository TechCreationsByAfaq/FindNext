package com.google.android.gms.internal.auth;

/* loaded from: classes.dex */
final class zzer implements zzfu {
    private static final zzer zza = null;

    static {
        zza = new zzer();
    }

    private zzer() {
    }

    public static zzer zza() {
        return zza;
    }

    @Override // com.google.android.gms.internal.auth.zzfu
    public final zzft zzb(Class r42) {
        if (zzeu.class.isAssignableFrom(r42) == false) goto L10;
        return (zzft) zzeu.zza(r42.asSubclass(zzeu.class)).zzi(3, null, null);
    L6:
        e = move-exception;
        throw new RuntimeException("Unable to get message info for ".concat(r42.getName()), e);
    L10:
        throw new IllegalArgumentException("Unsupported message type: ".concat(r42.getName()));
    }

    @Override // com.google.android.gms.internal.auth.zzfu
    public final boolean zzc(Class r22) {
        return zzeu.class.isAssignableFrom(r22);
    }
}
