package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzqf;

/* loaded from: classes.dex */
public abstract class zznt<SerializationT extends zzqf> {
    private final zzaaj zza;
    private final Class<SerializationT> zzb;

    public /* synthetic */ zznt(zzaaj r12, Class r22, zznu r32) {
        this(r12, r22);
    }

    public static <SerializationT extends zzqf> zznt<SerializationT> zza(zznv<SerializationT> r12, zzaaj r22, Class<SerializationT> r32) {
        return new zzns(r22, r32, r12);
    }

    public abstract zzbi zza(SerializationT r12, zzch r22);

    public final Class<SerializationT> zzb() {
        return this.zzb;
    }

    private zznt(zzaaj r12, Class<SerializationT> r22) {
        this.zza = r12;
        this.zzb = r22;
    }

    public final zzaaj zza() {
        return this.zza;
    }
}
