package com.google.android.gms.internal.location;

import Q2.t;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.AbstractC0845e;
import com.google.android.gms.common.api.p;
import com.google.android.gms.common.api.v;

/* loaded from: classes.dex */
abstract class zzcy extends AbstractC0845e {
    public zzcy(p r22) {
        super(zzbi.zzb, r22);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* synthetic */ v createFailedResult(Status r32) {
        return new t(r32, null);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult, com.google.android.gms.common.api.internal.InterfaceC0846f
    public final /* bridge */ /* synthetic */ void setResult(Object r12) {
        setResult((v) r12);
    }
}
