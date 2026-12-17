package com.google.android.recaptcha.internal;

/* loaded from: classes.dex */
public abstract class zzna extends zznd implements zzoj {
    protected zzmt zzb;

    public zzna() {
        this.zzb = zzmt.zzd();
    }

    public final zzmt zzi() {
        if (this.zzb.zzj() == false) goto L6;
        this.zzb = this.zzb.zzc();
    L6:
        return this.zzb;
    }
}
