package com.google.android.recaptcha.internal;

/* loaded from: classes.dex */
final class zznb implements zzms {
    final int zza;
    final zzpw zzb;

    public zznb(zzng r12, int r22, zzpw r32, boolean r42, boolean r52) {
        this.zza = r22;
        this.zzb = r32;
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object r22) {
        int r23 = ((zznb) r22).zza;
        return this.zza - r23;
    }

    @Override // com.google.android.recaptcha.internal.zzms
    public final int zza() {
        return this.zza;
    }

    @Override // com.google.android.recaptcha.internal.zzms
    public final zzoh zzb(zzoh r12, zzoi r22) {
        zzmx r13 = (zzmx) r12;
        r13.zzh((zznd) r22);
        return r13;
    }

    @Override // com.google.android.recaptcha.internal.zzms
    public final zzon zzc(zzon r12, zzon r22) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.recaptcha.internal.zzms
    public final zzpw zzd() {
        return this.zzb;
    }

    @Override // com.google.android.recaptcha.internal.zzms
    public final zzpx zze() {
        return this.zzb.zza();
    }

    @Override // com.google.android.recaptcha.internal.zzms
    public final boolean zzf() {
        return false;
    }

    @Override // com.google.android.recaptcha.internal.zzms
    public final boolean zzg() {
        return false;
    }
}
