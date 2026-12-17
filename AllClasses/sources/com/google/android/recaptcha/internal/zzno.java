package com.google.android.recaptcha.internal;

/* loaded from: classes.dex */
public enum zzno extends Enum {
    public static final zzno zza = null;
    public static final zzno zzb = null;
    public static final zzno zzc = null;
    public static final zzno zzd = null;
    public static final zzno zze = null;
    public static final zzno zzf = null;
    public static final zzno zzg = null;
    public static final zzno zzh = null;
    public static final zzno zzi = null;
    public static final zzno zzj = null;
    private static final /* synthetic */ zzno[] zzk = null;
    private final Class zzl;

    static {
        zzno r6 = new zzno("VOID", 0, Void.class, Void.class, null);
        zza = r6;
        Class r12 = Integer.TYPE;
        zzno r02 = new zzno("INT", 1, r12, Integer.class, 0);
        zzb = r02;
        zzno r32 = new zzno("LONG", 2, Long.TYPE, Long.class, 0L);
        zzc = r32;
        zzno r42 = new zzno("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        zzd = r42;
        zzno r52 = new zzno("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        zze = r52;
        zzno r13 = new zzno("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        zzf = r13;
        zzno r20 = new zzno("STRING", 6, String.class, String.class, "");
        zzg = r20;
        zzno r14 = new zzno("BYTE_STRING", 7, zzle.class, zzle.class, zzle.zzb);
        zzh = r14;
        zzno r15 = new zzno("ENUM", 8, r12, Integer.class, null);
        zzi = r15;
        zzno r16 = new zzno("MESSAGE", 9, Object.class, Object.class, null);
        zzj = r16;
        zzk = new zzno[]{r6, r02, r32, r42, r52, r13, r20, r14, r15, r16};
    }

    zzno(String r12, int r22, Class r32, Class r42, Object r52) {
        this.zzl = r42;
    }

    public static zzno[] values() {
        return (zzno[]) zzk.clone();
    }

    public final Class zza() {
        return this.zzl;
    }
}
