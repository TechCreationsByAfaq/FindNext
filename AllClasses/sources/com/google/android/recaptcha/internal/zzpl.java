package com.google.android.recaptcha.internal;

/* loaded from: classes.dex */
abstract class zzpl {
    private static volatile int zza = 100;

    public zzpl() {
    }

    public abstract Object zza(Object r12);

    public abstract Object zzb();

    public abstract Object zzc(Object r12);

    public abstract void zzd(Object r12, int r22, int r32);

    public abstract void zze(Object r12, int r22, long r32);

    public abstract void zzf(Object r12, int r22, Object r32);

    public abstract void zzg(Object r12, int r22, zzle r32);

    public abstract void zzh(Object r12, int r22, long r32);

    public abstract void zzi(Object r12);

    public abstract void zzj(Object r12, Object r22);

    public final boolean zzk(Object r8, zzov r9, int r10) {
        int r02 = r9.zzd();
        int r12 = r02 >>> 3;
        int r03 = r02 & 7;
        if (r03 == 0) goto L36;
        if (r03 != 1) goto L6;
        zze(r8, r12, r9.zzk());
        return true;
    L6:
        if (r03 != 2) goto L8;
        zzg(r8, r12, r9.zzp());
        return true;
    L8:
        if (r03 == 3) goto L18;
        if (r03 != 4) goto L11;
        return false;
    L11:
        if (r03 != 5) goto L15;
        zzd(r8, r12, r9.zzf());
        return true;
    L15:
        throw new zznm("Protocol message tag had invalid wire type.");
    L18:
        Object r04 = zzb();
        int r42 = r12 << 3;
        int r102 = r10 + 1;
        if (r102 >= zza) goto L31;
    L21:
        if (r9.zzc() == Integer.MAX_VALUE) goto L25;
        if (zzk(r04, r9, r102) == true) goto L21;
    L25:
        if ((r42 | 4) != r9.zzd()) goto L29;
        zzf(r8, r12, zzc(r04));
        return true;
    L29:
        throw new zznn("Protocol message end-group tag did not match expected tag.");
    L31:
        throw new zznn("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    L36:
        zzh(r8, r12, r9.zzl());
        return true;
    }
}
