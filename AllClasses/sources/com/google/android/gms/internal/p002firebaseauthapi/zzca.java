package com.google.android.gms.internal.p002firebaseauthapi;

import f5.f;
import java.security.GeneralSecurityException;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public final class zzca {
    private static final CopyOnWriteArrayList<zzbx> zza = null;

    static {
        zza = new CopyOnWriteArrayList();
    }

    public static zzbx zza(String r32) {
        Iterator<zzbx> r02 = zza.iterator();
    L4:
        if (r02.hasNext() == false) goto L9;
        zzbx r12 = r02.next();
        if (r12.zzb(r32) == false) goto L4;
        return r12;
    L9:
        throw new GeneralSecurityException(f.r("No KMS client does support: ", r32));
    }
}
