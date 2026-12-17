package com.google.android.gms.internal.p002firebaseauthapi;

import android.text.TextUtils;
import com.google.android.gms.common.internal.I;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class zzahf implements zzagz {
    private String zza;
    private final String zzb;
    private final String zzc;
    private final String zzd;
    private final String zze;

    private zzahf(String r12, String r22, String r32, String r42, String r52) {
        I.e(r12);
        this.zza = r12;
        I.e(r22);
        this.zzb = r22;
        I.e(r32);
        this.zzc = r32;
        I.e(r42);
        this.zzd = r42;
        this.zze = r52;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzagz
    public final /* synthetic */ zzagz zza(String r12) {
        this.zza = r12;
        return this;
    }

    public static zzahf zza(String r7, String r8, String r9, String r10, String r11) {
        return new zzahf(r7, r8, r9, r10, r11);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafa
    public final String zza() {
        JSONObject r02 = new JSONObject();
        r02.put("idToken", this.zza);
        if (TextUtils.isEmpty(this.zzb) == true) goto L5;
        r02.put("displayName", this.zzb);
    L5:
        JSONObject r12 = new JSONObject();
        if (TextUtils.isEmpty(this.zzc) == true) goto L9;
        r12.put("sessionInfo", this.zzc);
    L9:
        if (TextUtils.isEmpty(this.zzd) == true) goto L11;
        r12.put("verificationCode", this.zzd);
    L11:
        r02.put("totpVerificationInfo", r12);
        if (TextUtils.isEmpty(this.zze) == true) goto L15;
        r02.put("tenantId", this.zze);
    L15:
        return r02.toString();
    }
}
