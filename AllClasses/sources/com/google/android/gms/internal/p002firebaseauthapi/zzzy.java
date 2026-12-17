package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.Provider;
import java.security.Signature;

/* loaded from: classes.dex */
public final class zzzy implements zzzp<Signature> {
    public zzzy() {
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzzp
    public final /* synthetic */ Signature zza(String r12, Provider r22) {
        if (r22 != null) goto L6;
        return Signature.getInstance(r12);
    L6:
        return Signature.getInstance(r12, r22);
    }
}
