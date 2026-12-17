package com.google.android.gms.internal.mlkit_vision_common;

import java.util.HashMap;
import java.util.Map;
import p3.d;
import p3.f;
import q3.InterfaceC1575b;

/* loaded from: classes.dex */
public final class zzal implements InterfaceC1575b {
    public static final /* synthetic */ int zza = 0;
    private static final d zzb = null;
    private final Map zzc;
    private final Map zzd;
    private final d zze;

    static {
        zzb = zzak.zza;
    }

    public zzal() {
        this.zzc = new HashMap();
        this.zzd = new HashMap();
        this.zze = zzb;
    }

    @Override // q3.InterfaceC1575b
    public final /* bridge */ /* synthetic */ InterfaceC1575b registerEncoder(Class r22, d r32) {
        this.zzc.put(r22, r32);
        this.zzd.remove(r22);
        return this;
    }

    public final zzam zza() {
        return new zzam(new HashMap(this.zzc), new HashMap(this.zzd), this.zze);
    }

    public final /* bridge */ /* synthetic */ InterfaceC1575b registerEncoder(Class r22, f r32) {
        this.zzd.put(r22, r32);
        this.zzc.remove(r22);
        return this;
    }
}
