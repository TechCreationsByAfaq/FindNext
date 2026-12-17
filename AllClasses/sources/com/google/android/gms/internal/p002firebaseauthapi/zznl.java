package com.google.android.gms.internal.p002firebaseauthapi;

import java.lang.Enum;
import java.security.GeneralSecurityException;
import java.util.Map;

/* loaded from: classes.dex */
public final class zznl<E extends Enum<E>, O> {
    private final Map<E, O> zza;
    private final Map<O, E> zzb;

    public /* synthetic */ zznl(Map r12, Map r22, zznn r32) {
        this(r12, r22);
    }

    public static <E extends Enum<E>, O> zznk<E, O> zza() {
        return new zznk(null);
    }

    private zznl(Map<E, O> r12, Map<O, E> r22) {
        this.zza = r12;
        this.zzb = r22;
    }

    public final E zza(O r32) {
        E r02 = this.zzb.get(r32);
        if (r02 == null) goto L6;
        return r02;
    L6:
        throw new GeneralSecurityException("Unable to convert object enum: ".concat(String.valueOf(r32)));
    }

    public final O zza(E r32) {
        O r02 = this.zza.get(r32);
        if (r02 == null) goto L6;
        return r02;
    L6:
        throw new GeneralSecurityException("Unable to convert proto enum: ".concat(String.valueOf(r32)));
    }
}
