package com.google.android.recaptcha.internal;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class zzmo {
    static final zzmo zza = null;
    public static final /* synthetic */ int zzb = 0;
    private static volatile boolean zzc = false;
    private final Map zzd;

    static {
        zza = new zzmo(true);
    }

    public zzmo() {
        this.zzd = new HashMap();
    }

    public final zznc zza(zzoi r22, int r32) {
        zzmn r02 = new zzmn(r22, r32);
        return (zznc) this.zzd.get(r02);
    }

    public zzmo(boolean r12) {
        this.zzd = Collections.emptyMap();
    }
}
