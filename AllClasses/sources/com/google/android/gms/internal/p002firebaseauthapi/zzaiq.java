package com.google.android.gms.internal.p002firebaseauthapi;

import android.text.TextUtils;
import com.google.android.gms.common.internal.I;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class zzaiq implements zzafa {
    private final String zza;
    private final String zzb;
    private final String zzc;
    private final String zzd;
    private final String zze;
    private final String zzf;
    private final String zzg;
    private final String zzh;
    private zzagm zzi;

    private zzaiq(String r12, String r22, String r32, String r42, String r52, String r6, String r7, String r8) {
        I.e(r12);
        this.zza = r12;
        I.e(r22);
        this.zzb = r22;
        I.e(r32);
        this.zzc = r32;
        this.zze = r42;
        this.zzd = r52;
        this.zzf = r6;
        this.zzg = r7;
        this.zzh = r8;
    }

    public static zzaiq zza(String r10, String r11, String r12, String r13, String r14, String r15, String r16) {
        I.e(r12);
        return new zzaiq("phone", r10, r11, r12, r13, r14, r15, r16);
    }

    public final String zzb() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafa
    public final String zza() {
        JSONObject r02 = new JSONObject();
        r02.put("mfaPendingCredential", this.zzb);
        r02.put("mfaEnrollmentId", this.zzc);
        this.zza.getClass();
        r02.put("mfaProvider", 1);
        if (this.zze == null) goto L19;
        JSONObject r12 = new JSONObject();
        r12.put("phoneNumber", this.zze);
        if (TextUtils.isEmpty(this.zzf) == true) goto L8;
        r12.put("recaptchaToken", this.zzf);
    L8:
        if (TextUtils.isEmpty(this.zzg) == true) goto L10;
        r12.put("playIntegrityToken", this.zzg);
    L10:
        String r22 = this.zzh;
        if (r22 == null) goto L13;
        zzajk.zza(r12, "captchaResponse", r22);
    L14:
        zzagm r23 = this.zzi;
        if (r23 == null) goto L17;
        r12.put("autoRetrievalInfo", r23.zza());
    L17:
        r02.put("phoneSignInInfo", r12);
        goto L19
    L13:
        zzajk.zza(r12);
    L19:
        return r02.toString();
    }

    public final void zza(zzagm r12) {
        this.zzi = r12;
    }
}
