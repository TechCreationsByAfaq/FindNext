package com.google.android.gms.internal.p002firebaseauthapi;

import i3.s;
import i3.t;
import java.util.Objects;

/* loaded from: classes.dex */
final class zzafj implements zzafm {
    private final /* synthetic */ String zza;

    public zzafj(zzafh r12, String r22) {
        this.zza = r22;
        Objects.requireNonNull(r12);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafm
    public final void zza(t r22, Object... r32) {
        r22.onCodeSent(this.zza, new s());
    }
}
