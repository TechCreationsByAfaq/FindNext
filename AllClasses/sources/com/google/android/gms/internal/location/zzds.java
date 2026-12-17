package com.google.android.gms.internal.location;

import Q2.o;
import com.google.android.gms.common.api.internal.InterfaceC0856p;
import com.google.android.gms.location.LocationResult;

/* loaded from: classes.dex */
final class zzds implements InterfaceC0856p {
    final /* synthetic */ LocationResult zza;

    public zzds(zzdv r12, LocationResult r22) {
        this.zza = r22;
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0856p
    public final /* synthetic */ void notifyListener(Object r22) {
        ((o) r22).onLocationResult(this.zza);
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0856p
    public final void onNotifyListenerFailed() {
    }
}
