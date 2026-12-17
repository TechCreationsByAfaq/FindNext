package com.google.android.gms.internal.p002firebaseauthapi;

import G2.e;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class zzajf implements zzaez<zzajf> {
    private static final String zza = "zzajf";
    private String zzb;
    private String zzc;
    private long zzd;
    private boolean zze;

    public zzajf() {
    }

    private final zzajf zzb(String r52) {
        JSONObject r02 = new JSONObject(r52);     // Catch: NullPointerException -> L4 Throwable -> L6
        this.zzb = e.a(r02.optString("idToken", null));     // Catch: NullPointerException -> L4 Throwable -> L6
        this.zzc = e.a(r02.optString("refreshToken", null));     // Catch: NullPointerException -> L4 Throwable -> L6
        this.zzd = r02.optLong("expiresIn", 0);     // Catch: NullPointerException -> L4 Throwable -> L6
        this.zze = r02.optBoolean("isNewUser", false);     // Catch: NullPointerException -> L4 Throwable -> L6
        return this;
    L6:
        e = move-exception;
        throw zzajk.zza(e, zza, r52);
    }

    public final long zza() {
        return this.zzd;
    }

    public final String zzc() {
        return this.zzc;
    }

    public final boolean zzd() {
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
