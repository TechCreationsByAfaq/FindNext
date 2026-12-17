package com.google.android.gms.internal.p002firebaseauthapi;

import G2.e;
import android.text.TextUtils;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class zzajh implements zzaez<zzajh> {
    private static final String zza = "zzajh";
    private String zzb;
    private String zzc;
    private long zzd;
    private List<zzahy> zze;
    private String zzf;

    public zzajh() {
    }

    private final zzajh zzb(String r6) {
        JSONObject r02 = new JSONObject(r6);     // Catch: NullPointerException -> L4 Throwable -> L6
        e.a(r02.optString("localId", null));     // Catch: NullPointerException -> L4 Throwable -> L6
        e.a(r02.optString("email", null));     // Catch: NullPointerException -> L4 Throwable -> L6
        e.a(r02.optString("displayName", null));     // Catch: NullPointerException -> L4 Throwable -> L6
        this.zzb = e.a(r02.optString("idToken", null));     // Catch: NullPointerException -> L4 Throwable -> L6
        e.a(r02.optString("photoUrl", null));     // Catch: NullPointerException -> L4 Throwable -> L6
        this.zzc = e.a(r02.optString("refreshToken", null));     // Catch: NullPointerException -> L4 Throwable -> L6
        this.zzd = r02.optLong("expiresIn", 0);     // Catch: NullPointerException -> L4 Throwable -> L6
        this.zze = zzahy.zza(r02.optJSONArray("mfaInfo"));     // Catch: NullPointerException -> L4 Throwable -> L6
        this.zzf = r02.optString("mfaPendingCredential", null);     // Catch: NullPointerException -> L4 Throwable -> L6
        return this;
    L6:
        e = move-exception;
        throw zzajk.zza(e, zza, r6);
    }

    public final long zza() {
        return this.zzd;
    }

    public final String zzc() {
        return this.zzf;
    }

    public final String zzd() {
        return this.zzc;
    }

    public final List<zzahy> zze() {
        return this.zze;
    }

    public final boolean zzf() {
        if (TextUtils.isEmpty(this.zzf) == true) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaez
    public final /* synthetic */ zzaez zza(String r12) {
        return zzb(r12);
    }

    public final String zzb() {
        return this.zzb;
    }
}
