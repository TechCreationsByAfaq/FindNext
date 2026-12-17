package com.google.android.recaptcha.internal;

import B5.c;
import K2.h;
import L5.F;
import d4.AbstractC0984a;
import s5.InterfaceC1690d;
import t5.EnumC1740a;

/* loaded from: classes.dex */
public final class zzbq {
    public static final zzbq zza = null;

    static {
        zza = new zzbq();
    }

    private zzbq() {
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00b0 -> B:13:0x003d). Please report as a decompilation issue!!! */
    public final Object zza(c r19, long r20, long r22, double r24, c r26, InterfaceC1690d r27) {
        if ((r27 instanceof zzbp) == false) goto L7;
        zzbp r12 = (zzbp) r27;
        int r23 = r12.zzh;
        if ((r23 & Integer.MIN_VALUE) == 0) goto L7;
        r12.zzh = r23 - Integer.MIN_VALUE;
    L8:
        Object r02 = r12.zzf;
        EnumC1740a r32 = EnumC1740a.f15587a;
        int r42 = r12.zzh;
        if (r42 == 0) goto L21;
        if (r42 == 1) goto L16;
        if (r42 != 2) goto L15;
        long r7 = r12.zzd;
        double r9 = r12.zze;
        long r11 = r12.zzc;
        c r43 = (c) r12.zzb;
        c r13 = (c) r12.zza;
        h.R(r02);
    L13:
        c r15 = r13;
        zzbp r132 = r12;
        c r14 = r15;
        double r16 = r9;
        long r92 = r11;
        double r112 = r16;
    L37:
        r132.zza = r14;     // Catch: Exception -> L26
        r132.zzb = r43;     // Catch: Exception -> L26
        r132.zzc = r92;     // Catch: Exception -> L26
        r132.zze = r112;     // Catch: Exception -> L26
        r132.zzd = r7;     // Catch: Exception -> L26
        r132.zzh = 1;     // Catch: Exception -> L26
        r02 = r43.invoke(r132);     // Catch: Exception -> L26
        if (r02 != r32) goto L25;
        return r32;
    L25:
        return r02;
    L26:
        Exception e6 = e;
        zzbp r152 = r132;
        r13 = r14;
        r12 = r152;
        long r162 = r92;
        r9 = r112;
        r11 = r162;
    L29:
        if (((Boolean) r13.invoke(e6)).booleanValue() == false) goto L34;
        r7 = AbstractC0984a.t((long) (r7 * r9), r11);
        r12.zza = r13;
        r12.zzb = r43;
        r12.zzc = r11;
        r12.zze = r9;
        r12.zzd = r7;
        r12.zzh = 2;
        if (F.i(r7, r12) != r32) goto L13;
        return r32;
    L34:
        throw e6;
    L15:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L16:
        r7 = r12.zzd;
        r9 = r12.zze;
        r11 = r12.zzc;
        r43 = (c) r12.zzb;
        r13 = (c) r12.zza;
        h.R(r02);     // Catch: Exception -> L19
    L19:
        e6 = e;
        goto L29
    L21:
        h.R(r02);
        r7 = r20;
        r92 = r22;
        r112 = r24;
        r43 = r26;
        r132 = r12;
        r14 = r19;
    L7:
        r12 = new zzbp(this, r27);
        goto L8
    }
}
