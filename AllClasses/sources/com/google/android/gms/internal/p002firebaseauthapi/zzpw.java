package com.google.android.gms.internal.p002firebaseauthapi;

import f5.f;
import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class zzpw {
    private final Map<zzpx, zzps<?, ?>> zza;
    private final Map<Class<?>, zzpz<?, ?>> zzb;

    public /* synthetic */ zzpw(zzpy r12, zzqa r22) {
        this(r12);
    }

    public static zzpy zza() {
        return new zzpy(null);
    }

    public static /* bridge */ /* synthetic */ Map zzb(zzpw r02) {
        return r02.zza;
    }

    public static /* bridge */ /* synthetic */ Map zzc(zzpw r02) {
        return r02.zzb;
    }

    private zzpw(zzpy r32) {
        this.zza = new HashMap(zzpy.zza(r32));
        this.zzb = new HashMap(zzpy.zzb(r32));
    }

    public static zzpy zza(zzpw r22) {
        return new zzpy(r22, null);
    }

    public static /* synthetic */ Object zza(zzpw r02, zzpz r12, zzoa r22) {
        return r02.zza(r22.zzb(), r12.zza());
    }

    public final <KeyT extends zzbi, PrimitiveT> PrimitiveT zza(KeyT r42, Class<PrimitiveT> r52) {
        zzpx r02 = new zzpx(r42.getClass(), r52, null);
        if (this.zza.containsKey(r02) == false) goto L7;
        return (PrimitiveT) this.zza.get(r02).zza(r42);
    L7:
        throw new GeneralSecurityException(f.s("No PrimitiveConstructor for ", String.valueOf(r02), " available, see https://developers.google.com/tink/faq/registration_errors"));
    }

    public final <WrappedPrimitiveT> WrappedPrimitiveT zza(zzob r22, zzok r32, Class<WrappedPrimitiveT> r42) {
        if (this.zzb.containsKey(r42) == false) goto L7;
        final zzpz<?, ?> r43 = this.zzb.get(r42);
        return (WrappedPrimitiveT) r43.zza(r22, r32, new zzpv(this, r43));
    L7:
        throw new GeneralSecurityException("No wrapper found for ".concat(String.valueOf(r42)));
    }
}
