package com.google.android.gms.internal.p002firebaseauthapi;

import f5.f;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public final class zzci {
    static {
        Logger.getLogger(zzci.class.getName());
        new ConcurrentHashMap();
        HashSet r02 = new HashSet();
        r02.add(zzba.class);
        r02.add(zzbe.class);
        r02.add(zzck.class);
        r02.add(zzbg.class);
        r02.add(zzbd.class);
        r02.add(zzcc.class);
        r02.add(zzsq.class);
        r02.add(zzcg.class);
        r02.add(zzcf.class);
        Collections.unmodifiableSet(r02);
    }

    private zzci() {
    }

    @Deprecated
    public static zzwx zza(String r22, zzajv r32) {
        zzbh<?> r02 = zznq.zza().zza(r22);
        if ((r02 instanceof zzcd) == false) goto L7;
        return ((zzcd) r02).zzc(r32);
    L7:
        throw new GeneralSecurityException(f.s("manager for key type ", r22, " is not a PrivateKeyManager"));
    }
}
