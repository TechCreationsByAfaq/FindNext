package com.google.android.gms.internal.mlkit_common;

/* loaded from: classes.dex */
public enum zzbn extends Enum {
    public static final zzbn zza = null;
    public static final zzbn zzb = null;
    public static final zzbn zzc = null;
    private static final /* synthetic */ zzbn[] zzd = null;

    static {
        zzbn r02 = new zzbn("DEFAULT", 0);
        zza = r02;
        zzbn r12 = new zzbn("SIGNED", 1);
        zzb = r12;
        zzbn r32 = new zzbn("FIXED", 2);
        zzc = r32;
        zzd = new zzbn[]{r02, r12, r32};
    }

    zzbn(String r12, int r22) {
    }

    public static zzbn[] values() {
        return (zzbn[]) zzd.clone();
    }
}
