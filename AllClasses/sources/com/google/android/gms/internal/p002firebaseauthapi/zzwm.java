package com.google.android.gms.internal.p002firebaseauthapi;

/* loaded from: classes.dex */
public enum zzwm extends Enum<zzwm> implements zzalk {
    public static final zzwm zza = null;
    public static final zzwm zzb = null;
    public static final zzwm zzc = null;
    public static final zzwm zzd = null;
    public static final zzwm zze = null;
    private static final zzwm zzf = null;
    private static final /* synthetic */ zzwm[] zzg = null;
    private final int zzh;

    static {
        zzwm r02 = new zzwm("KEM_UNKNOWN", 0, 0);
        zzf = r02;
        zzwm r12 = new zzwm("DHKEM_X25519_HKDF_SHA256", 1, 1);
        zza = r12;
        zzwm r32 = new zzwm("DHKEM_P256_HKDF_SHA256", 2, 2);
        zzb = r32;
        zzwm r52 = new zzwm("DHKEM_P384_HKDF_SHA384", 3, 3);
        zzc = r52;
        zzwm r7 = new zzwm("DHKEM_P521_HKDF_SHA512", 4, 4);
        zzd = r7;
        zzwm r9 = new zzwm("UNRECOGNIZED", 5, -1);
        zze = r9;
        zzg = new zzwm[]{r02, r12, r32, r52, r7, r9};
    }

    zzwm(String r12, int r22, int r32) {
        this.zzh = r32;
    }

    public static zzwm[] values() {
        return (zzwm[]) zzg.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r02 = new StringBuilder("<");
        r02.append(zzwm.class.getName());
        r02.append('@');
        r02.append(Integer.toHexString(System.identityHashCode(this)));
        if (this == zze) goto L5;
        r02.append(" number=");
        r02.append(zza());
    L5:
        r02.append(" name=");
        r02.append(name());
        r02.append('>');
        return r02.toString();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalk
    public final int zza() {
        if (this == zze) goto L7;
        return this.zzh;
    L7:
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    public static zzwm zza(int r12) {
        if (r12 == 0) goto L22;
        if (r12 == 1) goto L20;
        if (r12 == 2) goto L18;
        if (r12 == 3) goto L16;
        if (r12 == 4) goto L14;
        return null;
    L14:
        return zzd;
    L16:
        return zzc;
    L18:
        return zzb;
    L20:
        return zza;
    L22:
        return zzf;
    }
}
