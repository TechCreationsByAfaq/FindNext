package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.common.internal.I;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class zzajc implements zzafa {
    private String zza;
    private String zzb;

    public zzajc(String r12, String r22) {
        I.e(r12);
        this.zza = r12;
        this.zzb = r22;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafa
    public final String zza() {
        JSONObject r02 = new JSONObject();
        r02.put("token", this.zza);
        r02.put("returnSecureToken", true);
        String r12 = this.zzb;
        if (r12 == null) goto L6;
        r02.put("tenantId", r12);
    L6:
        return r02.toString();
    }
}
