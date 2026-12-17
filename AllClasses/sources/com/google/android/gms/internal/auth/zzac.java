package com.google.android.gms.internal.auth;

import android.os.Parcel;
import com.google.android.gms.common.api.InterfaceC0839b;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.i;
import com.google.android.gms.common.api.internal.AbstractC0845e;
import com.google.android.gms.common.api.p;
import com.google.android.gms.common.api.v;
import p2.C1526d;
import p2.InterfaceC1528f;

/* loaded from: classes.dex */
final class zzac extends AbstractC0845e {
    final /* synthetic */ boolean zza;

    public zzac(zzal r12, i r22, p r32, boolean r42) {
        this.zza = r42;
        super(r22, r32);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final v createFailedResult(Status r22) {
        return new zzaj(r22);
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC0845e
    public final void doExecute(InterfaceC0839b r32) {
        InterfaceC1528f r33 = (InterfaceC1528f) ((zzam) r32).getService();
        boolean r02 = this.zza;
        C1526d r34 = (C1526d) r33;
        Parcel r12 = r34.zza();
        zzc.zzc(r12, r02);
        r34.zzc(1, r12);
        setResult(new zzaj(Status.f10158e));
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult, com.google.android.gms.common.api.internal.InterfaceC0846f
    public final /* bridge */ /* synthetic */ void setResult(Object r12) {
        setResult((v) r12);
    }
}
