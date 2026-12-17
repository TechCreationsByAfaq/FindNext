package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.Provider;
import javax.crypto.Mac;

/* loaded from: classes.dex */
public final class zzzw implements zzzp<Mac> {
    public zzzw() {
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzzp
    public final /* synthetic */ Mac zza(String r12, Provider r22) {
        if (r22 != null) goto L6;
        return Mac.getInstance(r12);
    L6:
        return Mac.getInstance(r12, r22);
    }
}
