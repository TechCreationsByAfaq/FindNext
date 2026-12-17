package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Collections;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class zzoj {
    private HashMap<String, String> zza;

    public zzoj() {
        this.zza = new HashMap();
    }

    public final zzok zza() {
        if (this.zza == null) goto L7;
        zzok r02 = new zzok(Collections.unmodifiableMap(this.zza), null);
        this.zza = null;
        return r02;
    L7:
        throw new IllegalStateException("cannot call build() twice");
    }
}
