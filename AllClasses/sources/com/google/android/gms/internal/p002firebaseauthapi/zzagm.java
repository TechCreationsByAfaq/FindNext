package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.common.internal.I;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class zzagm {
    private final String zza;

    public zzagm(String r12) {
        I.e(r12);
        this.zza = r12;
    }

    public final JSONObject zza() {
        JSONObject r02 = new JSONObject();
        r02.put("appSignatureHash", this.zza);
        return r02;
    }
}
