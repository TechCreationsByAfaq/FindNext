package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.common.internal.I;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class zzahi implements zzafa {
    private String zza;

    public zzahi(String r12) {
        I.e(r12);
        this.zza = r12;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafa
    public final String zza() {
        JSONObject r02 = new JSONObject();
        r02.put("idToken", this.zza);
        return r02.toString();
    }
}
