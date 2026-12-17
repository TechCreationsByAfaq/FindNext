package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class zzpy {
    private final Map<zzpx, zzps<?, ?>> zza;
    private final Map<Class<?>, zzpz<?, ?>> zzb;

    public /* synthetic */ zzpy(zzpw r12, zzqa r22) {
        this(r12);
    }

    public static /* bridge */ /* synthetic */ Map zza(zzpy r02) {
        return r02.zza;
    }

    public static /* bridge */ /* synthetic */ Map zzb(zzpy r02) {
        return r02.zzb;
    }

    public /* synthetic */ zzpy(zzqa r12) {
        this();
    }

    public final <KeyT extends zzbi, PrimitiveT> zzpy zza(zzps<KeyT, PrimitiveT> r52) {
        if (r52 == null) goto L15;
        zzpx r02 = new zzpx(r52.zza(), r52.zzb(), null);
        if (this.zza.containsKey(r02) == false) goto L12;
        zzps<?, ?> r12 = this.zza.get(r02);
        if (r12.equals(r52) == false) goto L11;
        if (r52.equals(r12) == false) goto L11;
    L13:
        return this;
    L11:
        throw new GeneralSecurityException("Attempt to register non-equal PrimitiveConstructor object for already existing object of type: ".concat(String.valueOf(r02)));
    L12:
        this.zza.put(r02, r52);
        goto L13
    L15:
        throw new NullPointerException("primitive constructor must be non-null");
    }

    private zzpy() {
        this.zza = new HashMap();
        this.zzb = new HashMap();
    }

    private zzpy(zzpw r32) {
        this.zza = new HashMap(zzpw.zzb(r32));
        this.zzb = new HashMap(zzpw.zzc(r32));
    }

    public final <InputPrimitiveT, WrapperPrimitiveT> zzpy zza(zzpz<InputPrimitiveT, WrapperPrimitiveT> r42) {
        if (r42 == null) goto L15;
        Class<WrapperPrimitiveT> r02 = r42.zzb();
        if (this.zzb.containsKey(r02) == false) goto L12;
        zzpz<?, ?> r12 = this.zzb.get(r02);
        if (r12.equals(r42) == false) goto L11;
        if (r42.equals(r12) == false) goto L11;
    L13:
        return this;
    L11:
        throw new GeneralSecurityException("Attempt to register non-equal PrimitiveWrapper object or input class object for already existing object of type".concat(String.valueOf(r02)));
    L12:
        this.zzb.put(r02, r42);
        goto L13
    L15:
        throw new NullPointerException("wrapper must be non-null");
    }

    public final zzpw zza() {
        return new zzpw(this, null);
    }
}
