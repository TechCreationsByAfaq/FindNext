package com.google.android.gms.internal.p002firebaseauthapi;

import android.text.TextUtils;
import com.google.android.gms.common.internal.I;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class zzajg implements zzafa {
    private String zza;
    private String zzb;
    private String zzc;
    private String zzd;
    private String zze;
    private boolean zzf;

    private zzajg() {
    }

    public static zzajg zza(String r12, String r22, boolean r32) {
        zzajg r02 = new zzajg();
        I.e(r12);
        r02.zzb = r12;
        I.e(r22);
        r02.zzc = r22;
        r02.zzf = r32;
        return r02;
    }

    public static zzajg zzb(String r12, String r22, boolean r32) {
        zzajg r02 = new zzajg();
        I.e(r12);
        r02.zza = r12;
        I.e(r22);
        r02.zzd = r22;
        r02.zzf = r32;
        return r02;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafa
    public final String zza() {
        JSONObject r02 = new JSONObject();
        if (TextUtils.isEmpty(this.zzd) == true) goto L5;
        r02.put("phoneNumber", this.zza);
        r02.put("temporaryProof", this.zzd);
    L6:
        String r12 = this.zze;
        if (r12 == null) goto L10;
        r02.put("idToken", r12);
    L10:
        if (this.zzf == true) goto L13;
        r02.put("operation", 2);
    L13:
        return r02.toString();
    L5:
        r02.put("sessionInfo", this.zzb);
        r02.put("code", this.zzc);
        goto L6
    }

    public final void zza(String r12) {
        this.zze = r12;
    }
}
