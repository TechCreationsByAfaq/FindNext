package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.common.internal.I;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class zzaji implements zzafa {
    private final String zza;
    private final String zzb;
    private final String zzc;

    public zzaji(String r12, String r22, String r32) {
        I.e(r12);
        this.zza = r12;
        I.e(r22);
        this.zzb = r22;
        this.zzc = r32;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafa
    public final String zza() {
        JSONObject r02 = new JSONObject();
        r02.put("idToken", this.zza);
        r02.put("mfaEnrollmentId", this.zzb);
        String r12 = this.zzc;
        if (r12 == null) goto L6;
        r02.put("tenantId", r12);
    L6:
        return r02.toString();
    }
}
