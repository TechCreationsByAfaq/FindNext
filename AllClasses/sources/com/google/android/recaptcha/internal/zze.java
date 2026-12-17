package com.google.android.recaptcha.internal;

import K2.h;
import L5.F;
import o5.C1510j;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;

/* loaded from: classes.dex */
public abstract class zze {
    private boolean zza;

    public zze() {
    }

    public zzen zza(String r12) {
        throw null;
    }

    public zzen zzb() {
        throw null;
    }

    public final Object zzc(String r19, long r20, InterfaceC1690d r22) {
        String r23 = r19;
        long r32 = r20;
        if ((r22 instanceof zza) == false) goto L7;
        zza r52 = (zza) r22;
        int r6 = r52.zze;
        if ((r6 & Integer.MIN_VALUE) == 0) goto L7;
        r52.zze = r6 - Integer.MIN_VALUE;
    L8:
        Object r02 = r52.zzc;
        EnumC1740a r12 = EnumC1740a.f15587a;
        int r62 = r52.zze;
        if (r62 == 0) goto L23;
        if (r62 == 1) goto L17;
        if (r62 == 2) goto L16;
        if (r62 != 3) goto L15;
        h.R(r02);
    L44:
        return r02;
    L15:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L16:
        r23 = r52.zzf;
        zze r33 = (zze) r52.zza;
        h.R(r02);
    L41:
        r52.zza = null;
        r52.zzf = null;
        r52.zze = 3;
        r02 = r33.zzd(r23, r52);
        if (r02 != r12) goto L44;
        return r12;
    L17:
        long r24 = r52.zzb;
        zzen r42 = r52.zzg;
        String r63 = r52.zzf;
        zze r8 = (zze) r52.zza;
        h.R(r02);     // Catch: Exception -> L20
        zzen r64 = r42;
        r32 = r24;
        r23 = r63;
    L50:
        Object r03 = ((C1510j) r02).f14129a;     // Catch: Exception -> L31
        h.R(r03);     // Catch: Exception -> L31
        r02 = (zzsi) r03;     // Catch: Exception -> L31
        if (r64 == null) goto L44;
        r64.zza();     // Catch: Exception -> L31
    L31:
        e = move-exception;
        Exception r10 = e;
        long r16 = r32;
        r42 = r64;
    L22:
        r33 = r8;
        long r82 = r16;
    L36:
        zzbd r04 = zzf.zza(r10, new zzbd(zzbb.zzb, zzba.zzaa, r10.getMessage()));
        if (r42 == null) goto L39;
        r42.zzb(r04);
    L39:
        r52.zza = r33;
        r52.zzf = r23;
        r52.zzg = null;
        r52.zze = 2;
        if (r33.zzi(r23, r82, r10, r52) != r12) goto L41;
        return r12;
    L20:
        e = move-exception;
        r10 = e;
        r16 = r24;
        r23 = r63;
        goto L22
    L23:
        h.R(r02);
        r64 = zza(r19);
        zzb r05 = new zzb(this, r23, null);     // Catch: Exception -> L34
        r52.zza = this;     // Catch: Exception -> L34
        r52.zzf = r23;     // Catch: Exception -> L34
        r52.zzg = r64;     // Catch: Exception -> L34
        r52.zzb = r32;     // Catch: Exception -> L34
        r52.zze = 1;     // Catch: Exception -> L34
        r02 = F.H(r32, r05, r52);     // Catch: Exception -> L34
        if (r02 == r12) goto L33;
        r8 = this;
        goto L50
    L33:
        return r12;
    L34:
        e = move-exception;
        r10 = e;
        r82 = r32;
        r42 = r64;
        r33 = this;
    L7:
        r52 = new zza(this, r22);
        goto L8
    }

    public abstract Object zzd(String r12, InterfaceC1690d r22);

    public final Object zze(long r10, zzsc r12, InterfaceC1690d r13) {
        if ((r13 instanceof zzc) == false) goto L7;
        zzc r02 = (zzc) r13;
        int r14 = r02.zzd;
        if ((r14 & Integer.MIN_VALUE) == 0) goto L7;
        r02.zzd = r14 - Integer.MIN_VALUE;
    L8:
        Object r132 = r02.zzb;
        Object r15 = EnumC1740a.f15587a;
        int r22 = r02.zzd;
        C1514n r32 = C1514n.f14137a;
        if (r22 == 0) goto L22;
        if (r22 == 1) goto L17;
        if (r22 == 2) goto L16;
        if (r22 != 3) goto L15;
        zzbd r102 = (zzbd) r02.zza;
        h.R(r132);
    L46:
        return h.s(r102);
    L15:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L16:
        zzen r103 = r02.zze;
        zze r11 = (zze) r02.zza;
        h.R(r132);
        Object r133 = r132;
    L39:
        zzbd r122 = (zzbd) r133;
        if (r103 == null) goto L42;
        r103.zzb(r122);
    L42:
        r02.zza = r122;
        r02.zze = null;
        r02.zzd = 3;
        if (r11.zzg(r122, r02) == r15) goto L47;
        r102 = r122;
    L47:
        return r15;
    L17:
        r103 = r02.zze;
        r11 = (zze) r02.zza;
        h.R(r132);     // Catch: Exception -> L20
        Object r134 = r132;
    L29:
        h.R(((C1510j) r134).f14129a);     // Catch: Exception -> L20
        r11.zza = true;     // Catch: Exception -> L20
        if (r103 == null) goto L32;
        r103.zza();     // Catch: Exception -> L20
    L32:
        return r32;
    L20:
        Exception e6 = e;
    L37:
        r11.zza = false;
        r02.zza = r11;
        r02.zze = r103;
        r02.zzd = 2;
        Object r135 = r11.zzj(e6, r02);
        r133 = r135;
        if (r135 == r15) goto L47;
    L22:
        h.R(r132);
        zzen r136 = zzb();
        if (this.zza == false) goto L48;
        r136.zza();
        return r32;
    L48:
        zzd r23 = new zzd(this, r12, null);     // Catch: Exception -> L34
        r02.zza = this;     // Catch: Exception -> L34
        r02.zze = r136;     // Catch: Exception -> L34
        r02.zzd = 1;     // Catch: Exception -> L34
        Object r104 = F.H(r10, r23, r02);     // Catch: Exception -> L34
        if (r104 == r15) goto L47;
        r11 = this;
        r134 = r104;
        r103 = r136;
    L34:
        e = move-exception;
        e6 = e;
        r11 = this;
        r103 = r136;
    L7:
        r02 = new zzc(this, r13);
        goto L8
    }

    public abstract Object zzf(String r12, InterfaceC1690d r22);

    public Object zzg(zzbd r12, InterfaceC1690d r22) {
        return C1514n.f14137a;
    }

    public abstract Object zzh(zzsc r12, InterfaceC1690d r22);

    public Object zzi(String r12, long r22, Exception r42, InterfaceC1690d r52) {
        return C1514n.f14137a;
    }

    public Object zzj(Exception r42, InterfaceC1690d r52) {
        return zzf.zza(r42, new zzbd(zzbb.zzb, zzba.zzap, r42.getMessage()));
    }

    public void zzk(zzsr r12) {
    }

    public final boolean zzl() {
        return this.zza;
    }
}
