package com.google.android.gms.internal.p002firebaseauthapi;

/* loaded from: classes.dex */
public enum zzvw extends Enum<zzvw> implements zzalk {
    public static final zzvw zza = null;
    public static final zzvw zzb = null;
    public static final zzvw zzc = null;
    public static final zzvw zzd = null;
    public static final zzvw zze = null;
    private static final zzvw zzf = null;
    private static final /* synthetic */ zzvw[] zzg = null;
    private final int zzh;

    static {
        zzvw r02 = new zzvw("UNKNOWN_CURVE", 0, 0);
        zzf = r02;
        zzvw r12 = new zzvw("NIST_P256", 1, 2);
        zza = r12;
        zzvw r32 = new zzvw("NIST_P384", 2, 3);
        zzb = r32;
        zzvw r6 = new zzvw("NIST_P521", 3, 4);
        zzc = r6;
        zzvw r8 = new zzvw("CURVE25519", 4, 5);
        zzd = r8;
        zzvw r10 = new zzvw("UNRECOGNIZED", 5, -1);
        zze = r10;
        zzg = new zzvw[]{r02, r12, r32, r6, r8, r10};
    }

    zzvw(String r12, int r22, int r32) {
        this.zzh = r32;
    }

    public static zzvw[] values() {
        return (zzvw[]) zzg.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r02 = new StringBuilder("<");
        r02.append(zzvw.class.getName());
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

    public static zzvw zza(int r12) {
        if (r12 == 0) goto L22;
        if (r12 == 2) goto L20;
        if (r12 == 3) goto L18;
        if (r12 == 4) goto L16;
        if (r12 == 5) goto L14;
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
