package com.google.android.gms.internal.auth;

/* loaded from: classes.dex */
final class zzga implements zzgh {
    private final zzfw zza;
    private final zzgy zzb;
    private final zzel zzc;

    private zzga(zzgy r12, zzel r22, zzfw r32) {
        this.zzb = r12;
        this.zzc = r22;
        this.zza = r32;
    }

    public static zzga zzb(zzgy r12, zzel r22, zzfw r32) {
        return new zzga(r12, r22, r32);
    }

    @Override // com.google.android.gms.internal.auth.zzgh
    public final int zza(Object r22) {
        return this.zzb.zza(r22).hashCode();
    }

    @Override // com.google.android.gms.internal.auth.zzgh
    public final Object zzd() {
        return ((zzes) ((zzeu) this.zza).zzi(5, null, null)).zzg();
    }

    @Override // com.google.android.gms.internal.auth.zzgh
    public final void zze(Object r22) {
        this.zzb.zze(r22);
        this.zzc.zzb(r22);
    }

    @Override // com.google.android.gms.internal.auth.zzgh
    public final void zzf(Object r22, Object r32) {
        zzgj.zzf(this.zzb, r22, r32);
    }

    @Override // com.google.android.gms.internal.auth.zzgh
    public final void zzg(Object r12, byte[] r22, int r32, int r42, zzds r52) {
        zzeu r23 = (zzeu) r12;
        if (r23.zzc != zzgz.zza()) goto L6;
        r23.zzc = zzgz.zzc();
    L6:
        zzet r13 = (zzet) r12;
        throw null;
    }

    @Override // com.google.android.gms.internal.auth.zzgh
    public final boolean zzh(Object r22, Object r32) {
        if (this.zzb.zza(r22).equals(this.zzb.zza(r32)) == true) goto L6;
        return false;
    L6:
        return true;
    }

    @Override // com.google.android.gms.internal.auth.zzgh
    public final boolean zzi(Object r22) {
        this.zzc.zza(r22);
        throw null;
    }
}
