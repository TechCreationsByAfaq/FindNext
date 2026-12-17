package com.google.android.gms.internal.location;

import com.google.android.gms.common.api.internal.InterfaceC0862w;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
final /* synthetic */ class zzdc implements InterfaceC0862w {
    static final /* synthetic */ zzdc zza = null;

    static {
        zza = new zzdc();
    }

    private /* synthetic */ zzdc() {
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0862w
    public final /* synthetic */ void accept(Object r22, Object r32) {
        ((zzv) ((zzdz) r22).getService()).zzE(new zzdm((TaskCompletionSource) r32));
    }
}
