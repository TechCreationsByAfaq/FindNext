package com.google.android.gms.internal.auth;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.v;
import v2.C1823b;

/* loaded from: classes.dex */
final class zzbu implements v {
    private final Status zza;
    private C1823b zzb;

    public zzbu(Status r12) {
        this.zza = r12;
    }

    public final C1823b getResponse() {
        return this.zzb;
    }

    @Override // com.google.android.gms.common.api.v
    public final Status getStatus() {
        return this.zza;
    }

    public zzbu(C1823b r12) {
        this.zzb = r12;
        this.zza = Status.f10158e;
    }
}
