package com.google.android.gms.internal.p002firebaseauthapi;

import G2.e;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class zzaii implements zzaez<zzaii> {
    private static final String zza = "zzaii";
    private String zzb;

    public zzaii() {
    }

    private final zzaii zzb(String r42) {
        this.zzb = e.a(new JSONObject(r42).optString("sessionInfo", null));     // Catch: NullPointerException -> L4 Throwable -> L6
        return this;
    L6:
        e = move-exception;
        throw zzajk.zza(e, zza, r42);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaez
    public final /* synthetic */ zzaez zza(String r12) {
        return zzb(r12);
    }

    public final String zza() {
        return this.zzb;
    }
}
