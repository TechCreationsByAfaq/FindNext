package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.common.internal.I;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class zzahc implements zzahb {
    private final String zza;
    private final String zzb;
    private final String zzc;
    private final String zzd;

    private zzahc(String r12, String r22, String r32, String r42, String r52) {
        I.e(r12);
        I.e(r22);
        this.zza = r22;
        this.zzb = r32;
        this.zzc = r42;
        this.zzd = r52;
    }

    public static zzahc zza(String r7, String r8, String r9, String r10) {
        I.e(r9);
        I.e(r8);
        return new zzahc("phone", r7, r8, r9, r10);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafa
    public final String zza() {
        JSONObject r02 = new JSONObject();
        r02.put("mfaProvider", 1);
        JSONObject r12 = new JSONObject();
        String r22 = this.zzb;
        if (r22 == null) goto L5;
        r12.put("sessionInfo", r22);
    L5:
        String r23 = this.zzc;
        if (r23 == null) goto L8;
        r12.put("code", r23);
    L8:
        r02.put("phoneVerificationInfo", r12);
        r02.put("mfaPendingCredential", this.zza);
        String r13 = this.zzd;
        if (r13 == null) goto L12;
        r02.put("tenantId", r13);
    L12:
        return r02.toString();
    }
}
