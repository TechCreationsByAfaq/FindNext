package com.google.android.gms.internal.auth;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.v;
import com.google.android.gms.common.internal.I;

/* loaded from: classes.dex */
public final class zzbv implements v {
    private final Status zza;
    private final String zzb;

    public zzbv(Status r12) {
        I.g(r12);
        this.zza = r12;
        this.zzb = "";
    }

    public final String getSpatulaHeader() {
        return this.zzb;
    }

    @Override // com.google.android.gms.common.api.v
    public final Status getStatus() {
        return this.zza;
    }

    public zzbv(String r12) {
        I.g(r12);
        this.zzb = r12;
        this.zza = Status.f10158e;
    }
}
