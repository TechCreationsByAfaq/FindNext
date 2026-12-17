package com.google.android.gms.internal.p000authapi;

import android.content.Context;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.p;
import com.google.android.gms.common.api.v;

/* loaded from: classes.dex */
final class zbj extends zbm {
    public zbj(zbl r12, p r22) {
        super(r22);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* bridge */ /* synthetic */ v createFailedResult(Status r12) {
        return r12;
    }

    @Override // com.google.android.gms.internal.p000authapi.zbm
    public final void zba(Context r12, zbt r22) {
        r22.zbf(new zbk(this));
    }
}
