package com.google.android.gms.internal.p002firebaseauthapi;

/* loaded from: classes.dex */
public enum zzwk extends Enum<zzwk> implements zzalk {
    public static final zzwk zza = null;
    public static final zzwk zzb = null;
    public static final zzwk zzc = null;
    public static final zzwk zzd = null;
    private static final zzwk zze = null;
    private static final /* synthetic */ zzwk[] zzf = null;
    private final int zzg;

    static {
        zzwk r02 = new zzwk("AEAD_UNKNOWN", 0, 0);
        zze = r02;
        zzwk r12 = new zzwk("AES_128_GCM", 1, 1);
        zza = r12;
        zzwk r32 = new zzwk("AES_256_GCM", 2, 2);
        zzb = r32;
        zzwk r52 = new zzwk("CHACHA20_POLY1305", 3, 3);
        zzc = r52;
        zzwk r7 = new zzwk("UNRECOGNIZED", 4, -1);
        zzd = r7;
        zzf = new zzwk[]{r02, r12, r32, r52, r7};
    }

    zzwk(String r12, int r22, int r32) {
        this.zzg = r32;
    }

    public static zzwk[] values() {
        return (zzwk[]) zzf.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r02 = new StringBuilder("<");
        r02.append(zzwk.class.getName());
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

    public static zzwk zza(int r12) {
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
