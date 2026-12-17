package com.google.android.gms.internal.mlkit_common;

import java.util.HashMap;
import java.util.Map;
import p3.d;
import p3.f;
import q3.InterfaceC1575b;

/* loaded from: classes.dex */
public final class zzbs implements InterfaceC1575b {
    public static final /* synthetic */ int zza = 0;
    private static final d zzb = null;
    private final Map zzc;
    private final Map zzd;
    private final d zze;

    static {
        zzb = zzbr.zza;
    }

    public zzbs() {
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

    public final zzbt zza() {
        return new zzbt(new HashMap(this.zzc), new HashMap(this.zzd), this.zze);
    }

    public final /* bridge */ /* synthetic */ InterfaceC1575b registerEncoder(Class r22, f r32) {
        this.zzd.put(r22, r32);
        this.zzc.remove(r22);
        return this;
    }
}
