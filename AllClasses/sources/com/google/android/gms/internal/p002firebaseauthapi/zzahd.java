package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.common.internal.I;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class zzahd implements zzagz {
    private String zza;
    private final String zzb;
    private final String zzc;
    private final String zzd;
    private final String zze;

    private zzahd(String r12, String r22, String r32, String r42, String r52, String r6) {
        I.e(r12);
        I.e(r22);
        this.zza = r22;
        this.zzc = r32;
        this.zzd = r42;
        this.zzb = r52;
        this.zze = r6;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzagz
    public final /* synthetic */ zzagz zza(String r12) {
        this.zza = r12;
        return this;
    }

    public static zzahd zza(String r8, String r9, String r10, String r11, String r12) {
        I.e(r10);
        I.e(r9);
        return new zzahd("phone", r8, r9, r10, r11, r12);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafa
    public final String zza() {
        JSONObject r02 = new JSONObject();
        r02.put("idToken", this.zza);
        r02.put("mfaProvider", 1);
        String r12 = this.zzb;
        if (r12 == null) goto L5;
        r02.put("displayName", r12);
    L5:
        JSONObject r13 = new JSONObject();
        String r22 = this.zzc;
        if (r22 == null) goto L8;
        r13.put("sessionInfo", r22);
    L8:
        String r23 = this.zzd;
        if (r23 == null) goto L11;
        r13.put("code", r23);
    L11:
        r02.put("phoneVerificationInfo", r13);
        String r14 = this.zze;
        if (r14 == null) goto L15;
        r02.put("tenantId", r14);
    L15:
        return r02.toString();
    }
}
