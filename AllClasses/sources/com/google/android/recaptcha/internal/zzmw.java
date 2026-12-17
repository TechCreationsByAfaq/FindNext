package com.google.android.recaptcha.internal;

/* loaded from: classes.dex */
final class zzmw implements zzog {
    private static final zzmw zza = null;

    static {
        zza = new zzmw();
    }

    private zzmw() {
    }

    public static zzmw zza() {
        return zza;
    }

    @Override // com.google.android.recaptcha.internal.zzog
    public final zzof zzb(Class r42) {
        if (zznd.class.isAssignableFrom(r42) == false) goto L10;
        return (zzof) zznd.zzu(r42.asSubclass(zznd.class)).zzh(3, null, null);
    L6:
        e = move-exception;
        throw new RuntimeException("Unable to get message info for ".concat(r42.getName()), e);
    L10:
        throw new IllegalArgumentException("Unsupported message type: ".concat(r42.getName()));
    }

    @Override // com.google.android.recaptcha.internal.zzog
    public final boolean zzc(Class r22) {
        return zznd.class.isAssignableFrom(r22);
    }
}
