package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
final class zzit implements zziw {
    private final AtomicBoolean zza;

    public zzit(boolean r22) {
        this.zza = new AtomicBoolean(false);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zziw
    public final boolean zza() {
        return this.zza.get();
    }
}
