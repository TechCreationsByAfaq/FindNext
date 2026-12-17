package com.google.android.gms.internal.location;

import com.google.android.gms.common.api.InterfaceC0839b;
import com.google.android.gms.common.api.p;

/* loaded from: classes.dex */
final class zzax extends zzba {
    final /* synthetic */ boolean zza;

    public zzax(zzbb r12, p r22, boolean r32) {
        this.zza = r32;
        super(r22);
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC0845e
    public final /* bridge */ /* synthetic */ void doExecute(InterfaceC0839b r22) {
        zzdz r23 = (zzdz) r22;
        if (this.zza == false) goto L6;
        r23.zzy(zzbb.zza(this));
        return;
    L6:
        r23.zzz(zzbb.zza(this));
    }
}
