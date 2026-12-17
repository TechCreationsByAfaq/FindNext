package com.google.android.gms.internal.location;

import Q2.H;
import com.google.android.gms.common.api.internal.C0857q;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationResult;

/* loaded from: classes.dex */
final class zzdv extends H {
    private final zzdr zza;

    public zzdv(zzdr r22) {
        super("com.google.android.gms.location.ILocationCallback");
        this.zza = r22;
    }

    public final zzdv zzc(C0857q r22) {
        this.zza.zzb(r22);
        return this;
    }

    @Override // Q2.I
    public final void zzd(LocationResult r32) {
        this.zza.zza().b(new zzds(this, r32));
    }

    @Override // Q2.I
    public final void zze(LocationAvailability r32) {
        this.zza.zza().b(new zzdt(this, r32));
    }

    @Override // Q2.I
    public final void zzf() {
        this.zza.zza().b(new zzdu(this));
    }

    public final void zzg() {
        this.zza.zza().a();
    }

    public final /* synthetic */ zzdr zzh() {
        return this.zza;
    }
}
