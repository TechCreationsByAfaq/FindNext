package com.google.android.gms.internal.p002firebaseauthapi;

import G2.e;
import com.google.android.gms.common.internal.I;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class zzahs implements zzaez<zzahs> {
    private static final String zza = "zzahs";
    private String zzb;
    private zzah<zzaid> zzc;

    public zzahs() {
    }

    private final zzahs zzd(String r7) {
        JSONObject r12 = new JSONObject(r7);     // Catch: NullPointerException -> L16 JSONException -> L18
        this.zzb = e.a(r12.optString("recaptchaKey"));     // Catch: NullPointerException -> L16 JSONException -> L18
        if (r12.has("recaptchaEnforcementState") == false) goto L25;
        JSONArray r02 = r12.optJSONArray("recaptchaEnforcementState");     // Catch: NullPointerException -> L16 JSONException -> L18
        if (r02 != null) goto L8;
    L23:
        zzah<zzaid> r03 = zzah.zzg();     // Catch: NullPointerException -> L16 JSONException -> L18
    L24:
        this.zzc = r03;     // Catch: NullPointerException -> L16 JSONException -> L18
    L8:
        if (r02.length() == 0) goto L23;
        zzak r13 = zzah.zzf();     // Catch: NullPointerException -> L16 JSONException -> L18
        int r22 = 0;
    L12:
        if (r22 >= r02.length()) goto L22;
        JSONObject r32 = r02.getJSONObject(r22);     // Catch: NullPointerException -> L16 JSONException -> L18
        if (r32 != null) goto L20;
        zzaid r33 = zzaid.zza(null, null);     // Catch: NullPointerException -> L16 JSONException -> L18
    L21:
        r13.zza(r33);     // Catch: NullPointerException -> L16 JSONException -> L18
        r22 = r22 + 1;     // Catch: NullPointerException -> L16 JSONException -> L18
        goto L12
    L20:
        r33 = zzaid.zza(e.a(r32.optString("provider")), e.a(r32.optString("enforcementState")));     // Catch: NullPointerException -> L16 JSONException -> L18
        goto L21
    L22:
        r03 = r13.zza();     // Catch: NullPointerException -> L16 JSONException -> L18
    L25:
        return this;
    L16:
        e = e;
    L27:
        throw zzajk.zza(e, zza, r7);
    L18:
        e = e;
        goto L27
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaez
    public final /* synthetic */ zzaez zza(String r12) {
        return zzd(r12);
    }

    public final String zzb(String r8) {
        I.e(r8);
        zzah<zzaid> r02 = this.zzc;
        if (r02 != null) goto L5;
    L16:
        return null;
    L5:
        if (r02.isEmpty() == true) goto L16;
        zzah<zzaid> r03 = this.zzc;
        int r22 = r03.size();
        int r32 = 0;
    L8:
        if (r32 >= r22) goto L16;
        zzaid r42 = r03.get(r32);
        r32 = r32 + 1;
        zzaid r43 = r42;
        String r52 = r43.zza();
        String r6 = r43.zzb();
        if (r52 == null) goto L8;
        if (r6 == null) goto L8;
        if (r6.equals(r8) == false) goto L8;
        return r43.zza();
    }

    public final boolean zzc(String r32) {
        String r33 = zzb(r32);
        if (r33 != null) goto L6;
        return false;
    L6:
        if (r33.equals("ENFORCE") == false) goto L8;
        return true;
    L8:
        if (r33.equals("AUDIT") == true) goto L13;
        return false;
    L13:
        return true;
    }

    public final String zza() {
        return this.zzb;
    }
}
