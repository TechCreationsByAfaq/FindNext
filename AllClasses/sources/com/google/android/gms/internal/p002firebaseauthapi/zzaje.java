package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.common.internal.I;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class zzaje implements zzafa {
    private String zza;
    private String zzb;
    private final String zzc;
    private final String zzd;
    private boolean zze;

    public zzaje(String r12, String r22, String r32, String r42) {
        I.e(r12);
        this.zza = r12;
        I.e(r22);
        this.zzb = r22;
        this.zzc = r32;
        this.zzd = r42;
        this.zze = true;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafa
    public final String zza() {
        JSONObject r02 = new JSONObject();
        r02.put("email", this.zza);
        r02.put("password", this.zzb);
        r02.put("returnSecureToken", this.zze);
        String r12 = this.zzc;
        if (r12 == null) goto L5;
        r02.put("tenantId", r12);
    L5:
        String r13 = this.zzd;
        if (r13 == null) goto L8;
        zzajk.zza(r02, "captchaResponse", r13);
    L10:
        return r02.toString();
    L8:
        zzajk.zza(r02);
        goto L10
    }
}
