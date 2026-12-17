package com.google.android.gms.internal.location;

import com.google.android.gms.common.api.InterfaceC0839b;
import com.google.android.gms.common.api.internal.C0857q;
import com.google.android.gms.common.api.p;
import com.google.android.gms.location.LocationRequest;

/* loaded from: classes.dex */
final class zzas extends zzba {
    final /* synthetic */ C0857q zza;
    final /* synthetic */ LocationRequest zzb;

    public zzas(zzbb r12, p r22, C0857q r32, LocationRequest r42) {
        this.zza = r32;
        this.zzb = r42;
        super(r22);
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC0845e
    public final /* bridge */ /* synthetic */ void doExecute(InterfaceC0839b r42) {
        ((zzdz) r42).zzt(new zzaz(this.zza), this.zzb, zzbb.zza(this));
    }
}
