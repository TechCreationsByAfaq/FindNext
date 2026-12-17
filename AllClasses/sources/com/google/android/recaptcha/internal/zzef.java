package com.google.android.recaptcha.internal;

import K2.h;
import com.google.android.recaptcha.RecaptchaAction;
import kotlin.jvm.internal.l;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;

/* loaded from: classes.dex */
public final class zzef implements zzcn {
    private final zzdt zza;
    private zzcm zzb;
    private zzsc zzc;

    public zzef(zzdt r12) {
        this.zza = r12;
        this.zzb = zzcm.zzd();
    }

    @Override // com.google.android.recaptcha.internal.zzcn
    public final Object zza(String r18, RecaptchaAction r19, long r20, InterfaceC1690d r22) {
        String r02 = r18;
        if ((r22 instanceof zzed) == false) goto L8;
        zzed r32 = (zzed) r22;
        int r42 = r32.zzd;
        if ((r42 & Integer.MIN_VALUE) == 0) goto L8;
        r32.zzd = r42 - Integer.MIN_VALUE;
    L7:
        zzed r9 = r32;
        Object r23 = r9.zzb;
        EnumC1740a r33 = EnumC1740a.f15587a;
        int r43 = r9.zzd;
        if (r43 == 0) goto L25;
        if (r43 == 1) goto L22;
        if (r43 != 2) goto L21;
        r02 = r9.zzf;
        zzef r34 = r9.zze;
        h.R(r23);     // Catch: Exception -> L16 zzbd -> L18
    L37:
        zzsr r24 = (zzsr) r23;     // Catch: Exception -> L16 zzbd -> L18
        r34.zza.zzq(r02, r24);     // Catch: Exception -> L16 zzbd -> L18
        return r24.zzj();
    L21:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L22:
        double r10 = r9.zza;
        RecaptchaAction r03 = r9.zzg;
        String r44 = r9.zzf;
        zzef r6 = r9.zze;
        h.R(r23);     // Catch: Exception -> L16 zzbd -> L18
        double r11 = r10;
        zzef r102 = r6;
        RecaptchaAction r45 = r03;
        r02 = r44;
    L31:
        zzsi r25 = (zzsi) r23;     // Catch: Exception -> L16 zzbd -> L18
        zzdt r62 = r102.zza;     // Catch: Exception -> L16 zzbd -> L18
        zzsc r8 = r102.zzc;     // Catch: Exception -> L16 zzbd -> L18
        if (r8 != null) goto L34;
        r8 = null;
    L34:
        zzsp r26 = r62.zzi(r45, r25, r8);     // Catch: Exception -> L16 zzbd -> L18
        r9.zze = r102;     // Catch: Exception -> L16 zzbd -> L18
        r9.zzf = r02;     // Catch: Exception -> L16 zzbd -> L18
        r9.zzg = null;     // Catch: Exception -> L16 zzbd -> L18
        r9.zzd = 2;     // Catch: Exception -> L16 zzbd -> L18
        r23 = r102.zza.zzm(r26, r02, (long) r11, r9);     // Catch: Exception -> L16 zzbd -> L18
        if (r23 == r33) goto L39;
        r34 = r102;
    L39:
        return r33;
    L25:
        h.R(r23);
        if (l.c(this.zzb, zzcm.zzb()) == false) goto L41;
        double r103 = r20;
        zzdt r27 = this.zza;     // Catch: Exception -> L16 zzbd -> L18
        double r12 = 0.45d * r103;     // Catch: Exception -> L16 zzbd -> L18
        r9.zze = this;     // Catch: Exception -> L16 zzbd -> L18
        r9.zzf = r02;     // Catch: Exception -> L16 zzbd -> L18
        r45 = r19;
        r9.zzg = r45;     // Catch: Exception -> L16 zzbd -> L18
        double r104 = r103 * 0.55d;     // Catch: Exception -> L16 zzbd -> L18
        r9.zza = r104;     // Catch: Exception -> L16 zzbd -> L18
        r9.zzd = 1;     // Catch: Exception -> L16 zzbd -> L18
        r23 = r27.zzl(r02, (long) r12, r9);     // Catch: Exception -> L16 zzbd -> L18
        if (r23 == r33) goto L39;
        r11 = r104;
        r102 = this;
        goto L31
    L41:
        throw new zzbd(zzbb.zzb, zzba.zzar, null);     // Catch: Exception -> L16 zzbd -> L18
    L18:
        e = move-exception;
        throw e;
    L16:
        e = move-exception;
        throw new zzbd(zzbb.zzb, zzba.zzaz, e.getMessage());
    L8:
        r32 = new zzed(this, r22);
        goto L7
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v9, types: [com.google.android.recaptcha.internal.zzef] */
    @Override // com.google.android.recaptcha.internal.zzcn
    public final Object zzb(zzef r12, InterfaceC1690d r14) {
        if ((r14 instanceof zzee) == false) goto L7;
        zzee r02 = (zzee) r14;
        int r13 = r02.zzd;
        if ((r13 & Integer.MIN_VALUE) == 0) goto L7;
        r02.zzd = r13 - Integer.MIN_VALUE;
    L8:
        Object r142 = r02.zzb;
        EnumC1740a r15 = EnumC1740a.f15587a;
        int r22 = r02.zzd;
        C1514n r32 = C1514n.f14137a;
        if (r22 == 0) goto L24;
        if (r22 == 1) goto L19;
        if (r22 != 2) goto L18;
        zzef r122 = r02.zze;
        h.R(r142);     // Catch: zzbd -> L15
        r12 = r122;
    L35:
        r12.zzb = zzcm.zzb();     // Catch: zzbd -> L15
        return r32;
    L18:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L19:
        double r123 = r02.zza;
        zzef r23 = r02.zze;
        h.R(r142);     // Catch: zzbd -> L22
        Object r24 = r142;
        double r132 = r123;
        zzef r124 = r23;
    L33:
        zzsc r25 = (zzsc) r24;     // Catch: zzbd -> L15
        r124.zzc = r25;     // Catch: zzbd -> L15
        r02.zze = r124;     // Catch: zzbd -> L15
        r02.zzd = 2;     // Catch: zzbd -> L15
        Object r133 = r124.zza.zzn(r25, (long) r132, r02);     // Catch: zzbd -> L15
        r12 = r124;
        if (r133 != r15) goto L35;
    L37:
        return r15;
    L22:
        e = e;
        r12 = r23;
    L40:
        r12.zzb = zzcm.zza();
        throw e;
    L24:
        h.R(r142);
        if (l.c(this.zzb, zzcm.zzb()) == false) goto L27;
    L42:
        return r32;
    L27:
        if (l.c(this.zzb, zzcm.zza()) == true) goto L42;
        this.zzb = zzcm.zzc();
        double r125 = r12;
        zzdt r143 = this.zza;     // Catch: zzbd -> L38
        double r6 = 0.6d * r125;     // Catch: zzbd -> L38
        r02.zze = this;     // Catch: zzbd -> L38
        double r126 = r125 * 0.4d;     // Catch: zzbd -> L38
        r02.zza = r126;     // Catch: zzbd -> L38
        r02.zzd = 1;     // Catch: zzbd -> L38
        Object r144 = r143.zzo((long) r6, r02);     // Catch: zzbd -> L38
        if (r144 == r15) goto L37;
        r24 = r144;
        r132 = r126;
        r124 = this;
    L38:
        e = move-exception;
        e = e;
        r12 = this;
    L15:
        e = e;
    L7:
        r02 = new zzee(this, r14);
        goto L8
    }
}
