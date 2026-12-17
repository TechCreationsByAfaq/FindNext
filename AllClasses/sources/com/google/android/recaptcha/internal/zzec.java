package com.google.android.recaptcha.internal;

import B5.c;
import K2.h;
import L5.C0316u;
import L5.F;
import L5.InterfaceC0315t;
import com.google.android.recaptcha.RecaptchaAction;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.l;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;

/* loaded from: classes.dex */
public final class zzec implements zzcn {
    private final zzdt zza;
    private final zzek zzb;
    private InterfaceC0315t zzc;
    private zzbd zzd;
    private zzsc zze;
    private zzcm zzf;
    private final zzbi zzg;

    public zzec(zzdt r12, zzbi r22, zzek r32, zzbo r42) {
        this.zza = r12;
        this.zzg = r22;
        this.zzb = r32;
        this.zzc = F.a();
        this.zzf = zzcm.zzd();
    }

    public static final /* synthetic */ zzdt zzc(zzec r02) {
        return r02.zza;
    }

    public static final /* synthetic */ zzek zzd(zzec r02) {
        return r02.zzb;
    }

    public static final /* synthetic */ Object zze(zzec r02, c r12, InterfaceC1690d r22) {
        return r02.zzl(null, r22);
    }

    public static final /* synthetic */ Object zzf(zzec r02, long r12, InterfaceC1690d r32) {
        return r02.zzm(0, r32);
    }

    public static final /* synthetic */ InterfaceC0315t zzg(zzec r02) {
        return r02.zzc;
    }

    public static final /* synthetic */ void zzh(zzec r02, zzsc r12) {
        r02.zze = r12;
    }

    public static final /* synthetic */ void zzi(zzec r02, zzbd r12) {
        r02.zzd = r12;
    }

    public static final /* synthetic */ void zzj(zzec r02, zzcm r12) {
        r02.zzf = r12;
    }

    public static final /* synthetic */ boolean zzk(zzec r02, Exception r12) {
        return zzo(r12);
    }

    private final Object zzl(c r52, InterfaceC1690d r6) {
        if ((r6 instanceof zzdv) == false) goto L7;
        zzdv r02 = (zzdv) r6;
        int r12 = r02.zzc;
        if ((r12 & Integer.MIN_VALUE) == 0) goto L7;
        r02.zzc = r12 - Integer.MIN_VALUE;
    L8:
        Object r62 = r02.zza;
        Object r13 = EnumC1740a.f15587a;
        int r22 = r02.zzc;
        if (r22 == 0) goto L14;
        if (r22 != 1) goto L13;
        zzbn r53 = r02.zzd;
        h.R(r62);
    L17:
        r53.zzc();
        return new Long(r53.zza(TimeUnit.MILLISECONDS));
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        h.R(r62);
        zzbn r63 = new zzbn();
        r02.zzd = r63;
        r02.zzc = 1;
        if (r52.invoke(r02) == r13) goto L19;
        r53 = r63;
        goto L17
    L19:
        return r13;
    L7:
        r02 = new zzdv(this, r6);
        goto L8
    }

    private final Object zzm(long r7, InterfaceC1690d r9) {
        if ((r9 instanceof zzdw) == false) goto L7;
        zzdw r02 = (zzdw) r9;
        int r12 = r02.zzd;
        if ((r12 & Integer.MIN_VALUE) == 0) goto L7;
        r02.zzd = r12 - Integer.MIN_VALUE;
    L8:
        Object r92 = r02.zzb;
        EnumC1740a r13 = EnumC1740a.f15587a;
        int r22 = r02.zzd;
        zzbd r52 = null;
        if (r22 == 0) goto L20;
        if (r22 == 1) goto L19;
        if (r22 != 2) goto L18;
        r7 = r02.zza;
        zzec r03 = r02.zze;
        h.R(r92);     // Catch: Exception -> L15
    L27:
        long r72 = r7 - ((Number) r92).longValue();
        if (r72 < 500) goto L32;
        return new Long(r72);
    L32:
        throw new zzbd(zzbb.zzc, zzba.zzar, null);     // Catch: Exception -> L15
    L15:
        e = e;
    L36:
        if ((e instanceof zzbd) == false) goto L38;
        r52 = (zzbd) e;
    L38:
        if (r52 != null) goto L41;
        r52 = new zzbd(zzbb.zzc, zzba.zzar, e.getMessage());
    L41:
        if (l.c(r03.zzf, zzcm.zza()) == false) goto L43;
    L46:
        zzbd r73 = r03.zzd;
        if (r73 != null) goto L49;
        throw r52;
    L49:
        throw r73;
    L43:
        if (l.c(r03.zzf, zzcm.zzc()) == true) goto L46;
        throw r52;
    L18:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L19:
        r7 = r02.zza;
        zzec r23 = r02.zze;
        h.R(r92);
    L51:
        zzdy r93 = new zzdy(r7, r23, null);     // Catch: Exception -> L33
        r02.zze = r23;     // Catch: Exception -> L33
        r02.zza = r7;     // Catch: Exception -> L33
        r02.zzd = 2;     // Catch: Exception -> L33
        r92 = r23.zzl(r93, r02);     // Catch: Exception -> L33
        if (r92 == r13) goto L50;
        r03 = r23;
    L50:
        return r13;
    L33:
        e = e;
        r03 = r23;
        goto L36
    L20:
        h.R(r92);
        r02.zze = this;
        r02.zza = r7;
        r02.zzd = 1;
        if (zzn(r7, r02) == r13) goto L50;
        r23 = this;
    L7:
        r02 = new zzdw(this, r9);
        goto L8
    }

    private final Object zzn(long r9, InterfaceC1690d r11) {
        boolean r112 = l.c(this.zzf, zzcm.zzb());
        C1514n r02 = C1514n.f14137a;
        if (r112 == false) goto L5;
    L13:
        return r02;
    L5:
        if (l.c(this.zzf, zzcm.zzc()) == true) goto L13;
        if (l.c(this.zzf, zzcm.zza()) == true) goto L10;
    L12:
        this.zzf = zzcm.zzc();
        C0316u r32 = F.a();
        this.zzc = r32;
        F.x(this.zzg.zza(), null, new zzeb(this, r32, r9, null), 3);
        goto L13
    L10:
        if (zzo(this.zzd) == true) goto L12;
        return r02;
    }

    private static final boolean zzo(Exception r32) {
        if ((r32 instanceof zzbd) == false) goto L13;
        zzbd r33 = (zzbd) r32;
        if (l.c(r33.zzb(), zzbb.zzd) == false) goto L7;
        return false;
    L7:
        if (l.c(r33.zzb(), zzbb.zze) == false) goto L9;
        return false;
    L9:
        if (l.c(r33.zzb(), zzbb.zzf) == true) goto L15;
        return true;
    L15:
        return false;
    L13:
        return true;
    }

    @Override // com.google.android.recaptcha.internal.zzcn
    public final Object zza(String r18, RecaptchaAction r19, long r20, InterfaceC1690d r22) {
        if ((r22 instanceof zzdu) == false) goto L8;
        zzdu r23 = (zzdu) r22;
        int r32 = r23.zzd;
        if ((r32 & Integer.MIN_VALUE) == 0) goto L8;
        r23.zzd = r32 - Integer.MIN_VALUE;
    L7:
        zzdu r8 = r23;
        Object r02 = r8.zzb;
        EnumC1740a r24 = EnumC1740a.f15587a;
        int r33 = r8.zzd;
        if (r33 == 0) goto L29;
        if (r33 == 1) goto L26;
        if (r33 == 2) goto L23;
        if (r33 != 3) goto L22;
        String r25 = r8.zzf;
        zzec r34 = r8.zze;
        h.R(r02);     // Catch: Exception -> L17 zzbd -> L19
    L43:
        zzsr r03 = (zzsr) r02;     // Catch: Exception -> L17 zzbd -> L19
        r34.zza.zzq(r25, r03);     // Catch: Exception -> L17 zzbd -> L19
        return r03.zzj();
    L22:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L23:
        double r52 = r8.zza;
        RecaptchaAction r35 = r8.zzg;
        String r7 = r8.zzf;
        zzec r9 = r8.zze;
        h.R(r02);     // Catch: Exception -> L17 zzbd -> L19
        zzec r10 = r9;
        String r92 = r7;
    L37:
        zzsi r04 = (zzsi) r02;     // Catch: Exception -> L17 zzbd -> L19
        zzdt r72 = r10.zza;     // Catch: Exception -> L17 zzbd -> L19
        zzsc r11 = r10.zze;     // Catch: Exception -> L17 zzbd -> L19
        if (r11 != null) goto L40;
        r11 = null;
    L40:
        zzsp r05 = r72.zzi(r35, r04, r11);     // Catch: Exception -> L17 zzbd -> L19
        r8.zze = r10;     // Catch: Exception -> L17 zzbd -> L19
        r8.zzf = r92;     // Catch: Exception -> L17 zzbd -> L19
        r8.zzg = null;     // Catch: Exception -> L17 zzbd -> L19
        r8.zzd = 3;     // Catch: Exception -> L17 zzbd -> L19
        r02 = r10.zza.zzm(r05, r92, (long) r52, r8);     // Catch: Exception -> L17 zzbd -> L19
        if (r02 == r24) goto L45;
        r25 = r92;
        r34 = r10;
    L45:
        return r24;
    L26:
        r35 = r8.zzg;
        String r6 = r8.zzf;
        zzec r73 = r8.zze;
        h.R(r02);     // Catch: Exception -> L17 zzbd -> L19
        Object r62 = r02;
        String r06 = r6;
    L34:
        double r93 = ((Number) r62).longValue();     // Catch: Exception -> L17 zzbd -> L19
        zzdt r63 = r73.zza;     // Catch: Exception -> L17 zzbd -> L19
        double r112 = 0.45d * r93;     // Catch: Exception -> L17 zzbd -> L19
        r8.zze = r73;     // Catch: Exception -> L17 zzbd -> L19
        r8.zzf = r06;     // Catch: Exception -> L17 zzbd -> L19
        r8.zzg = r35;     // Catch: Exception -> L17 zzbd -> L19
        double r94 = r93 * 0.55d;     // Catch: Exception -> L17 zzbd -> L19
        r8.zza = r94;     // Catch: Exception -> L17 zzbd -> L19
        r8.zzd = 2;     // Catch: Exception -> L17 zzbd -> L19
        Object r53 = r63.zzl(r06, (long) r112, r8);     // Catch: Exception -> L17 zzbd -> L19
        if (r53 == r24) goto L45;
        r92 = r06;
        r02 = r53;
        r10 = r73;
        r52 = r94;
        goto L37
    L29:
        h.R(r02);
        r8.zze = this;     // Catch: Exception -> L17 zzbd -> L19
        r06 = r18;
        r8.zzf = r06;     // Catch: Exception -> L17 zzbd -> L19
        r35 = r19;
        r8.zzg = r35;     // Catch: Exception -> L17 zzbd -> L19
        r8.zzd = 1;     // Catch: Exception -> L17 zzbd -> L19
        r62 = zzm(r20, r8);     // Catch: Exception -> L17 zzbd -> L19
        if (r62 != r24) goto L33;
        return r24;
    L33:
        r73 = this;
    L19:
        e = move-exception;
        throw e;
    L17:
        e = move-exception;
        throw new zzbd(zzbb.zzb, zzba.zzay, e.getMessage());
    L8:
        r23 = new zzdu(this, r22);
        goto L7
    }

    @Override // com.google.android.recaptcha.internal.zzcn
    public final Object zzb(long r12, InterfaceC1690d r32) {
        Object r13 = zzn(r12, r32);
        if (r13 != EnumC1740a.f15587a) goto L6;
        return r13;
    L6:
        return C1514n.f14137a;
    }
}
