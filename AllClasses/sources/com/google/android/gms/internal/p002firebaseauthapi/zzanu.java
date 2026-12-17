package com.google.android.gms.internal.p002firebaseauthapi;

/* loaded from: classes.dex */
abstract class zzanu<T, B> {
    private static volatile int zza = 100;

    public zzanu() {
    }

    public abstract int zza(T r12);

    public abstract B zza();

    public abstract T zza(T r12, T r22);

    public abstract void zza(B r12, int r22, int r32);

    public abstract void zza(B r12, int r22, long r32);

    public abstract void zza(B r12, int r22, zzajv r32);

    public abstract void zza(B r12, int r22, T r32);

    public abstract void zza(T r12, zzaol r22);

    public abstract boolean zza(zzanc r12);

    public final boolean zza(B r7, zzanc r8, int r9) {
        int r02 = r8.zzd();
        int r12 = r02 >>> 3;
        int r03 = r02 & 7;
        if (r03 == 0) goto L39;
        if (r03 != 1) goto L6;
        zza(r7, r12, r8.zzk());
        return true;
    L6:
        if (r03 != 2) goto L8;
        zza(r7, r12, r8.zzp());
        return true;
    L8:
        if (r03 == 3) goto L21;
        if (r03 != 4) goto L11;
        if (r9 == 0) goto L20;
        return false;
    L20:
        throw zzall.zzb();
    L11:
        if (r03 != 5) goto L15;
        zza(r7, r12, r8.zzf());
        return true;
    L15:
        throw zzall.zza();
    L21:
        B r04 = zza();
        int r32 = 4 | (r12 << 3);
        int r92 = r9 + 1;
        if (r92 >= zza) goto L34;
    L24:
        if (r8.zzc() == Integer.MAX_VALUE) goto L28;
        if (zza(r04, r8, r92) == true) goto L24;
    L28:
        if (r32 != r8.zzd()) goto L32;
        zza(r7, r12, zze(r04));
        return true;
    L32:
        throw zzall.zzb();
    L34:
        throw zzall.zzh();
    L39:
        zzb(r7, r12, r8.zzl());
        return true;
    }

    public abstract int zzb(T r12);

    public abstract void zzb(B r12, int r22, long r32);

    public abstract void zzb(T r12, zzaol r22);

    public abstract void zzb(Object r12, B r22);

    public abstract B zzc(Object r12);

    public abstract void zzc(Object r12, T r22);

    public abstract T zzd(Object r12);

    public abstract T zze(B r12);

    public abstract void zzf(Object r12);
}
