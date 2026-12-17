package com.google.android.gms.internal.location;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.AbstractC0845e;
import com.google.android.gms.common.api.p;
import com.google.android.gms.common.api.v;
import com.google.android.gms.location.ActivityRecognition;

/* loaded from: classes.dex */
abstract class zzae extends AbstractC0845e {
    public zzae(p r22) {
        super(ActivityRecognition.API, r22);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* bridge */ /* synthetic */ v createFailedResult(Status r12) {
        return r12;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult, com.google.android.gms.common.api.internal.InterfaceC0846f
    public final /* bridge */ /* synthetic */ void setResult(Object r12) {
        setResult((v) r12);
    }
}
