package com.google.android.gms.internal.p002firebaseauthapi;

/* loaded from: classes.dex */
public enum zzwj extends Enum<zzwj> implements zzalk {
    public static final zzwj zza = null;
    public static final zzwj zzb = null;
    public static final zzwj zzc = null;
    public static final zzwj zzd = null;
    private static final zzwj zze = null;
    private static final /* synthetic */ zzwj[] zzf = null;
    private final int zzg;

    static {
        zzwj r02 = new zzwj("KDF_UNKNOWN", 0, 0);
        zze = r02;
        zzwj r12 = new zzwj("HKDF_SHA256", 1, 1);
        zza = r12;
        zzwj r32 = new zzwj("HKDF_SHA384", 2, 2);
        zzb = r32;
        zzwj r52 = new zzwj("HKDF_SHA512", 3, 3);
        zzc = r52;
        zzwj r7 = new zzwj("UNRECOGNIZED", 4, -1);
        zzd = r7;
        zzf = new zzwj[]{r02, r12, r32, r52, r7};
    }

    zzwj(String r12, int r22, int r32) {
        this.zzg = r32;
    }

    public static zzwj[] values() {
        return (zzwj[]) zzf.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r02 = new StringBuilder("<");
        r02.append(zzwj.class.getName());
        r02.append('@');
        r02.append(Integer.toHexString(System.identityHashCode(this)));
        if (this == zzd) goto L5;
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
        if (this == zzd) goto L7;
        return this.zzg;
    L7:
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    public static zzwj zza(int r12) {
        if (r12 == 0) goto L18;
        if (r12 == 1) goto L16;
        if (r12 == 2) goto L14;
        if (r12 == 3) goto L12;
        return null;
    L12:
        return zzc;
    L14:
        return zzb;
    L16:
        return zza;
    L18:
        return zze;
    }
}
