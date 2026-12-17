package com.google.android.gms.internal.p002firebaseauthapi;

import G2.e;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class zzahr implements zzaez<zzahr> {
    private static final String zza = "zzahr";
    private String zzb;

    public zzahr() {
    }

    private final zzahr zzb(String r32) {
        this.zzb = e.a(new JSONObject(r32).optString("producerProjectNumber"));     // Catch: NullPointerException -> L4 Throwable -> L6
        return this;
    L6:
        e = move-exception;
        throw zzajk.zza(e, zza, r32);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaez
    public final /* synthetic */ zzaez zza(String r12) {
        return zzb(r12);
    }

    public zzahr(String r12) {
        this.zzb = r12;
    }

    public final String zza() {
        return this.zzb;
    }
}
