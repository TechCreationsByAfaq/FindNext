package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.common.api.f;

/* loaded from: classes.dex */
public abstract class zzakh {
    private static volatile int zzd = 100;
    int zza;
    int zzb;
    zzakl zzc;
    private int zze;
    private int zzf;

    public /* synthetic */ zzakh(zzakm r12) {
        this();
    }

    public static int zza(int r12) {
        int r02 = r12 >>> 1;
        return (-(r12 & 1)) ^ r02;
    }

    public abstract double zza();

    public abstract float zzb();

    public abstract int zzb(int r12);

    public abstract int zzc();

    public abstract void zzc(int r12);

    public abstract int zzd();

    public abstract void zzd(int r12);

    public abstract int zze();

    public abstract boolean zze(int r12);

    public abstract int zzf();

    public abstract int zzg();

    public abstract int zzh();

    public abstract int zzi();

    public abstract int zzj();

    public abstract long zzk();

    public abstract long zzl();

    public abstract long zzm();

    public abstract long zzn();

    public abstract long zzo();

    public abstract long zzp();

    public abstract zzajv zzq();

    public abstract String zzr();

    public abstract String zzs();

    public final void zzt() {
        if ((this.zza + this.zze) >= this.zzf) goto L6;
        return;
    L6:
        throw zzall.zzh();
    }

    public final void zzu() {
        if (this.zze != 0) goto L6;
        zzc(0);
        return;
    }

    public final void zzv() {
    L2:
        int r02 = zzi();
        if (r02 == 0) goto L4;
        zzt();
        this.zze++;
        this.zze--;
        if (zze(r02) == true) goto L2;
        return;
    }

    public abstract boolean zzw();

    public abstract boolean zzx();

    private zzakh() {
        this.zzf = zzd;
        this.zzb = f.API_PRIORITY_OTHER;
    }

    public static long zza(long r42) {
        long r02 = r42 >>> 1;
        return (-(r42 & 1)) ^ r02;
    }

    public static zzakh zza(byte[] r7, int r8, int r9, boolean r10) {
        zzakk r6 = new zzakk(r7, r8, r9, r10, null);
        r6.zzb(r9);     // Catch: zzall -> L5
        return r6;
    L5:
        e = move-exception;
        throw new IllegalArgumentException(e);
    }
}
