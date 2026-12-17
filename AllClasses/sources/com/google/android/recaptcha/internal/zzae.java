package com.google.android.recaptcha.internal;

import K2.h;
import L5.D;
import L5.F;
import android.content.Context;
import java.nio.charset.StandardCharsets;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;

/* loaded from: classes.dex */
public final class zzae implements zzy {
    private final zzek zza;
    private final Context zzb;
    private final zzan zzc;
    private boolean zzd;
    private String zze;
    private final zzbs zzf;

    public zzae(zzek r12, Context r22, D r32, zzan r42, zzbs r52) {
        this.zza = r12;
        this.zzb = r22;
        this.zzc = r42;
        this.zzf = r52;
        this.zzd = true;
        this.zze = "";
    }

    public static final /* synthetic */ zzan zzg(zzae r02) {
        return r02.zzc;
    }

    public static final /* synthetic */ String zzh(zzae r02) {
        return r02.zze;
    }

    private static final String zzi(zzle r32) {
        zzkh r02 = zzkh.zzg();
        byte[] r33 = r32.zzl();
        String r34 = r02.zzi(r33, 0, r33.length);
        byte[] r35 = zzjz.zza().zza(r34, StandardCharsets.UTF_8).zzd();
        zzle r36 = zzle.zzk(r35, 0, r35.length);
        zzkh r03 = zzkh.zzh();
        byte[] r37 = r36.zzl();
        return r03.zzi(r37, 0, r37.length);
    }

    @Override // com.google.android.recaptcha.internal.zzy
    public final int zza() {
        return 2;
    }

    @Override // com.google.android.recaptcha.internal.zzy
    public final zzek zzb() {
        return this.zza;
    }

    @Override // com.google.android.recaptcha.internal.zzy
    public final Object zzc(String r32, InterfaceC1690d r42) {
        return F.h(new zzac(this, r32, null), r42);
    }

    @Override // com.google.android.recaptcha.internal.zzy
    public final Object zzd(zzse r12, InterfaceC1690d r13) {
        if ((r13 instanceof zzad) == false) goto L7;
        zzad r02 = (zzad) r13;
        int r14 = r02.zzd;
        if ((r14 & Integer.MIN_VALUE) == 0) goto L7;
        r02.zzd = r14 - Integer.MIN_VALUE;
    L8:
        Object r132 = r02.zzb;
        EnumC1740a r15 = EnumC1740a.f15587a;
        int r22 = r02.zzd;
        C1514n r32 = C1514n.f14137a;
        if (r22 == 0) goto L16;
        if (r22 == 1) goto L15;
        if (r22 != 2) goto L14;
        zzen r122 = (zzen) r02.zza;
        h.R(r132);
    L27:
        r122.zza();
        return r32;
    L14:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L15:
        r122 = r02.zze;
        zzae r23 = (zzae) r02.zza;
        h.R(r132);
    L24:
        zzan r133 = r23.zzc;
        r02.zza = r122;
        r02.zze = null;
        r02.zzd = 2;
        if (r133.zze(r02) != r15) goto L27;
    L29:
        return r15;
    L16:
        h.R(r132);
        zzen r134 = zzz.zzc(this);
        if (this.zzf.zza(this.zzb) == 3) goto L19;
    L30:
        this.zzd = false;
        r134.zzb(new zzbd(zzbb.zzb, zzba.zzab, null));
        return r32;
    L19:
        if (r12.zzf() == 0) goto L30;
        this.zze = zzi(r12.zzg());
        zzan r24 = this.zzc;
        long r7 = r12.zzf();
        r02.zza = this;
        r02.zze = r134;
        r02.zzd = 1;
        if (r24.zzd(r7, r02) == r15) goto L29;
        r23 = this;
        r122 = r134;
    L7:
        r02 = new zzad(this, r13);
        goto L8
    }

    @Override // com.google.android.recaptcha.internal.zzy
    public final void zze(zzsr r12) {
        this.zze = zzi(r12.zzf());
    }

    @Override // com.google.android.recaptcha.internal.zzy
    public final boolean zzf() {
        return this.zzd;
    }
}
