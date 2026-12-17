package com.google.android.gms.internal.mlkit_common;

/* loaded from: classes.dex */
public final class zzg {
    private final zzao zza;
    private Boolean zzb;

    private zzg() {
        this.zza = new zzao();
    }

    public final zzg zza(zzs r32) {
        zzaf.zzc(this.zzb, "Must call internal() or external() before appending rules.");
        this.zza.zzb(r32);
        return this;
    }

    public final zzg zzb() {
        if (this.zzb != null) goto L5;
        boolean r02 = true;
    L6:
        zzaf.zze(r02, "A SourcePolicy can only set internal() or external() once.");
        this.zzb = Boolean.FALSE;
        return this;
    L5:
        r02 = false;
        goto L6
    }

    public final zzg zzc() {
        if (this.zzb != null) goto L5;
        boolean r02 = true;
    L6:
        zzaf.zze(r02, "A SourcePolicy can only set internal() or external() once.");
        this.zzb = Boolean.TRUE;
        return this;
    L5:
        r02 = false;
        goto L6
    }

    public final zzi zzd() {
        zzaf.zzc(this.zzb, "Must call internal() or external() when building a SourcePolicy.");
        boolean r42 = false;
        return new zzi(this.zzb.booleanValue(), r42, this.zza.zzc(), null);
    }

    public /* synthetic */ zzg(zzf r12) {
        this.zza = new zzao();
    }
}
