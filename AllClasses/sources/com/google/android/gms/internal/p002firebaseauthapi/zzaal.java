package com.google.android.gms.internal.p002firebaseauthapi;

/* loaded from: classes.dex */
public final class zzaal {
    private final zzaaj zza;

    private zzaal(zzaaj r12) {
        this.zza = r12;
    }

    public final int zza() {
        return this.zza.zza();
    }

    public static zzaal zza(byte[] r02, zzch r12) {
        if (r12 == null) goto L6;
        return new zzaal(zzaaj.zza(r02));
    L6:
        throw new NullPointerException("SecretKeyAccess required");
    }

    public static zzaal zza(int r12) {
        return new zzaal(zzaaj.zza(zzqd.zza(r12)));
    }

    public final byte[] zza(zzch r22) {
        if (r22 == null) goto L6;
        return this.zza.zzb();
    L6:
        throw new NullPointerException("SecretKeyAccess required");
    }
}
