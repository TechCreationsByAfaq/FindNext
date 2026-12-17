package com.google.android.gms.internal.p002firebaseauthapi;

/* loaded from: classes.dex */
public enum zzxc extends Enum<zzxc> implements zzalk {
    public static final zzxc zza = null;
    public static final zzxc zzb = null;
    public static final zzxc zzc = null;
    public static final zzxc zzd = null;
    public static final zzxc zze = null;
    private static final /* synthetic */ zzxc[] zzf = null;
    private final int zzg;

    static {
        zzxc r02 = new zzxc("UNKNOWN_STATUS", 0, 0);
        zza = r02;
        zzxc r12 = new zzxc("ENABLED", 1, 1);
        zzb = r12;
        zzxc r32 = new zzxc("DISABLED", 2, 2);
        zzc = r32;
        zzxc r52 = new zzxc("DESTROYED", 3, 3);
        zzd = r52;
        zzxc r7 = new zzxc("UNRECOGNIZED", 4, -1);
        zze = r7;
        zzf = new zzxc[]{r02, r12, r32, r52, r7};
    }

    zzxc(String r12, int r22, int r32) {
        this.zzg = r32;
    }

    public static zzxc[] values() {
        return (zzxc[]) zzf.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r02 = new StringBuilder("<");
        r02.append(zzxc.class.getName());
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
        return this.zzg;
    L7:
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    public static zzxc zza(int r12) {
        if (r12 == 0) goto L18;
        if (r12 == 1) goto L16;
        if (r12 == 2) goto L14;
        if (r12 == 3) goto L12;
        return null;
    L12:
        return zzd;
    L14:
        return zzc;
    L16:
        return zzb;
    L18:
        return zza;
    }
}
