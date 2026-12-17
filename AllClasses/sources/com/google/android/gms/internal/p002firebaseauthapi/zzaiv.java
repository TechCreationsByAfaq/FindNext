package com.google.android.gms.internal.p002firebaseauthapi;

import org.json.JSONObject;

/* loaded from: classes.dex */
public final class zzaiv extends zzair {
    private static final String zza = "zzaiv";
    private String zzb;

    public zzaiv() {
    }

    private final zzaiv zzc(String r32) {
        JSONObject r02 = new JSONObject(r32).optJSONObject("phoneSessionInfo");     // Catch: NullPointerException -> L6 Throwable -> L8
        if (r02 == null) goto L10;
        this.zzb = zzac.zza(r02.optString("sessionInfo"));     // Catch: NullPointerException -> L6 Throwable -> L8
    L10:
        return this;
    L8:
        e = move-exception;
        throw zzajk.zza(e, zza, r32);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzair, com.google.android.gms.internal.p002firebaseauthapi.zzaez
    public final /* synthetic */ zzaez zza(String r12) {
        return (zzaiv) zzb(r12);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzair
    public final /* synthetic */ zzair zzb(String r12) {
        return zzc(r12);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzair
    public final String zza() {
        return this.zzb;
    }
}
