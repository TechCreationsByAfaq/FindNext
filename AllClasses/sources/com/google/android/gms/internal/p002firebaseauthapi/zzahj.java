package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.common.internal.I;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class zzahj implements zzafa {
    private String zza;
    private String zzb;

    public zzahj(String r22) {
        this.zza = zzahh.zza.toString();
        I.e(r22);
        this.zzb = r22;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafa
    public final String zza() {
        JSONObject r02 = new JSONObject();
        r02.put("grantType", this.zza);
        r02.put("refreshToken", this.zzb);
        return r02.toString();
    }
}
