package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.Provider;
import java.util.Iterator;

/* loaded from: classes.dex */
final class zzzm<JcePrimitiveT> implements zzzn<JcePrimitiveT> {
    private final zzzp<JcePrimitiveT> zza;

    public /* synthetic */ zzzm(zzzp r12, zzzq r22) {
        this(r12);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzzn
    public final JcePrimitiveT zza(String r6) {
        Iterator<Provider> r02 = zzzj.zza(new String[]{"GmsCore_OpenSSL", "AndroidOpenSSL"}).iterator();
        Exception r22 = null;
    L4:
        if (r02.hasNext() == false) goto L12;
        return this.zza.zza(r6, r02.next());
    L8:
        e = move-exception;
        if (r22 != null) goto L4;
        r22 = e;
        goto L4
    L12:
        return this.zza.zza(r6, null);
    }

    private zzzm(zzzp<JcePrimitiveT> r12) {
        this.zza = r12;
    }
}
