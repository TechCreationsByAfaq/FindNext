package com.google.android.gms.internal.p002firebaseauthapi;

import android.text.TextUtils;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class zzaht implements zzafa {
    private final String zza;
    private final String zzb;
    private final String zzc;

    private zzaht(String r12, String r22) {
        this.zza = r12;
        this.zzb = "CLIENT_TYPE_ANDROID";
        this.zzc = r22;
    }

    public static zzaht zza(String r12, String r22) {
        return new zzaht(r12, r22);
    }

    public final String zzb() {
        return this.zzb;
    }

    public final String zzc() {
        return this.zzc;
    }

    public final String zzd() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafa
    public final String zza() {
        JSONObject r02 = new JSONObject();
        if (TextUtils.isEmpty(this.zza) == true) goto L6;
        r02.put("tenantId", this.zza);
    L6:
        if (TextUtils.isEmpty(this.zzb) == true) goto L9;
        r02.put("clientType", this.zzb);
    L9:
        if (TextUtils.isEmpty(this.zzc) == true) goto L12;
        r02.put("recaptchaVersion", this.zzc);
    L12:
        return r02.toString();
    }
}
