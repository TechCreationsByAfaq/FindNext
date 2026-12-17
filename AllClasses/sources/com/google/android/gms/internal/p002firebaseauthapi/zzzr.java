package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.Provider;
import javax.crypto.KeyAgreement;

/* loaded from: classes.dex */
public final class zzzr implements zzzp<KeyAgreement> {
    public zzzr() {
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzzp
    public final /* synthetic */ KeyAgreement zza(String r12, Provider r22) {
        if (r22 != null) goto L6;
        return KeyAgreement.getInstance(r12);
    L6:
        return KeyAgreement.getInstance(r12, r22);
    }
}
