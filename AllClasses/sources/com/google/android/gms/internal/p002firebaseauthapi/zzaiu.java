package com.google.android.gms.internal.p002firebaseauthapi;

import android.text.TextUtils;
import com.google.android.gms.common.internal.I;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class zzaiu implements zzaio {
    private final String zza;
    private final String zzb;

    private zzaiu(String r12, String r22) {
        I.e(r12);
        this.zza = r12;
        this.zzb = r22;
    }

    public static zzaiu zza(String r12, String r22) {
        return new zzaiu(r12, r22);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafa
    public final String zza() {
        JSONObject r02 = new JSONObject();
        r02.put("idToken", this.zza);
        if (TextUtils.isEmpty(this.zzb) == true) goto L5;
        r02.put("tenantId", this.zzb);
    L5:
        r02.put("totpEnrollmentInfo", new JSONObject());
        return r02.toString();
    }
}
