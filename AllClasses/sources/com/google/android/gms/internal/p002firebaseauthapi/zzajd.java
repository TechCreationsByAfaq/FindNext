package com.google.android.gms.internal.p002firebaseauthapi;

import G2.e;
import android.text.TextUtils;
import com.google.android.gms.common.internal.I;
import i3.F;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class zzajd implements zzaez<zzajd> {
    private static final String zza = "zzajd";
    private boolean zzb;
    private String zzc;
    private String zzd;
    private long zze;
    private String zzf;
    private String zzg;
    private String zzh;
    private boolean zzi;
    private String zzj;
    private String zzk;
    private String zzl;
    private String zzm;
    private String zzn;
    private String zzo;
    private List<zzahy> zzp;
    private String zzq;

    public zzajd() {
    }

    public final long zza() {
        return this.zze;
    }

    public final F zzb() {
        if (TextUtils.isEmpty(this.zzj) == true) goto L5;
    L9:
        String r22 = this.zzg;
        String r32 = this.zzk;
        String r42 = this.zzj;
        String r6 = this.zzn;
        String r7 = this.zzl;
        I.f(r22, "Must specify a non-empty providerId");
        if (TextUtils.isEmpty(r32) == false) goto L17;
        if (TextUtils.isEmpty(r42) == false) goto L17;
        throw new IllegalArgumentException("Must specify an idToken or an accessToken.");
    L17:
        return new F(r22, r32, r42, null, r6, r7, null);
    L5:
        if (TextUtils.isEmpty(this.zzk) == false) goto L9;
        return null;
    }

    public final String zzc() {
        return this.zzf;
    }

    public final String zzd() {
        return this.zzm;
    }

    public final String zze() {
        return this.zzc;
    }

    public final String zzf() {
        return this.zzq;
    }

    public final String zzg() {
        return this.zzg;
    }

    public final String zzh() {
        return this.zzh;
    }

    public final String zzi() {
        return this.zzd;
    }

    public final String zzj() {
        return this.zzo;
    }

    public final List<zzahy> zzk() {
        return this.zzp;
    }

    public final boolean zzl() {
        if (TextUtils.isEmpty(this.zzq) == true) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean zzm() {
        return this.zzb;
    }

    public final boolean zzn() {
        return this.zzi;
    }

    public final boolean zzo() {
        if (this.zzb == false) goto L5;
        return true;
    L5:
        if (TextUtils.isEmpty(this.zzm) == false) goto L11;
        return false;
    L11:
        return true;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaez
    public final /* synthetic */ zzaez zza(String r12) {
        return zzb(r12);
    }

    private final zzajd zzb(String r7) {
        JSONObject r02 = new JSONObject(r7);     // Catch: NullPointerException -> L4 Throwable -> L6
        this.zzb = r02.optBoolean("needConfirmation", false);     // Catch: NullPointerException -> L4 Throwable -> L6
        r02.optBoolean("needEmail", false);     // Catch: NullPointerException -> L4 Throwable -> L6
        this.zzc = e.a(r02.optString("idToken", null));     // Catch: NullPointerException -> L4 Throwable -> L6
        this.zzd = e.a(r02.optString("refreshToken", null));     // Catch: NullPointerException -> L4 Throwable -> L6
        this.zze = r02.optLong("expiresIn", 0);     // Catch: NullPointerException -> L4 Throwable -> L6
        e.a(r02.optString("localId", null));     // Catch: NullPointerException -> L4 Throwable -> L6
        this.zzf = e.a(r02.optString("email", null));     // Catch: NullPointerException -> L4 Throwable -> L6
        e.a(r02.optString("displayName", null));     // Catch: NullPointerException -> L4 Throwable -> L6
        e.a(r02.optString("photoUrl", null));     // Catch: NullPointerException -> L4 Throwable -> L6
        this.zzg = e.a(r02.optString("providerId", null));     // Catch: NullPointerException -> L4 Throwable -> L6
        this.zzh = e.a(r02.optString("rawUserInfo", null));     // Catch: NullPointerException -> L4 Throwable -> L6
        this.zzi = r02.optBoolean("isNewUser", false);     // Catch: NullPointerException -> L4 Throwable -> L6
        this.zzj = r02.optString("oauthAccessToken", null);     // Catch: NullPointerException -> L4 Throwable -> L6
        this.zzk = r02.optString("oauthIdToken", null);     // Catch: NullPointerException -> L4 Throwable -> L6
        this.zzm = e.a(r02.optString("errorMessage", null));     // Catch: NullPointerException -> L4 Throwable -> L6
        this.zzn = e.a(r02.optString("pendingToken", null));     // Catch: NullPointerException -> L4 Throwable -> L6
        this.zzo = e.a(r02.optString("tenantId", null));     // Catch: NullPointerException -> L4 Throwable -> L6
        this.zzp = zzahy.zza(r02.optJSONArray("mfaInfo"));     // Catch: NullPointerException -> L4 Throwable -> L6
        this.zzq = e.a(r02.optString("mfaPendingCredential", null));     // Catch: NullPointerException -> L4 Throwable -> L6
        this.zzl = e.a(r02.optString("oauthTokenSecret", null));     // Catch: NullPointerException -> L4 Throwable -> L6
        return this;
    L6:
        e = move-exception;
        throw zzajk.zza(e, zza, r7);
    }
}
