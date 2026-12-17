package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class zzpn<P> {
    private final Map<zzaaj, List<P>> zza;

    public zzpn() {
        this.zza = new HashMap();
    }

    public final zzpn<P> zza(zzaaj r32, P r42) {
        if (r32.zza() == 0) goto L10;
        if (r32.zza() == 5) goto L10;
        throw new GeneralSecurityException("PrefixMap only supports 0 and 5 byte prefixes");
    L10:
        if (this.zza.containsKey(r32) == false) goto L12;
        List<P> r33 = this.zza.get(r32);
    L13:
        r33.add(r42);
        return this;
    L12:
        ArrayList r02 = new ArrayList();
        this.zza.put(r32, r02);
        r33 = r02;
        goto L13
    }

    public final zzpl<P> zza() {
        return new zzpl(this.zza, null);
    }
}
