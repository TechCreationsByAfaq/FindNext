package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.KeyFactory;
import java.security.Provider;

/* loaded from: classes.dex */
public final class zzzu implements zzzp<KeyFactory> {
    public zzzu() {
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzzp
    public final /* synthetic */ KeyFactory zza(String r12, Provider r22) {
        if (r22 != null) goto L6;
        return KeyFactory.getInstance(r12);
    L6:
        return KeyFactory.getInstance(r12, r22);
    }
}
