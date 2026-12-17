package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.security.Provider;
import java.util.Iterator;

/* loaded from: classes.dex */
final class zzzo<JcePrimitiveT> implements zzzn<JcePrimitiveT> {
    private final zzzp<JcePrimitiveT> zza;

    public /* synthetic */ zzzo(zzzp r12, zzzq r22) {
        this(r12);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzzn
    public final JcePrimitiveT zza(String r52) {
        Iterator<Provider> r02 = zzzj.zza(new String[]{"GmsCore_OpenSSL", "AndroidOpenSSL", "Conscrypt"}).iterator();
        Exception r12 = null;
    L4:
        if (r02.hasNext() == false) goto L12;
        Provider r22 = r02.next();
        return this.zza.zza(r52, r22);
    L8:
        e = move-exception;
        if (r12 != null) goto L4;
        r12 = e;
        goto L4
    L12:
        throw new GeneralSecurityException("No good Provider found.", r12);
    }

    private zzzo(zzzp<JcePrimitiveT> r12) {
        this.zza = r12;
    }
}
