package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.common.internal.I;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class zzaic implements zzafa {
    private final String zza;
    private final String zzb;
    private final String zzc;

    public zzaic(String r12, String r22, String r32) {
        I.e(r12);
        this.zza = r12;
        this.zzb = r22;
        this.zzc = r32;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafa
    public final String zza() {
        JSONObject r02 = new JSONObject();
        r02.put("oobCode", this.zza);
        String r12 = this.zzb;
        if (r12 == null) goto L5;
        r02.put("newPassword", r12);
    L5:
        String r13 = this.zzc;
        if (r13 == null) goto L9;
        r02.put("tenantId", r13);
    L9:
        return r02.toString();
    }

    public final String zzb() {
        return this.zzb;
    }
}
