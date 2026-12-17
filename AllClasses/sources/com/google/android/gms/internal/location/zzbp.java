package com.google.android.gms.internal.location;

import Q2.C0451f;
import com.google.android.gms.common.api.i;
import com.google.android.gms.common.api.internal.InterfaceC0862w;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
final /* synthetic */ class zzbp implements InterfaceC0862w {
    private final /* synthetic */ C0451f zza;
    private final /* synthetic */ CancellationToken zzb;

    public /* synthetic */ zzbp(C0451f r12, CancellationToken r22) {
        this.zza = r12;
        this.zzb = r22;
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0862w
    public final /* synthetic */ void accept(Object r32, Object r42) {
        zzdz r33 = (zzdz) r32;
        i r02 = zzbi.zzb;
        C0451f r03 = this.zza;
        CancellationToken r12 = this.zzb;
        r33.zzr(r03, r12, (TaskCompletionSource) r42);
    }
}
