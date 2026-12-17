package com.google.android.gms.internal.p002firebaseauthapi;

import G2.e;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.internal.I;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class zzahy {
    private final String zza;
    private final String zzb;
    private final String zzc;
    private final long zzd;
    private final zzaiz zze;

    private zzahy(String r22, String r32, String r42, long r52, zzaiz r7) {
        if (TextUtils.isEmpty(r22) == true) goto L8;
        if (r7 == null) goto L8;
        Log.e("MfaInfo", "Cannot have both MFA phone_info and totp_info");
        throw new IllegalArgumentException("Cannot have both MFA phone_info and totp_info");
    L8:
        this.zza = r22;
        I.e(r32);
        this.zzb = r32;
        this.zzc = r42;
        this.zzd = r52;
        this.zze = r7;
    }

    private static long zza(String r32) {
        return zzaoo.zza(zzaoo.zza(r32));
    L4:
        e = move-exception;
        Log.w("MfaInfo", "Could not parse timestamp as ISOString. Invalid ISOString \"" + r32 + "\"", e);
        return 0;
    }

    public final zzaiz zzb() {
        return this.zze;
    }

    public final String zzc() {
        return this.zzc;
    }

    public final String zzd() {
        return this.zzb;
    }

    public final String zze() {
        return this.zza;
    }

    public final long zza() {
        return this.zzd;
    }

    public static zzahy zza(JSONObject r8) {
        String r12 = e.a(r8.optString("phoneInfo"));
        String r22 = e.a(r8.optString("mfaEnrollmentId"));
        String r32 = e.a(r8.optString("displayName"));
        long r42 = zza(r8.optString("enrolledAt", ""));
        if (r8.opt("totpInfo") == null) goto L6;
        zzaiz r02 = new zzaiz();
    L7:
        zzahy r7 = new zzahy(r12, r22, r32, r42, r02);
        r8.optString("unobfuscatedPhoneInfo");
        return r7;
    L6:
        r02 = null;
        goto L7
    }

    public static List<zzahy> zza(JSONArray r32) {
        if (r32 == null) goto L12;
        if (r32.length() == 0) goto L12;
        ArrayList r02 = new ArrayList();
        int r12 = 0;
    L8:
        if (r12 >= r32.length()) goto L10;
        r02.add(zza(r32.getJSONObject(r12)));
        r12 = r12 + 1;
        goto L8
    L10:
        return r02;
    L12:
        return new ArrayList();
    }
}
