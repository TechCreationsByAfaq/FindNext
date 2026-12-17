package com.google.android.recaptcha.internal;

import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public abstract class zzln extends zzkw {
    private static final Logger zzb = null;
    private static final boolean zzc = false;
    zzlo zza;

    static {
        zzb = Logger.getLogger(zzln.class.getName());
        zzc = zzps.zzx();
    }

    private zzln() {
        throw null;
    }

    public static int zzA(int r02) {
        return (352 - (Integer.numberOfLeadingZeros(r02) * 9)) >>> 6;
    }

    public static int zzB(long r02) {
        return (640 - (Long.numberOfLeadingZeros(r02) * 9)) >>> 6;
    }

    public static /* bridge */ /* synthetic */ boolean zzE() {
        return zzc;
    }

    @Deprecated
    public static int zzw(int r02, zzoi r12, zzow r22) {
        int r03 = zzA(r02 << 3);
        int r13 = ((zzko) r12).zza(r22);
        return r13 + (r03 + r03);
    }

    public static int zzx(zzoi r12) {
        int r13 = r12.zzo();
        return zzA(r13) + r13;
    }

    public static int zzy(zzoi r02, zzow r12) {
        int r03 = ((zzko) r02).zza(r12);
        return zzA(r03) + r03;
    }

    public static int zzz(String r12) {
        int r13 = zzpv.zzc(r12);     // Catch: zzpu -> L4
    L6:
        return zzA(r13) + r13;
    L4:
        r13 = r12.getBytes(zznl.zza).length;
        goto L6
    }

    public final void zzC() {
        if (zza() != 0) goto L6;
        return;
    L6:
        throw new IllegalStateException("Did not write as much data as expected.");
    }

    public final void zzD(String r7, zzpu r8) {
        zzb.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", r8);
        byte[] r72 = r7.getBytes(zznl.zza);
        int r82 = r72.length;     // Catch: IndexOutOfBoundsException -> L5
        zzt(r82);     // Catch: IndexOutOfBoundsException -> L5
        zzl(r72, 0, r82);     // Catch: IndexOutOfBoundsException -> L5
        return;
    L5:
        e = move-exception;
        throw new zzll(e);
    }

    public abstract int zza();

    public abstract void zzb(byte r12);

    public abstract void zzd(int r12, boolean r22);

    public abstract void zze(int r12, zzle r22);

    public abstract void zzf(int r12, int r22);

    public abstract void zzg(int r12);

    public abstract void zzh(int r12, long r22);

    public abstract void zzi(long r12);

    public abstract void zzj(int r12, int r22);

    public abstract void zzk(int r12);

    public abstract void zzl(byte[] r12, int r22, int r32);

    public abstract void zzm(int r12, zzoi r22, zzow r32);

    public abstract void zzn(int r12, zzoi r22);

    public abstract void zzo(int r12, zzle r22);

    public abstract void zzp(int r12, String r22);

    public abstract void zzr(int r12, int r22);

    public abstract void zzs(int r12, int r22);

    public abstract void zzt(int r12);

    public abstract void zzu(int r12, long r22);

    public abstract void zzv(long r12);

    public /* synthetic */ zzln(zzlm r12) {
    }
}
