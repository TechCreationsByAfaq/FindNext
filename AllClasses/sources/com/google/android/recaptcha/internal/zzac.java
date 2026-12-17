package com.google.android.recaptcha.internal;

import B5.e;
import K2.h;
import L5.D;
import com.google.android.play.core.integrity.StandardIntegrityException;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
final class zzac extends AbstractC1789i implements e {
    Object zza;
    int zzb;
    final /* synthetic */ zzae zzc;
    final /* synthetic */ String zzd;

    public zzac(zzae r12, String r22, InterfaceC1690d r32) {
        this.zzc = r12;
        this.zzd = r22;
        super(2, r32);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        return new zzac(this.zzc, this.zzd, r42);
    }

    @Override // B5.e
    public final /* bridge */ /* synthetic */ Object invoke(Object r12, Object r22) {
        return ((zzac) create((D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v6, types: [com.google.android.recaptcha.internal.zzen] */
    /* JADX WARN: Type inference failed for: r1v9 */
    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r7) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        zzen r12 = this.zzb;
        if (r12 == 0) goto L11;
        if (r12 == 1) goto L6;
        zzy r03 = (zzy) this.zza;
        h.R(r7);
    L52:
        int r22 = r03.zza();
        zztd r72 = (zztd) ((zzte) r7).zzr();
        r72.zzf(r03.zza());
        return new zzw(r22, (zzte) r72.zzi());
    L6:
        zzen r13 = (zzen) this.zza;
        h.R(r7);     // Catch: Exception -> L9
        r12 = r13;
    L14:
        r12.zza();     // Catch: Exception -> L9
        zzae r23 = this.zzc;     // Catch: Exception -> L9
        zztf r32 = zzti.zzf();     // Catch: Exception -> L9
        zztg r42 = zzth.zzf();     // Catch: Exception -> L9
        r42.zzw((String) r7);     // Catch: Exception -> L9
        r32.zzf((zzth) r42.zzi());     // Catch: Exception -> L9
        return zzz.zza(r23, (zzti) r32.zzi());
    L11:
        h.R(r7);
        zzen r14 = zzz.zzb(this.zzc, this.zzd);
        zzae r73 = this.zzc;     // Catch: Exception -> L9
        zzan r33 = zzae.zzg(r73);     // Catch: Exception -> L9
        String r74 = zzae.zzh(r73);     // Catch: Exception -> L9
        this.zza = r14;     // Catch: Exception -> L9
        this.zzb = 1;     // Catch: Exception -> L9
        r7 = r33.zzc(r74, this);     // Catch: Exception -> L9
        r12 = r14;
        if (r7 != r02) goto L14;
        return r02;
    L9:
        e = move-exception;
        r12.zzb(new zzbd(zzbb.zzb, zzba.zzaa, e.getMessage()));
        zzae r15 = this.zzc;
        this.zza = r15;
        int r24 = 2;
        this.zzb = 2;
        if ((e instanceof StandardIntegrityException) == false) goto L48;
        int r75 = ((StandardIntegrityException) e).getErrorCode();
        if (r75 != (-100)) goto L22;
        r24 = 44;
    L49:
        zztd r76 = zzte.zzf();
        r76.zzq(r24);
        r76.zzr(15);
        r7 = r76.zzi();
        if (r7 == r02) goto L54;
        r03 = r15;
        goto L52
    L54:
        return r02;
    L22:
        if (r75 != (-12)) goto L24;
        r24 = 39;
        goto L49
    L24:
        if (r75 != (-3)) goto L26;
        r24 = 30;
        goto L49
    L26:
        if (r75 != (-2)) goto L28;
        r24 = 29;
        goto L49
    L28:
        if (r75 == (-1)) goto L43;
        switch(r75) {
            case -19: goto L42;
            case -18: goto L41;
            case -17: goto L40;
            case -16: goto L39;
            case -15: goto L38;
            case -14: goto L37;
            default: goto L30;
        };
    L30:
        switch(r75) {
            case -9: goto L36;
            case -8: goto L35;
            case -7: goto L34;
            case -6: goto L33;
            case -5: goto L32;
            default: goto L49;
        };
    L32:
        r24 = 32;
        goto L49
    L33:
        r24 = 33;
        goto L49
    L34:
        r24 = 34;
        goto L49
    L35:
        r24 = 35;
        goto L49
    L36:
        r24 = 36;
        goto L49
    L37:
        r24 = 41;
        goto L49
    L38:
        r24 = 42;
        goto L49
    L39:
        r24 = 43;
        goto L49
    L40:
        r24 = 52;
        goto L49
    L41:
        r24 = 53;
        goto L49
    L42:
        r24 = 54;
        goto L49
    L43:
        r24 = 28;
        goto L49
    L48:
        r24 = 45;
        goto L49
    }
}
