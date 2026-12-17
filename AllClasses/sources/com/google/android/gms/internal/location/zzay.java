package com.google.android.gms.internal.location;

import android.location.Location;
import com.google.android.gms.common.api.InterfaceC0839b;
import com.google.android.gms.common.api.p;

/* loaded from: classes.dex */
final class zzay extends zzba {
    final /* synthetic */ Location zza;

    public zzay(zzbb r12, p r22, Location r32) {
        this.zza = r32;
        super(r22);
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC0845e
    public final /* bridge */ /* synthetic */ void doExecute(InterfaceC0839b r32) {
        ((zzdz) r32).zzA(this.zza, zzbb.zza(this));
    }
}
