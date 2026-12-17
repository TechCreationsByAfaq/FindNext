package com.google.android.gms.internal.location;

import Q2.K;
import android.location.Location;
import com.google.android.gms.common.api.internal.C0857q;

/* loaded from: classes.dex */
final class zzdy extends K {
    private final zzdr zza;

    public zzdy(zzdr r22) {
        super("com.google.android.gms.location.ILocationListener");
        this.zza = r22;
    }

    public final zzdy zzc(C0857q r22) {
        this.zza.zzb(r22);
        return this;
    }

    @Override // Q2.L
    public final void zzd(Location r32) {
        this.zza.zza().b(new zzdw(this, r32));
    }

    @Override // Q2.L
    public final void zze() {
        this.zza.zza().b(new zzdx(this));
    }

    public final void zzf() {
        this.zza.zza().a();
    }

    public final /* synthetic */ zzdr zzg() {
        return this.zza;
    }
}
