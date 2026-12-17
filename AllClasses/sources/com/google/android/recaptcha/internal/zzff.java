package com.google.android.recaptcha.internal;

import I2.b;
import K5.m;
import L5.F;
import o5.InterfaceC1505e;
import s5.InterfaceC1690d;

/* loaded from: classes.dex */
public final class zzff {
    private final InterfaceC1505e zza;
    private final InterfaceC1505e zzb;
    private final InterfaceC1505e zzc;

    public zzff() {
        int r02 = zzav.zza;
        this.zza = b.L(zzfc.zza);
        this.zzb = b.L(zzfd.zza);
        this.zzc = b.L(zzfe.zza);
    }

    public static final /* synthetic */ zzey zza(zzff r02) {
        return r02.zzg();
    }

    public static final /* synthetic */ zzfk zzb(zzff r02) {
        return (zzfk) r02.zza.getValue();
    }

    public static /* synthetic */ Object zze(zzff r7, zzsc r8, zzek r9, InterfaceC1690d r10) {
        String r102 = r8.zzl();     // Catch: Exception -> L14
        String r02 = r8.zzM();     // Catch: Exception -> L14
        zzaq r12 = r7.zzf();     // Catch: Exception -> L14
        String r22 = null;
        if (r12 != null) goto L5;
    L16:
        if (r22 != null) goto L36;
        zzaq r13 = r7.zzf();     // Catch: Exception -> L14
        if (r13 == null) goto L20;
        r13.zzb();     // Catch: Exception -> L14
    L20:
        zzen r14 = r9.zzf(23);     // Catch: Exception -> L14
        r22 = r7.zzg().zzb(r102);     // Catch: Exception -> L14 zzbd -> L32
        r14.zza();     // Catch: Exception -> L14 zzbd -> L32
    L23:
        zzen r92 = r9.zzf(24);     // Catch: Exception -> L14
        zzaq r72 = r7.zzf();     // Catch: Exception -> L27
        if (r72 == null) goto L29;
        r72.zzc(r02, r22);     // Catch: Exception -> L27
    L29:
        r92.zza();     // Catch: Exception -> L27
    L27:
        e = move-exception;
        r92.zzb(new zzbd(zzbb.zzk, zzba.zzT, e.getMessage()));     // Catch: Exception -> L14
    L32:
        e = move-exception;
        r14.zzb(e);     // Catch: Exception -> L14
        throw e;     // Catch: Exception -> L14
    L36:
        return m.g0(r8.zzk(), "JAVASCRIPT_TAG", r22);
    L5:
        if (r12.zzd(r02) != true) goto L16;
        zzen r15 = r9.zzf(25);     // Catch: Exception -> L14
        String r32 = r7.zzf().zza(r02);     // Catch: Exception -> L11
        if (r32 == null) goto L13;
        r15.zza();     // Catch: Exception -> L11
        r22 = r32;
        goto L16
    L13:
        r15.zzb(new zzbd(zzbb.zzk, zzba.zzS, null));     // Catch: Exception -> L14
    L11:
        e = move-exception;
        r15.zzb(new zzbd(zzbb.zzk, zzba.zzR, e.getMessage()));     // Catch: Exception -> L14
    L14:
        e = move-exception;
        if ((e instanceof zzbd) == false) goto L41;
        throw e;
    L41:
        throw new zzbd(zzbb.zzb, zzba.zzL, e.getMessage());
    }

    private final zzaq zzf() {
        return (zzaq) this.zzb.getValue();
    }

    private final zzey zzg() {
        return (zzey) this.zzc.getValue();
    }

    public final Object zzc(String r32, zzto r42, InterfaceC1690d r52) {
        return F.h(new zzfb(this, r32, r42, null), r52);
    }

    public final Object zzd(zzsc r12, zzek r22, InterfaceC1690d r32) {
        return zze(this, r12, r22, r32);
    }
}
