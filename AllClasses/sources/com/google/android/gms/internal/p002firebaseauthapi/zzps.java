package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzbi;

/* loaded from: classes.dex */
public abstract class zzps<KeyT extends zzbi, PrimitiveT> {
    private final Class<KeyT> zza;
    private final Class<PrimitiveT> zzb;

    public /* synthetic */ zzps(Class r12, Class r22, zzpt r32) {
        this(r12, r22);
    }

    public static <KeyT extends zzbi, PrimitiveT> zzps<KeyT, PrimitiveT> zza(zzpu<KeyT, PrimitiveT> r12, Class<KeyT> r22, Class<PrimitiveT> r32) {
        return new zzpr(r22, r32, r12);
    }

    public abstract PrimitiveT zza(KeyT r12);

    public final Class<PrimitiveT> zzb() {
        return this.zzb;
    }

    private zzps(Class<KeyT> r12, Class<PrimitiveT> r22) {
        this.zza = r12;
        this.zzb = r22;
    }

    public final Class<KeyT> zza() {
        return this.zza;
    }
}
