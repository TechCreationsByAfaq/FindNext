package com.google.android.recaptcha.internal;

/* loaded from: classes.dex */
final class zzpn extends zzpl {
    public zzpn() {
    }

    @Override // com.google.android.recaptcha.internal.zzpl
    public final /* bridge */ /* synthetic */ Object zza(Object r32) {
        zznd r33 = (zznd) r32;
        zzpm r02 = r33.zzc;
        if (r02 != zzpm.zzc()) goto L6;
        zzpm r03 = zzpm.zzf();
        r33.zzc = r03;
        return r03;
    L6:
        return r02;
    }

    @Override // com.google.android.recaptcha.internal.zzpl
    public final /* synthetic */ Object zzb() {
        return zzpm.zzf();
    }

    @Override // com.google.android.recaptcha.internal.zzpl
    public final /* synthetic */ Object zzc(Object r12) {
        zzpm r13 = (zzpm) r12;
        r13.zzh();
        return r13;
    }

    @Override // com.google.android.recaptcha.internal.zzpl
    public final /* bridge */ /* synthetic */ void zzd(Object r12, int r22, int r32) {
        ((zzpm) r12).zzj((r22 << 3) | 5, Integer.valueOf(r32));
    }

    @Override // com.google.android.recaptcha.internal.zzpl
    public final /* bridge */ /* synthetic */ void zze(Object r12, int r22, long r32) {
        ((zzpm) r12).zzj((r22 << 3) | 1, Long.valueOf(r32));
    }

    @Override // com.google.android.recaptcha.internal.zzpl
    public final /* bridge */ /* synthetic */ void zzf(Object r12, int r22, Object r32) {
        ((zzpm) r12).zzj((r22 << 3) | 3, (zzpm) r32);
    }

    @Override // com.google.android.recaptcha.internal.zzpl
    public final /* bridge */ /* synthetic */ void zzg(Object r12, int r22, zzle r32) {
        ((zzpm) r12).zzj((r22 << 3) | 2, r32);
    }

    @Override // com.google.android.recaptcha.internal.zzpl
    public final /* bridge */ /* synthetic */ void zzh(Object r12, int r22, long r32) {
        ((zzpm) r12).zzj(r22 << 3, Long.valueOf(r32));
    }

    @Override // com.google.android.recaptcha.internal.zzpl
    public final void zzi(Object r12) {
        ((zznd) r12).zzc.zzh();
    }

    @Override // com.google.android.recaptcha.internal.zzpl
    public final /* synthetic */ void zzj(Object r12, Object r22) {
        ((zznd) r12).zzc = (zzpm) r22;
    }
}
