package com.google.android.gms.internal.p002firebaseauthapi;

/* loaded from: classes.dex */
public enum zzvy extends Enum<zzvy> implements zzalk {
    public static final zzvy zza = null;
    public static final zzvy zzb = null;
    public static final zzvy zzc = null;
    public static final zzvy zzd = null;
    public static final zzvy zze = null;
    public static final zzvy zzf = null;
    private static final zzvy zzg = null;
    private static final /* synthetic */ zzvy[] zzh = null;
    private final int zzi;

    static {
        zzvy r02 = new zzvy("UNKNOWN_HASH", 0, 0);
        zzg = r02;
        zzvy r12 = new zzvy("SHA1", 1, 1);
        zza = r12;
        zzvy r32 = new zzvy("SHA384", 2, 2);
        zzb = r32;
        zzvy r52 = new zzvy("SHA256", 3, 3);
        zzc = r52;
        zzvy r7 = new zzvy("SHA512", 4, 4);
        zzd = r7;
        zzvy r9 = new zzvy("SHA224", 5, 5);
        zze = r9;
        zzvy r11 = new zzvy("UNRECOGNIZED", 6, -1);
        zzf = r11;
        zzh = new zzvy[]{r02, r12, r32, r52, r7, r9, r11};
    }

    zzvy(String r12, int r22, int r32) {
        this.zzi = r32;
    }

    public static zzvy[] values() {
        return (zzvy[]) zzh.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r02 = new StringBuilder("<");
        r02.append(zzvy.class.getName());
        r02.append('@');
        r02.append(Integer.toHexString(System.identityHashCode(this)));
        if (this == zzf) goto L5;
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
        if (this == zzf) goto L7;
        return this.zzi;
    L7:
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    public static zzvy zza(int r12) {
        if (r12 == 0) goto L26;
        if (r12 == 1) goto L24;
        if (r12 == 2) goto L22;
        if (r12 == 3) goto L20;
        if (r12 == 4) goto L18;
        if (r12 == 5) goto L16;
        return null;
    L16:
        return zze;
    L18:
        return zzd;
    L20:
        return zzc;
    L22:
        return zzb;
    L24:
        return zza;
    L26:
        return zzg;
    }
}
