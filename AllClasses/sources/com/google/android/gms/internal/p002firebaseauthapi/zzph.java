package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzcb;
import com.google.android.gms.internal.p002firebaseauthapi.zzqf;

/* loaded from: classes.dex */
public abstract class zzph<ParametersT extends zzcb, SerializationT extends zzqf> {
    private final Class<ParametersT> zza;
    private final Class<SerializationT> zzb;

    public /* synthetic */ zzph(Class r12, Class r22, zzpm r32) {
        this(r12, r22);
    }

    public static <ParametersT extends zzcb, SerializationT extends zzqf> zzph<ParametersT, SerializationT> zza(zzpj<ParametersT, SerializationT> r12, Class<ParametersT> r22, Class<SerializationT> r32) {
        return new zzpk(r22, r32, r12);
    }

    public abstract SerializationT zza(ParametersT r12);

    public final Class<SerializationT> zzb() {
        return this.zzb;
    }

    private zzph(Class<ParametersT> r12, Class<SerializationT> r22) {
        this.zza = r12;
        this.zzb = r22;
    }

    public final Class<ParametersT> zza() {
        return this.zza;
    }
}
