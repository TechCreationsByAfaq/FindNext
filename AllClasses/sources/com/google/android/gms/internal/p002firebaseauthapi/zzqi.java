package com.google.android.gms.internal.p002firebaseauthapi;

import f5.f;
import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class zzqi {
    private final Map<zzqj, zznx<?, ?>> zza;
    private final Map<zzqk, zznt<?>> zzb;
    private final Map<zzqj, zzph<?, ?>> zzc;
    private final Map<zzqk, zzpd<?>> zzd;

    public /* synthetic */ zzqi(zzqh r12, zzqm r22) {
        this(r12);
    }

    public static /* bridge */ /* synthetic */ Map zza(zzqi r02) {
        return r02.zzb;
    }

    public static /* bridge */ /* synthetic */ Map zzb(zzqi r02) {
        return r02.zza;
    }

    public static /* bridge */ /* synthetic */ Map zzc(zzqi r02) {
        return r02.zzd;
    }

    public static /* bridge */ /* synthetic */ Map zzd(zzqi r02) {
        return r02.zzc;
    }

    private zzqi(zzqh r32) {
        this.zza = new HashMap(zzqh.zzb(r32));
        this.zzb = new HashMap(zzqh.zza(r32));
        this.zzc = new HashMap(zzqh.zzd(r32));
        this.zzd = new HashMap(zzqh.zzc(r32));
    }

    public final <SerializationT extends zzqf> zzbi zza(SerializationT r52, zzch r6) {
        zzqk r02 = new zzqk(r52.getClass(), r52.zzc(), null);
        if (this.zzb.containsKey(r02) == false) goto L7;
        return this.zzb.get(r02).zza(r52, r6);
    L7:
        throw new GeneralSecurityException(f.s("No Key Parser for requested key type ", String.valueOf(r02), " available"));
    }

    public final <SerializationT extends zzqf> boolean zzb(SerializationT r42) {
        zzqk r02 = new zzqk(r42.getClass(), r42.zzc(), null);
        return this.zzb.containsKey(r02);
    }

    public final <SerializationT extends zzqf> boolean zzc(SerializationT r42) {
        zzqk r02 = new zzqk(r42.getClass(), r42.zzc(), null);
        return this.zzd.containsKey(r02);
    }

    public final <SerializationT extends zzqf> zzcb zza(SerializationT r52) {
        zzqk r02 = new zzqk(r52.getClass(), r52.zzc(), null);
        if (this.zzd.containsKey(r02) == false) goto L7;
        return this.zzd.get(r02).zza(r52);
    L7:
        throw new GeneralSecurityException(f.s("No Parameters Parser for requested key type ", String.valueOf(r02), " available"));
    }

    public final <KeyT extends zzbi, SerializationT extends zzqf> SerializationT zza(KeyT r42, Class<SerializationT> r52, zzch r6) {
        zzqj r02 = new zzqj(r42.getClass(), r52, null);
        if (this.zza.containsKey(r02) == false) goto L7;
        return (SerializationT) this.zza.get(r02).zza(r42, r6);
    L7:
        throw new GeneralSecurityException(f.s("No Key serializer for ", String.valueOf(r02), " available"));
    }

    public final <ParametersT extends zzcb, SerializationT extends zzqf> SerializationT zza(ParametersT r42, Class<SerializationT> r52) {
        zzqj r02 = new zzqj(r42.getClass(), r52, null);
        if (this.zzc.containsKey(r02) == false) goto L7;
        return (SerializationT) this.zzc.get(r02).zza(r42);
    L7:
        throw new GeneralSecurityException(f.s("No Key Format serializer for ", String.valueOf(r02), " available"));
    }
}
