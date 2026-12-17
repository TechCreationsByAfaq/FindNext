package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class zzqh {
    private final Map<zzqj, zznx<?, ?>> zza;
    private final Map<zzqk, zznt<?>> zzb;
    private final Map<zzqj, zzph<?, ?>> zzc;
    private final Map<zzqk, zzpd<?>> zzd;

    public zzqh() {
        this.zza = new HashMap();
        this.zzb = new HashMap();
        this.zzc = new HashMap();
        this.zzd = new HashMap();
    }

    public static /* bridge */ /* synthetic */ Map zza(zzqh r02) {
        return r02.zzb;
    }

    public static /* bridge */ /* synthetic */ Map zzb(zzqh r02) {
        return r02.zza;
    }

    public static /* bridge */ /* synthetic */ Map zzc(zzqh r02) {
        return r02.zzd;
    }

    public static /* bridge */ /* synthetic */ Map zzd(zzqh r02) {
        return r02.zzc;
    }

    public final <SerializationT extends zzqf> zzqh zza(zznt<SerializationT> r52) {
        zzqk r02 = new zzqk(r52.zzb(), r52.zza(), null);
        if (this.zzb.containsKey(r02) == false) goto L11;
        zznt<?> r12 = this.zzb.get(r02);
        if (r12.equals(r52) == false) goto L10;
        if (r52.equals(r12) == false) goto L10;
    L12:
        return this;
    L10:
        throw new GeneralSecurityException("Attempt to register non-equal parser for already existing object of type: ".concat(String.valueOf(r02)));
    L11:
        this.zzb.put(r02, r52);
        goto L12
    }

    public zzqh(zzqi r32) {
        this.zza = new HashMap(zzqi.zzb(r32));
        this.zzb = new HashMap(zzqi.zza(r32));
        this.zzc = new HashMap(zzqi.zzd(r32));
        this.zzd = new HashMap(zzqi.zzc(r32));
    }

    public final <KeyT extends zzbi, SerializationT extends zzqf> zzqh zza(zznx<KeyT, SerializationT> r52) {
        zzqj r02 = new zzqj(r52.zza(), r52.zzb(), null);
        if (this.zza.containsKey(r02) == false) goto L11;
        zznx<?, ?> r12 = this.zza.get(r02);
        if (r12.equals(r52) == false) goto L10;
        if (r52.equals(r12) == false) goto L10;
    L12:
        return this;
    L10:
        throw new GeneralSecurityException("Attempt to register non-equal serializer for already existing object of type: ".concat(String.valueOf(r02)));
    L11:
        this.zza.put(r02, r52);
        goto L12
    }

    public final <SerializationT extends zzqf> zzqh zza(zzpd<SerializationT> r52) {
        zzqk r02 = new zzqk(r52.zzb(), r52.zza(), null);
        if (this.zzd.containsKey(r02) == false) goto L11;
        zzpd<?> r12 = this.zzd.get(r02);
        if (r12.equals(r52) == false) goto L10;
        if (r52.equals(r12) == false) goto L10;
    L12:
        return this;
    L10:
        throw new GeneralSecurityException("Attempt to register non-equal parser for already existing object of type: ".concat(String.valueOf(r02)));
    L11:
        this.zzd.put(r02, r52);
        goto L12
    }

    public final <ParametersT extends zzcb, SerializationT extends zzqf> zzqh zza(zzph<ParametersT, SerializationT> r52) {
        zzqj r02 = new zzqj(r52.zza(), r52.zzb(), null);
        if (this.zzc.containsKey(r02) == false) goto L11;
        zzph<?, ?> r12 = this.zzc.get(r02);
        if (r12.equals(r52) == false) goto L10;
        if (r52.equals(r12) == false) goto L10;
    L12:
        return this;
    L10:
        throw new GeneralSecurityException("Attempt to register non-equal serializer for already existing object of type: ".concat(String.valueOf(r02)));
    L11:
        this.zzc.put(r02, r52);
        goto L12
    }

    public final zzqi zza() {
        return new zzqi(this, null);
    }
}
