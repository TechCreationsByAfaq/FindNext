package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import com.google.android.gms.common.api.InterfaceC0839b;
import com.google.android.gms.common.api.p;
import com.google.android.gms.location.LocationRequest;

/* loaded from: classes.dex */
final class zzat extends zzba {
    final /* synthetic */ PendingIntent zza;
    final /* synthetic */ LocationRequest zzb;

    public zzat(zzbb r12, p r22, PendingIntent r32, LocationRequest r42) {
        this.zza = r32;
        this.zzb = r42;
        super(r22);
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC0845e
    public final /* bridge */ /* synthetic */ void doExecute(InterfaceC0839b r42) {
        ((zzdz) r42).zzu(this.zza, this.zzb, zzbb.zza(this));
    }
}
