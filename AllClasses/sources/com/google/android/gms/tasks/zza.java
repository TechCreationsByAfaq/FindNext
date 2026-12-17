package com.google.android.gms.tasks;

/* loaded from: classes.dex */
final class zza implements OnSuccessListener {
    final /* synthetic */ OnTokenCanceledListener zza;

    public zza(zzb r12, OnTokenCanceledListener r22) {
        this.zza = r22;
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final /* bridge */ /* synthetic */ void onSuccess(Object r12) {
        Void r13 = (Void) r12;
        this.zza.onCanceled();
    }
}
