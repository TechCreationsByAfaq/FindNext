package com.google.android.recaptcha.internal;

import I2.b;
import o5.C1507g;
import o5.C1514n;
import o5.InterfaceC1505e;
import p5.AbstractC1557w;
import s5.InterfaceC1690d;
import v0.c;

/* loaded from: classes.dex */
public final class zzp implements zzy {
    private final zzek zza;
    private final InterfaceC1505e zzb;
    private boolean zzc;

    public zzp(zzek r12) {
        this.zza = r12;
        int r13 = zzav.zza;
        this.zzb = b.L(zzo.zza);
        this.zzc = true;
    }

    private final zzbf zzg() {
        return (zzbf) this.zzb.getValue();
    }

    @Override // com.google.android.recaptcha.internal.zzy
    public final int zza() {
        return 25;
    }

    @Override // com.google.android.recaptcha.internal.zzy
    public final zzek zzb() {
        return this.zza;
    }

    @Override // com.google.android.recaptcha.internal.zzy
    public final Object zzc(String r22, InterfaceC1690d r32) {
        zzen r23 = zzz.zzb(this, r22);
        String r33 = zzg().zza();
        r23.zza();
        zztf r24 = zzti.zzf();
        zztg r02 = zzth.zzf();
        r02.zzw(r33);
        r24.zze(c.W(r02.zzi()));
        return zzz.zza(this, (zzti) r24.zzi());
    }

    @Override // com.google.android.recaptcha.internal.zzy
    public final Object zzd(zzse r52, InterfaceC1690d r6) {
        zzen r62 = zzz.zzc(this);
        int r02 = r52.zzl().length();
        C1514n r12 = C1514n.f14137a;
        if (r02 != 0) goto L6;
        this.zzc = false;
        r62.zzb(new zzbd(zzbb.zzb, zzba.zzab, null));
        return r12;
    L6:
        zzg().zzb(AbstractC1557w.Y(new C1507g("_GRECAPTCHA_KC", r52.zzl())));
        r62.zza();
        return r12;
    }

    @Override // com.google.android.recaptcha.internal.zzy
    public final void zze(zzsr r12) {
    }

    @Override // com.google.android.recaptcha.internal.zzy
    public final boolean zzf() {
        return this.zzc;
    }
}
