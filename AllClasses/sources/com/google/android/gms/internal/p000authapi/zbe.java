package com.google.android.gms.internal.p000authapi;

import com.google.android.gms.auth.api.credentials.Credential;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.v;

/* loaded from: classes.dex */
public final class zbe implements v {
    private final Status zba;
    private final Credential zbb;

    public zbe(Status r12, Credential r22) {
        this.zba = r12;
        this.zbb = r22;
    }

    public final Credential getCredential() {
        return this.zbb;
    }

    @Override // com.google.android.gms.common.api.v
    public final Status getStatus() {
        return this.zba;
    }
}
