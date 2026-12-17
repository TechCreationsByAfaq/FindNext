package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzalf;

/* loaded from: classes.dex */
final class zzalg implements zzamj {
    private static final zzalg zza = null;

    static {
        zza = new zzalg();
    }

    private zzalg() {
    }

    public static zzalg zza() {
        return zza;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzamj
    public final boolean zzb(Class<?> r22) {
        return zzalf.class.isAssignableFrom(r22);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzamj
    public final zzamk zza(Class<?> r42) {
        if (zzalf.class.isAssignableFrom(r42) == false) goto L10;
        return (zzamk) zzalf.zza(r42.asSubclass(zzalf.class)).zza(zzalf.zze.zzc, null, null);
    L6:
        e = move-exception;
        throw new RuntimeException("Unable to get message info for ".concat(r42.getName()), e);
    L10:
        throw new IllegalArgumentException("Unsupported message type: ".concat(r42.getName()));
    }
}
