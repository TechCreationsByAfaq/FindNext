package com.google.android.gms.internal.p002firebaseauthapi;

import G2.e;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class zzaik implements zzaez<zzaik> {
    private static final String zza = "zzaik";
    private String zzb;
    private zzaia zzc;
    private String zzd;
    private String zze;
    private long zzf;

    public zzaik() {
    }

    private final zzaik zzb(String r52) {
        JSONObject r02 = new JSONObject(r52);     // Catch: NullPointerException -> L4 Throwable -> L6
        this.zzb = e.a(r02.optString("email"));     // Catch: NullPointerException -> L4 Throwable -> L6
        e.a(r02.optString("passwordHash"));     // Catch: NullPointerException -> L4 Throwable -> L6
        r02.optBoolean("emailVerified", false);     // Catch: NullPointerException -> L4 Throwable -> L6
        e.a(r02.optString("displayName"));     // Catch: NullPointerException -> L4 Throwable -> L6
        e.a(r02.optString("photoUrl"));     // Catch: NullPointerException -> L4 Throwable -> L6
        this.zzc = zzaia.zza(r02.optJSONArray("providerUserInfo"));     // Catch: NullPointerException -> L4 Throwable -> L6
        this.zzd = e.a(r02.optString("idToken"));     // Catch: NullPointerException -> L4 Throwable -> L6
        this.zze = e.a(r02.optString("refreshToken"));     // Catch: NullPointerException -> L4 Throwable -> L6
        this.zzf = r02.optLong("expiresIn", 0);     // Catch: NullPointerException -> L4 Throwable -> L6
        return this;
    L6:
        e = move-exception;
        throw zzajk.zza(e, zza, r52);
    }

    public final long zza() {
        return this.zzf;
    }

    public final String zzc() {
        return this.zzd;
    }

    public final String zzd() {
        return this.zze;
    }

    public final List<zzaib> zze() {
        zzaia r02 = this.zzc;
        if (r02 != null) goto L5;
        return null;
    L5:
        return r02.zza();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaez
    public final /* synthetic */ zzaez zza(String r12) {
        return zzb(r12);
    }

    public final String zzb() {
        return this.zzb;
    }
}
