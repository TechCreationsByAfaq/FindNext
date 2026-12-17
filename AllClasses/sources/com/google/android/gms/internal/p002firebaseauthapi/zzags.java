package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.common.internal.I;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class zzags implements zzafa {
    private String zza;
    private String zzb;
    private final String zzc;

    public zzags(String r12, String r22) {
        I.e(r12);
        this.zza = r12;
        this.zzb = "http://localhost";
        this.zzc = r22;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafa
    public final String zza() {
        JSONObject r02 = new JSONObject();
        r02.put("identifier", this.zza);
        r02.put("continueUri", this.zzb);
        String r12 = this.zzc;
        if (r12 == null) goto L6;
        r02.put("tenantId", r12);
    L6:
        return r02.toString();
    }
}
