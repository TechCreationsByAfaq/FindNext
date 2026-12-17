package com.google.android.gms.internal.auth;

/* loaded from: classes.dex */
public enum zzho extends Enum {
    public static final zzho zza = null;
    public static final zzho zzb = null;
    public static final zzho zzc = null;
    public static final zzho zzd = null;
    public static final zzho zze = null;
    public static final zzho zzf = null;
    public static final zzho zzg = null;
    public static final zzho zzh = null;
    public static final zzho zzi = null;
    private static final /* synthetic */ zzho[] zzj = null;
    private final Object zzk;

    static {
        zzho r02 = new zzho("INT", 0, 0);
        zza = r02;
        zzho r22 = new zzho("LONG", 1, 0L);
        zzb = r22;
        zzho r32 = new zzho("FLOAT", 2, Float.valueOf(0.0f));
        zzc = r32;
        zzho r42 = new zzho("DOUBLE", 3, Double.valueOf(0.0d));
        zzd = r42;
        zzho r6 = new zzho("BOOLEAN", 4, Boolean.FALSE);
        zze = r6;
        zzho r8 = new zzho("STRING", 5, "");
        zzf = r8;
        zzho r12 = new zzho("BYTE_STRING", 6, zzee.zzb);
        zzg = r12;
        zzho r14 = new zzho("ENUM", 7, null);
        zzh = r14;
        zzho r15 = new zzho("MESSAGE", 8, null);
        zzi = r15;
        zzj = new zzho[]{r02, r22, r32, r42, r6, r8, r12, r14, r15};
    }

    zzho(String r12, int r22, Object r32) {
        this.zzk = r32;
    }

    public static zzho[] values() {
        return (zzho[]) zzj.clone();
    }
}
