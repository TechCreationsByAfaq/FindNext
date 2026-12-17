package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.Provider;
import javax.crypto.Cipher;

/* loaded from: classes.dex */
public final class zzzs implements zzzp<Cipher> {
    public zzzs() {
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzzp
    public final /* synthetic */ Cipher zza(String r12, Provider r22) {
        if (r22 != null) goto L6;
        return Cipher.getInstance(r12);
    L6:
        return Cipher.getInstance(r12, r22);
    }
}
