package com.google.android.recaptcha.internal;

import B5.a;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.f;

/* loaded from: classes.dex */
public final class zzav {
    public static final /* synthetic */ int zza = 0;
    private static zzav zzb;
    private static final Map zzc = null;
    private static final a zzd = null;
    private final Map zze;

    static {
        zzc = new LinkedHashMap();
        zzd = zzat.zza;
    }

    public /* synthetic */ zzav(Map r12, f r22) {
        this.zze = r12;
    }

    public static final /* synthetic */ zzav zza() {
        return zzb;
    }

    public static final /* synthetic */ Map zzc() {
        return zzc;
    }

    public static final /* synthetic */ a zzd() {
        return zzd;
    }

    public static final /* synthetic */ void zze(zzav r02) {
        zzb = r02;
    }

    public final Object zzb(int r22) {
        return this.zze.get(Integer.valueOf(r22));
    }
}
