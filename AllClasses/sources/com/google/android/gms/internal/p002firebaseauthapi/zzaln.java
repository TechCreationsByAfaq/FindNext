package com.google.android.gms.internal.p002firebaseauthapi;

/* loaded from: classes.dex */
public enum zzaln extends Enum<zzaln> {
    public static final zzaln zza = null;
    public static final zzaln zzb = null;
    public static final zzaln zzc = null;
    public static final zzaln zzd = null;
    public static final zzaln zze = null;
    public static final zzaln zzf = null;
    public static final zzaln zzg = null;
    public static final zzaln zzh = null;
    public static final zzaln zzi = null;
    public static final zzaln zzj = null;
    private static final /* synthetic */ zzaln[] zzk = null;
    private final Class<?> zzl;

    static {
        zzaln r6 = new zzaln("VOID", 0, Void.class, Void.class, null);
        zza = r6;
        Class r12 = Integer.TYPE;
        zzaln r02 = new zzaln("INT", 1, r12, Integer.class, 0);
        zzb = r02;
        zzaln r32 = new zzaln("LONG", 2, Long.TYPE, Long.class, 0L);
        zzc = r32;
        zzaln r42 = new zzaln("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        zzd = r42;
        zzaln r52 = new zzaln("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        zze = r52;
        zzaln r13 = new zzaln("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        zzf = r13;
        zzaln r20 = new zzaln("STRING", 6, String.class, String.class, "");
        zzg = r20;
        zzaln r14 = new zzaln("BYTE_STRING", 7, zzajv.class, zzajv.class, zzajv.zza);
        zzh = r14;
        zzaln r15 = new zzaln("ENUM", 8, r12, Integer.class, null);
        zzi = r15;
        zzaln r16 = new zzaln("MESSAGE", 9, Object.class, Object.class, null);
        zzj = r16;
        zzk = new zzaln[]{r6, r02, r32, r42, r52, r13, r20, r14, r15, r16};
    }

    zzaln(String r12, int r22, Class r32, Class r42, Object r52) {
        this.zzl = r42;
    }

    public static zzaln[] values() {
        return (zzaln[]) zzk.clone();
    }

    public final Class<?> zza() {
        return this.zzl;
    }
}
