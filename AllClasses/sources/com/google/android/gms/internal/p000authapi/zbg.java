package com.google.android.gms.internal.p000authapi;

import android.content.Context;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.p;
import com.google.android.gms.common.api.v;
import s2.C1681a;

/* loaded from: classes.dex */
final class zbg extends zbm {
    final /* synthetic */ C1681a zba;

    public zbg(zbl r12, p r22, C1681a r32) {
        this.zba = r32;
        super(r22);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* synthetic */ v createFailedResult(Status r32) {
        return new zbe(r32, null);
    }

    @Override // com.google.android.gms.internal.p000authapi.zbm
    public final void zba(Context r22, zbt r32) {
        r32.zbd(new zbf(this), this.zba);
    }
}
