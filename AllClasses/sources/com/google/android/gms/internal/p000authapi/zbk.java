package com.google.android.gms.internal.p000authapi;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.InterfaceC0846f;

/* loaded from: classes.dex */
final class zbk extends zbd {
    private final InterfaceC0846f zba;

    public zbk(InterfaceC0846f r12) {
        this.zba = r12;
    }

    @Override // com.google.android.gms.internal.p000authapi.zbd, com.google.android.gms.internal.p000authapi.zbs
    public final void zbc(Status r22) {
        this.zba.setResult(r22);
    }
}
