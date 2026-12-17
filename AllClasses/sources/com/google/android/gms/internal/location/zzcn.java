package com.google.android.gms.internal.location;

import Q2.m;
import android.app.PendingIntent;
import com.google.android.gms.common.api.InterfaceC0839b;
import com.google.android.gms.common.api.p;

/* loaded from: classes.dex */
final class zzcn extends zzcq {
    final /* synthetic */ m zza;
    final /* synthetic */ PendingIntent zzb;

    public zzcn(zzcr r12, p r22, m r32, PendingIntent r42) {
        this.zza = r32;
        this.zzb = r42;
        super(r22);
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC0845e
    public final /* bridge */ /* synthetic */ void doExecute(InterfaceC0839b r42) {
        ((zzdz) r42).zzE(this.zza, this.zzb, zzcr.zza(this));
    }
}
