package com.google.android.gms.internal.p002firebaseauthapi;

import i3.t;
import java.util.Objects;

/* loaded from: classes.dex */
final class zzafl implements zzafm {
    private final /* synthetic */ String zza;

    public zzafl(zzafh r12, String r22) {
        this.zza = r22;
        Objects.requireNonNull(r12);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafm
    public final void zza(t r12, Object... r22) {
        r12.onCodeAutoRetrievalTimeOut(this.zza);
    }
}
