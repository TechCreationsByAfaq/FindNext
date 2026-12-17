package com.google.android.gms.internal.auth;

/* loaded from: classes.dex */
final class zzha extends zzgy {
    public zzha() {
    }

    @Override // com.google.android.gms.internal.auth.zzgy
    public final /* synthetic */ Object zza(Object r12) {
        return ((zzeu) r12).zzc;
    }

    @Override // com.google.android.gms.internal.auth.zzgy
    public final /* bridge */ /* synthetic */ Object zzb(Object r22, Object r32) {
        zzgz r33 = (zzgz) r32;
        if (r33.equals(zzgz.zza()) == false) goto L6;
        return r22;
    L6:
        return zzgz.zzb((zzgz) r22, r33);
    }

    @Override // com.google.android.gms.internal.auth.zzgy
    public final /* synthetic */ Object zzc() {
        return zzgz.zzc();
    }

    @Override // com.google.android.gms.internal.auth.zzgy
    public final /* bridge */ /* synthetic */ void zzd(Object r12, int r22, long r32) {
        zzgz r13 = (zzgz) r12;
        int r23 = r22 << 3;
        r13.zzf(r23, Long.valueOf(r32));
    }

    @Override // com.google.android.gms.internal.auth.zzgy
    public final void zze(Object r12) {
        ((zzeu) r12).zzc.zzd();
    }

    @Override // com.google.android.gms.internal.auth.zzgy
    public final /* synthetic */ void zzf(Object r12, Object r22) {
        ((zzeu) r12).zzc = (zzgz) r22;
    }
}
