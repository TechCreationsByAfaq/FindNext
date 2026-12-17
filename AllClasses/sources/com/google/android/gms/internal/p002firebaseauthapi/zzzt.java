package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.KeyPairGenerator;
import java.security.Provider;

/* loaded from: classes.dex */
public final class zzzt implements zzzp<KeyPairGenerator> {
    public zzzt() {
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzzp
    public final /* synthetic */ KeyPairGenerator zza(String r12, Provider r22) {
        if (r22 != null) goto L6;
        return KeyPairGenerator.getInstance(r12);
    L6:
        return KeyPairGenerator.getInstance(r12, r22);
    }
}
