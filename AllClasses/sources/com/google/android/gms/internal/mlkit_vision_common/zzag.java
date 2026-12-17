package com.google.android.gms.internal.mlkit_vision_common;

/* loaded from: classes.dex */
public enum zzag extends Enum {
    public static final zzag zza = null;
    public static final zzag zzb = null;
    public static final zzag zzc = null;
    private static final /* synthetic */ zzag[] zzd = null;

    static {
        zzag r02 = new zzag("DEFAULT", 0);
        zza = r02;
        zzag r12 = new zzag("SIGNED", 1);
        zzb = r12;
        zzag r32 = new zzag("FIXED", 2);
        zzc = r32;
        zzd = new zzag[]{r02, r12, r32};
    }

    zzag(String r12, int r22) {
    }

    public static zzag[] values() {
        return (zzag[]) zzd.clone();
    }
}
