package com.google.android.gms.internal.auth;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.v;

/* loaded from: classes.dex */
final class zzaj implements v {
    private final Status zza;

    public zzaj(Status r12) {
        this.zza = r12;
    }

    @Override // com.google.android.gms.common.api.v
    public final Status getStatus() {
        return this.zza;
    }
}
