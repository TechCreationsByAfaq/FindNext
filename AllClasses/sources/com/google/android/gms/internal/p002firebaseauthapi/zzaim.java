package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.common.internal.I;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class zzaim implements zzafa {
    private String zza;
    private String zzb;
    private String zzc;
    private String zzd;
    private String zze;

    public zzaim(String r12) {
        this.zzc = r12;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafa
    public final String zza() {
        JSONObject r02 = new JSONObject();
        String r12 = this.zza;
        if (r12 == null) goto L5;
        r02.put("email", r12);
    L5:
        String r13 = this.zzb;
        if (r13 == null) goto L8;
        r02.put("password", r13);
    L8:
        String r14 = this.zzc;
        if (r14 == null) goto L11;
        r02.put("tenantId", r14);
    L11:
        String r15 = this.zzd;
        if (r15 == null) goto L14;
        zzajk.zza(r02, "captchaResponse", r15);
    L15:
        String r16 = this.zze;
        if (r16 == null) goto L19;
        r02.put("idToken", r16);
    L19:
        return r02.toString();
    L14:
        zzajk.zza(r02);
        goto L15
    }

    public zzaim(String r12, String r22, String r32, String r42, String r52, String r6) {
        I.e(r12);
        this.zza = r12;
        I.e(r22);
        this.zzb = r22;
        this.zzc = r42;
        this.zzd = r52;
        this.zze = r6;
    }
}
