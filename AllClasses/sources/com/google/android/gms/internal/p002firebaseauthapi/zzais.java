package com.google.android.gms.internal.p002firebaseauthapi;

import android.text.TextUtils;
import com.google.android.gms.common.internal.I;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class zzais implements zzaio {
    private final String zza;
    private final String zzb;
    private final String zzc;
    private final String zzd;
    private final String zze;
    private final String zzf;
    private zzagm zzg;
    private final String zzh;

    private zzais(String r12, String r22, String r32, String r42, String r52, String r6, String r7, String r8) {
        I.e(r12);
        this.zza = r12;
        I.e(r22);
        this.zzb = r32;
        this.zzc = r42;
        this.zzd = r52;
        this.zze = r6;
        this.zzf = r7;
        this.zzh = null;
    }

    public static zzais zza(String r9, String r10, String r11, String r12, String r13, String r14, String r15) {
        I.e(r10);
        return new zzais(r9, "phone", r10, r11, r12, r13, r14, null);
    }

    public final String zzb() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafa
    public final String zza() {
        JSONObject r02 = new JSONObject();
        r02.put("idToken", this.zza);
        r02.put("mfaProvider", 1);
        if (this.zzb == null) goto L19;
        JSONObject r12 = new JSONObject();
        r12.put("phoneNumber", this.zzb);
        if (TextUtils.isEmpty(this.zzd) == true) goto L8;
        r12.put("recaptchaToken", this.zzd);
    L8:
        if (TextUtils.isEmpty(this.zze) == true) goto L10;
        r12.put("playIntegrityToken", this.zze);
    L10:
        zzagm r22 = this.zzg;
        if (r22 == null) goto L13;
        r12.put("autoRetrievalInfo", r22.zza());
    L13:
        String r23 = this.zzf;
        if (r23 == null) goto L16;
        zzajk.zza(r12, "captchaResponse", r23);
    L17:
        r02.put("phoneEnrollmentInfo", r12);
        goto L19
    L16:
        zzajk.zza(r12);
    L19:
        if (TextUtils.isEmpty(null) == true) goto L22;
        r02.put("tenantId", null);
    L22:
        return r02.toString();
    }

    public final void zza(zzagm r12) {
        this.zzg = r12;
    }
}
