package com.google.android.gms.internal.auth;

import android.accounts.Account;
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
final class zzag extends AbstractC0845e {
    final /* synthetic */ Account zza;

    public zzag(zzal r12, i r22, p r32, Account r42) {
        this.zza = r42;
        super(r22, r32);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final v createFailedResult(Status r22) {
        return new zzak(r22);
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC0845e
    public final void doExecute(InterfaceC0839b r42) {
        InterfaceC1528f r43 = (InterfaceC1528f) ((zzam) r42).getService();
        zzaf r02 = new zzaf(this);
        Account r12 = this.zza;
        C1526d r44 = (C1526d) r43;
        Parcel r22 = r44.zza();
        zzc.zze(r22, r02);
        zzc.zzd(r22, r12);
        r44.zzc(3, r22);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult, com.google.android.gms.common.api.internal.InterfaceC0846f
    public final /* bridge */ /* synthetic */ void setResult(Object r12) {
        setResult((v) r12);
    }
}
