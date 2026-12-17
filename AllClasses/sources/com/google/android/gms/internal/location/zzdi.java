package com.google.android.gms.internal.location;

import com.google.android.gms.common.api.internal.C0857q;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
final class zzdi implements zzdr {
    final /* synthetic */ C0857q zza;
    final /* synthetic */ TaskCompletionSource zzb;

    public zzdi(zzdz r12, C0857q r22, TaskCompletionSource r32) {
        this.zza = r22;
        this.zzb = r32;
    }

    @Override // com.google.android.gms.internal.location.zzdr
    public final C0857q zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.location.zzdr
    public final void zzb(C0857q r12) {
        throw new IllegalStateException();
    }

    @Override // com.google.android.gms.internal.location.zzdr
    public final void zzc() {
        this.zzb.trySetResult(null);
    }
}
