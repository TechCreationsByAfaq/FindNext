package com.google.android.gms.internal.mlkit_common;

/* loaded from: classes.dex */
public enum zzle extends Enum implements zzbm {
    public static final zzle zza = null;
    public static final zzle zzb = null;
    private static final /* synthetic */ zzle[] zzc = null;
    private final int zzd;

    static {
        zzle r02 = new zzle("UNKNOWN", 0, 0);
        zza = r02;
        zzle r12 = new zzle("TRANSLATE", 1, 1);
        zzb = r12;
        zzc = new zzle[]{r02, r12};
    }

    zzle(String r12, int r22, int r32) {
        this.zzd = r32;
    }

    public static zzle[] values() {
        return (zzle[]) zzc.clone();
    }

    public static zzle zzb(int r52) {
        zzle[] r02 = values();
        int r12 = r02.length;
        int r22 = 0;
    L3:
        if (r22 >= r12) goto L9;
        zzle r32 = r02[r22];
        if (r32.zzd == r52) goto L6;
        r22 = r22 + 1;
        goto L3
    L6:
        return r32;
    L9:
        return zza;
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzbm
    public final int zza() {
        return this.zzd;
    }
}
