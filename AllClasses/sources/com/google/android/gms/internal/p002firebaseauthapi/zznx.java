package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzbi;
import com.google.android.gms.internal.p002firebaseauthapi.zzqf;

/* loaded from: classes.dex */
public abstract class zznx<KeyT extends zzbi, SerializationT extends zzqf> {
    private final Class<KeyT> zza;
    private final Class<SerializationT> zzb;

    public /* synthetic */ zznx(Class r12, Class r22, zzny r32) {
        this(r12, r22);
    }

    public static <KeyT extends zzbi, SerializationT extends zzqf> zznx<KeyT, SerializationT> zza(zznz<KeyT, SerializationT> r12, Class<KeyT> r22, Class<SerializationT> r32) {
        return new zznw(r22, r32, r12);
    }

    public abstract SerializationT zza(KeyT r12, zzch r22);

    public final Class<SerializationT> zzb() {
        return this.zzb;
    }

    private zznx(Class<KeyT> r12, Class<SerializationT> r22) {
        this.zza = r12;
        this.zzb = r22;
    }

    public final Class<KeyT> zza() {
        return this.zza;
    }
}
