package com.google.android.gms.internal.p000authapi;

import android.content.Context;
import com.google.android.gms.auth.api.credentials.Credential;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.p;
import com.google.android.gms.common.api.v;

/* loaded from: classes.dex */
final class zbh extends zbm {
    final /* synthetic */ Credential zba;

    public zbh(zbl r12, p r22, Credential r32) {
        this.zba = r32;
        super(r22);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* bridge */ /* synthetic */ v createFailedResult(Status r12) {
        return r12;
    }

    @Override // com.google.android.gms.internal.p000authapi.zbm
    public final void zba(Context r32, zbt r42) {
        r42.zbe(new zbk(this), new zbu(this.zba));
    }
}
