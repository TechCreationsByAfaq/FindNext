package com.google.android.gms.internal.location;

import Q2.o;
import com.google.android.gms.common.api.internal.InterfaceC0856p;
import com.google.android.gms.location.LocationAvailability;

/* loaded from: classes.dex */
final class zzdt implements InterfaceC0856p {
    final /* synthetic */ LocationAvailability zza;

    public zzdt(zzdv r12, LocationAvailability r22) {
        this.zza = r22;
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0856p
    public final /* synthetic */ void notifyListener(Object r22) {
        ((o) r22).onLocationAvailability(this.zza);
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0856p
    public final void onNotifyListenerFailed() {
    }
}
