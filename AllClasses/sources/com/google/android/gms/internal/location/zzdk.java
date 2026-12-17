package com.google.android.gms.internal.location;

import K2.h;
import android.location.Location;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
final class zzdk extends zzy {
    final /* synthetic */ TaskCompletionSource zza;

    public zzdk(TaskCompletionSource r12) {
        this.zza = r12;
    }

    @Override // com.google.android.gms.internal.location.zzz
    public final void zzb(Status r22, Location r32) {
        h.Q(r22, r32, this.zza);
    }
}
