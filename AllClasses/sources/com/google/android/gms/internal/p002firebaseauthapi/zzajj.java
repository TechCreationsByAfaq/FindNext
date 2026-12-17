package com.google.android.gms.internal.p002firebaseauthapi;

import G2.e;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class zzajj implements zzaez<zzajj> {
    private static final String zza = "zzajj";
    private String zzb;
    private String zzc;
    private long zzd;
    private boolean zze;
    private String zzf;
    private String zzg;

    public zzajj() {
    }

    private final zzajj zzb(String r6) {
        JSONObject r02 = new JSONObject(r6);     // Catch: NullPointerException -> L4 Throwable -> L6
        this.zzb = e.a(r02.optString("idToken", null));     // Catch: NullPointerException -> L4 Throwable -> L6
        this.zzc = e.a(r02.optString("refreshToken", null));     // Catch: NullPointerException -> L4 Throwable -> L6
        this.zzd = r02.optLong("expiresIn", 0);     // Catch: NullPointerException -> L4 Throwable -> L6
        e.a(r02.optString("localId", null));     // Catch: NullPointerException -> L4 Throwable -> L6
        this.zze = r02.optBoolean("isNewUser", false);     // Catch: NullPointerException -> L4 Throwable -> L6
        this.zzf = e.a(r02.optString("temporaryProof", null));     // Catch: NullPointerException -> L4 Throwable -> L6
        this.zzg = e.a(r02.optString("phoneNumber", null));     // Catch: NullPointerException -> L4 Throwable -> L6
        return this;
    L6:
        e = move-exception;
        throw zzajk.zza(e, zza, r6);
    }

    public final long zza() {
        return this.zzd;
    }

    public final String zzc() {
        return this.zzg;
    }

    public final String zzd() {
        return this.zzc;
    }

    public final String zze() {
        return this.zzf;
    }

    public final boolean zzf() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaez
    public final /* synthetic */ zzaez zza(String r12) {
        return zzb(r12);
    }

    public final String zzb() {
        return this.zzb;
    }
}
