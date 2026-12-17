package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.common.api.Status;
import i3.t;
import java.util.Objects;

/* loaded from: classes.dex */
final class zzafk implements zzafm {
    private final /* synthetic */ Status zza;

    public zzafk(zzafh r12, Status r22) {
        this.zza = r22;
        Objects.requireNonNull(r12);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafm
    public final void zza(t r12, Object... r22) {
        r12.onVerificationFailed(zzaen.zza(this.zza));
    }
}
