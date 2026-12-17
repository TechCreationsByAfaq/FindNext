package com.google.android.gms.internal.location;

import K2.h;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.AbstractBinderC0850j;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
final class zzdj extends AbstractBinderC0850j {
    final /* synthetic */ Object zza;
    final /* synthetic */ TaskCompletionSource zzb;

    public zzdj(Object r12, TaskCompletionSource r22) {
        this.zza = r12;
        this.zzb = r22;
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0851k
    public final void onResult(Status r32) {
        h.Q(r32, this.zza, this.zzb);
    }
}
