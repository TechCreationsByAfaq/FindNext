package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzalf;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class zzaku {
    static final zzaku zza = null;
    private static volatile boolean zzb = false;
    private final Map<zzakt, zzalf.zzf<?, ?>> zzc;

    static {
        zza = new zzaku(true);
    }

    public zzaku() {
        this.zzc = new HashMap();
    }

    public static zzaku zza() {
        return zza;
    }

    public final <ContainingType extends zzamm> zzalf.zzf<ContainingType, ?> zza(ContainingType r32, int r42) {
        return (zzalf.zzf) this.zzc.get(new zzakt(r32, r42));
    }

    private zzaku(boolean r12) {
        this.zzc = Collections.emptyMap();
    }
}
