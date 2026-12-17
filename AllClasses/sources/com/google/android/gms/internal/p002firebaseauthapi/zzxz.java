package com.google.android.gms.internal.p002firebaseauthapi;

/* loaded from: classes.dex */
public enum zzxz extends Enum<zzxz> implements zzalk {
    public static final zzxz zza = null;
    public static final zzxz zzb = null;
    public static final zzxz zzc = null;
    public static final zzxz zzd = null;
    public static final zzxz zze = null;
    public static final zzxz zzf = null;
    private static final zzxz zzg = null;
    private static final /* synthetic */ zzxz[] zzh = null;
    private final int zzi;

    static {
        zzxz r02 = new zzxz("UNKNOWN_PREFIX", 0, 0);
        zza = r02;
        zzxz r12 = new zzxz("TINK", 1, 1);
        zzb = r12;
        zzxz r32 = new zzxz("LEGACY", 2, 2);
        zzc = r32;
        zzxz r52 = new zzxz("RAW", 3, 3);
        zzd = r52;
        zzxz r7 = new zzxz("CRUNCHY", 4, 4);
        zze = r7;
        zzxz r9 = new zzxz("WITH_ID_REQUIREMENT", 5, 5);
        zzg = r9;
        zzxz r11 = new zzxz("UNRECOGNIZED", 6, -1);
        zzf = r11;
        zzh = new zzxz[]{r02, r12, r32, r52, r7, r9, r11};
    }

    zzxz(String r12, int r22, int r32) {
        this.zzi = r32;
    }

    public static zzxz[] values() {
        return (zzxz[]) zzh.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r02 = new StringBuilder("<");
        r02.append(zzxz.class.getName());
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

    public static zzxz zza(int r12) {
        if (r12 == 0) goto L26;
        if (r12 == 1) goto L24;
        if (r12 == 2) goto L22;
        if (r12 == 3) goto L20;
        if (r12 == 4) goto L18;
        if (r12 == 5) goto L16;
        return null;
    L16:
        return zzg;
    L18:
        return zze;
    L20:
        return zzd;
    L22:
        return zzc;
    L24:
        return zzb;
    L26:
        return zza;
    }
}
