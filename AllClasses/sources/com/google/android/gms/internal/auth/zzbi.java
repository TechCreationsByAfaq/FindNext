package com.google.android.gms.internal.auth;

import android.content.Context;
import com.google.android.gms.common.api.InterfaceC0839b;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.AbstractC0845e;
import com.google.android.gms.common.api.p;
import com.google.android.gms.common.api.v;
import q2.AbstractC1572c;

/* loaded from: classes.dex */
abstract class zzbi extends AbstractC0845e {
    public zzbi(p r22) {
        super(AbstractC1572c.f14951a, r22);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* synthetic */ v createFailedResult(Status r22) {
        return new zzbu(r22);
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC0845e
    public final /* bridge */ /* synthetic */ void doExecute(InterfaceC0839b r22) {
        zzbe r23 = (zzbe) r22;
        zza(r23.getContext(), (zzbh) r23.getService());
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult, com.google.android.gms.common.api.internal.InterfaceC0846f
    public final /* bridge */ /* synthetic */ void setResult(Object r12) {
        setResult((v) r12);
    }

    public abstract void zza(Context r12, zzbh r22);
}
