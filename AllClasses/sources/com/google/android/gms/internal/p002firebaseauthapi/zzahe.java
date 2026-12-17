package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.common.internal.I;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class zzahe implements zzahb {
    private final String zza;
    private final String zzb;
    private final String zzc;
    private final String zzd;

    private zzahe(String r12, String r22, String r32, String r42, String r52) {
        I.e(r12);
        I.e(r22);
        this.zza = r22;
        this.zzb = r32;
        this.zzc = r42;
        this.zzd = r52;
    }

    public static zzahe zza(String r7, String r8, String r9, String r10) {
        I.e(r8);
        I.e(r10);
        return new zzahe("totp", r7, r8, r9, r10);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafa
    public final String zza() {
        JSONObject r02 = new JSONObject();
        JSONObject r12 = new JSONObject();
        String r22 = this.zzb;
        if (r22 == null) goto L5;
        r12.put("verificationCode", r22);
    L5:
        r02.put("totpVerificationInfo", r12);
        r02.put("mfaPendingCredential", this.zza);
        String r13 = this.zzc;
        if (r13 == null) goto L8;
        r02.put("tenantId", r13);
    L8:
        String r14 = this.zzd;
        if (r14 == null) goto L12;
        r02.put("mfaEnrollmentId", r14);
    L12:
        return r02.toString();
    }
}
