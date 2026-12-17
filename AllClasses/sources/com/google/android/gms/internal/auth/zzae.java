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
final class zzae extends AbstractC0845e {
    final /* synthetic */ String zza;

    public zzae(zzal r12, i r22, p r32, String r42) {
        this.zza = r42;
        super(r22, r32);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* synthetic */ v createFailedResult(Status r32) {
        return new zzai(r32, null);
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC0845e
    public final void doExecute(InterfaceC0839b r42) {
        InterfaceC1528f r43 = (InterfaceC1528f) ((zzam) r42).getService();
        zzad r02 = new zzad(this);
        String r12 = this.zza;
        C1526d r44 = (C1526d) r43;
        Parcel r22 = r44.zza();
        zzc.zze(r22, r02);
        r22.writeString(r12);
        r44.zzc(2, r22);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult, com.google.android.gms.common.api.internal.InterfaceC0846f
    public final /* bridge */ /* synthetic */ void setResult(Object r12) {
        setResult((v) r12);
    }
}
