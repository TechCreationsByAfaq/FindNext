package com.google.android.gms.internal.p002firebaseauthapi;

/* loaded from: classes.dex */
public enum zzvb extends Enum<zzvb> implements zzalk {
    public static final zzvb zza = null;
    public static final zzvb zzb = null;
    public static final zzvb zzc = null;
    public static final zzvb zzd = null;
    private static final zzvb zze = null;
    private static final /* synthetic */ zzvb[] zzf = null;
    private final int zzg;

    static {
        zzvb r02 = new zzvb("UNKNOWN_FORMAT", 0, 0);
        zze = r02;
        zzvb r12 = new zzvb("UNCOMPRESSED", 1, 1);
        zza = r12;
        zzvb r32 = new zzvb("COMPRESSED", 2, 2);
        zzb = r32;
        zzvb r52 = new zzvb("DO_NOT_USE_CRUNCHY_UNCOMPRESSED", 3, 3);
        zzc = r52;
        zzvb r7 = new zzvb("UNRECOGNIZED", 4, -1);
        zzd = r7;
        zzf = new zzvb[]{r02, r12, r32, r52, r7};
    }

    zzvb(String r12, int r22, int r32) {
        this.zzg = r32;
    }

    public static zzvb[] values() {
        return (zzvb[]) zzf.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r02 = new StringBuilder("<");
        r02.append(zzvb.class.getName());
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

    public static zzvb zza(int r12) {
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
