package com.google.android.gms.internal.p000authapi;

import com.google.android.gms.auth.api.credentials.Credential;
import com.google.android.gms.common.api.Status;

/* loaded from: classes.dex */
final class zbf extends zbd {
    final /* synthetic */ zbg zba;

    public zbf(zbg r12) {
        this.zba = r12;
    }

    @Override // com.google.android.gms.internal.p000authapi.zbd, com.google.android.gms.internal.p000authapi.zbs
    public final void zbb(Status r32, Credential r42) {
        this.zba.setResult(new zbe(r32, r42));
    }

    @Override // com.google.android.gms.internal.p000authapi.zbd, com.google.android.gms.internal.p000authapi.zbs
    public final void zbc(Status r42) {
        this.zba.setResult(new zbe(r42, null));
    }
}
