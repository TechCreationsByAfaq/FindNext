package com.google.android.gms.internal.p000authapi;

import android.content.Context;
import com.google.android.gms.common.api.InterfaceC0839b;
import com.google.android.gms.common.api.internal.AbstractC0845e;
import com.google.android.gms.common.api.p;
import com.google.android.gms.common.api.v;
import q2.AbstractC1571b;

/* loaded from: classes.dex */
abstract class zbm extends AbstractC0845e {
    public zbm(p r22) {
        super(AbstractC1571b.f14949a, r22);
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC0845e
    public final /* bridge */ /* synthetic */ void doExecute(InterfaceC0839b r22) {
        zbo r23 = (zbo) r22;
        zba(r23.getContext(), (zbt) r23.getService());
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult, com.google.android.gms.common.api.internal.InterfaceC0846f
    public final /* bridge */ /* synthetic */ void setResult(Object r12) {
        setResult((v) r12);
    }

    public abstract void zba(Context r12, zbt r22);
}
