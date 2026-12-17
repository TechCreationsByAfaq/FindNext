package com.google.android.gms.internal.p002firebaseauthapi;

import i3.r;
import i3.t;
import java.util.Objects;

/* loaded from: classes.dex */
final class zzafi implements zzafm {
    private final /* synthetic */ r zza;

    public zzafi(zzafh r12, r r22) {
        this.zza = r22;
        Objects.requireNonNull(r12);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafm
    public final void zza(t r12, Object... r22) {
        r12.onVerificationCompleted(this.zza);
    }
}
