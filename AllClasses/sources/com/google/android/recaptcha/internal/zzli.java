package com.google.android.recaptcha.internal;

/* loaded from: classes.dex */
public abstract class zzli {
    public static final /* synthetic */ int zzd = 0;
    private static volatile int zze = 100;
    int zza;
    final int zzb;
    zzlj zzc;

    private zzli() {
        this.zzb = zze;
    }

    public static int zzF(int r12) {
        int r02 = r12 & 1;
        return (r12 >>> 1) ^ (-r02);
    }

    public static long zzG(long r32) {
        long r02 = 1 & r32;
        return (r32 >>> 1) ^ (-r02);
    }

    public static zzli zzH(byte[] r6, int r7, int r8, boolean r9) {
        int r22 = 0;
        int r32 = 0;
        zzlf r72 = new zzlf(r6, r22, r32, false, null);
        r72.zze(0);     // Catch: zznn -> L5
        return r72;
    L5:
        e = move-exception;
        throw new IllegalArgumentException(e);
    }

    public abstract void zzA(int r12);

    public abstract boolean zzC();

    public abstract boolean zzD();

    public abstract boolean zzE(int r12);

    public final void zzI() {
    L2:
        int r02 = zzm();
        if (r02 == 0) goto L9;
        int r12 = this.zza;
        if (r12 >= this.zzb) goto L11;
        this.zza = r12 + 1;
        this.zza--;
        if (zzE(r02) == true) goto L2;
        return;
    L11:
        throw new zznn("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }

    public abstract double zzb();

    public abstract float zzc();

    public abstract int zzd();

    public abstract int zze(int r12);

    public abstract int zzf();

    public abstract int zzg();

    public abstract int zzh();

    public abstract int zzk();

    public abstract int zzl();

    public abstract int zzm();

    public abstract int zzn();

    public abstract long zzo();

    public abstract long zzp();

    public abstract long zzt();

    public abstract long zzu();

    public abstract long zzv();

    public abstract zzle zzw();

    public abstract String zzx();

    public abstract String zzy();

    public abstract void zzz(int r12);

    public /* synthetic */ zzli(zzlh r12) {
        this.zzb = zze;
    }
}
