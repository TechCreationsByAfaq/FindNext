package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzqf;

/* loaded from: classes.dex */
public abstract class zzpd<SerializationT extends zzqf> {
    private final zzaaj zza;
    private final Class<SerializationT> zzb;

    public /* synthetic */ zzpd(zzaaj r12, Class r22, zzpi r32) {
        this(r12, r22);
    }

    public static <SerializationT extends zzqf> zzpd<SerializationT> zza(zzpf<SerializationT> r12, zzaaj r22, Class<SerializationT> r32) {
        return new zzpg(r22, r32, r12);
    }

    public abstract zzcb zza(SerializationT r12);

    public final Class<SerializationT> zzb() {
        return this.zzb;
    }

    private zzpd(zzaaj r12, Class<SerializationT> r22) {
        this.zza = r12;
        this.zzb = r22;
    }

    public final zzaaj zza() {
        return this.zza;
    }
}
