package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.MessageDigest;
import java.security.Provider;

/* loaded from: classes.dex */
public final class zzzv implements zzzp<MessageDigest> {
    public zzzv() {
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzzp
    public final /* synthetic */ MessageDigest zza(String r12, Provider r22) {
        if (r22 != null) goto L6;
        return MessageDigest.getInstance(r12);
    L6:
        return MessageDigest.getInstance(r12, r22);
    }
}
