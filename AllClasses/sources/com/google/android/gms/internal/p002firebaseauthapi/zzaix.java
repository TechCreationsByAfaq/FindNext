package com.google.android.gms.internal.p002firebaseauthapi;

import android.util.Log;
import java.text.ParseException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class zzaix extends zzair {
    private static final String zza = "zzaix";
    private String zzb;
    private String zzc;
    private int zzd;
    private String zze;
    private int zzf;
    private long zzg;

    public zzaix() {
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzair, com.google.android.gms.internal.p002firebaseauthapi.zzaez
    public final /* synthetic */ zzaez zza(String r12) {
        return (zzaix) zzb(r12);
    }

    public final int zzb() {
        return this.zzf;
    }

    public final int zzc() {
        return this.zzd;
    }

    public final long zzd() {
        return this.zzg;
    }

    public final String zze() {
        return this.zze;
    }

    public final String zzf() {
        return this.zzc;
    }

    private final zzaix zzc(String r52) {
        JSONObject r02 = new JSONObject(r52).optJSONObject("totpSessionInfo");     // Catch: NullPointerException -> L7 Throwable -> L9
        if (r02 == null) goto L12;
        this.zzc = zzac.zza(r02.optString("sharedSecretKey"));     // Catch: NullPointerException -> L7 Throwable -> L9
        this.zzd = r02.optInt("verificationCodeLength");     // Catch: NullPointerException -> L7 Throwable -> L9
        this.zze = zzac.zza(r02.optString("hashingAlgorithm"));     // Catch: NullPointerException -> L7 Throwable -> L9
        this.zzf = r02.optInt("periodSec");     // Catch: NullPointerException -> L7 Throwable -> L9
        this.zzb = zzac.zza(r02.optString("sessionInfo"));     // Catch: NullPointerException -> L7 Throwable -> L9
        String r03 = r02.optString("finalizeEnrollmentTime");     // Catch: NullPointerException -> L7 Throwable -> L9
        this.zzg = zzaoo.zza(zzaoo.zza(r03));     // Catch: NullPointerException -> L7 Throwable -> L9 ParseException -> L11
    L11:
        Log.e(zza, "Failed to parse timestamp: " + r03);     // Catch: NullPointerException -> L7 Throwable -> L9
    L12:
        return this;
    L9:
        e = move-exception;
        throw zzajk.zza(e, zza, r52);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzair
    public final String zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzair
    public final /* synthetic */ zzair zzb(String r12) {
        return zzc(r12);
    }
}
