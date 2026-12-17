package com.google.android.recaptcha.internal;

/* loaded from: classes.dex */
public class zzmz extends zzmx implements zzoj {
    public zzmz(zzna r12) {
        super(r12);
    }

    public final zzna zze() {
        if (((zzna) this.zza).zzL() == false) goto L5;
        ((zzna) this.zza).zzb.zzg();
        return (zzna) super.zzj();
    L5:
        return (zzna) this.zza;
    }

    @Override // com.google.android.recaptcha.internal.zzmx
    public final /* bridge */ /* synthetic */ zznd zzj() {
        return zze();
    }

    @Override // com.google.android.recaptcha.internal.zzmx, com.google.android.recaptcha.internal.zzoh
    public final /* bridge */ /* synthetic */ zzoi zzl() {
        return zze();
    }

    @Override // com.google.android.recaptcha.internal.zzmx
    public final void zzo() {
        super.zzo();
        if (((zzna) this.zza).zzb == zzmt.zzd()) goto L6;
        zzna r02 = (zzna) this.zza;
        r02.zzb = r02.zzb.zzc();
        return;
    }
}
