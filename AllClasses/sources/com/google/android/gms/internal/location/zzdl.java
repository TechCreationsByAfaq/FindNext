package com.google.android.gms.internal.location;

import K2.h;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
final class zzdl extends zzw {
    final /* synthetic */ TaskCompletionSource zza;

    public zzdl(TaskCompletionSource r12) {
        this.zza = r12;
    }

    @Override // com.google.android.gms.internal.location.zzx
    public final void zzb(Status r22, LocationAvailability r32) {
        h.Q(r22, r32, this.zza);
    }
}
