package com.google.android.gms.internal.p002firebaseauthapi;

import G2.e;
import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class zzaif implements zzaez<zzaif> {
    private static final String zza = "zzaif";
    private String zzb;
    private String zzc;
    private String zzd;
    private zzahy zze;

    public zzaif() {
    }

    private final zzaif zzb(String r17) {
        JSONObject r32 = new JSONObject(r17);     // Catch: NullPointerException -> L22 JSONException -> L24
        this.zzb = e.a(r32.optString("email"));     // Catch: NullPointerException -> L22 JSONException -> L24
        this.zzc = e.a(r32.optString("newEmail"));     // Catch: NullPointerException -> L22 JSONException -> L24
        int r42 = r32.optInt("reqType");     // Catch: NullPointerException -> L22 JSONException -> L24
        if (r42 == 1) goto L13;
        switch(r42) {
            case 4: goto L12;
            case 5: goto L11;
            case 6: goto L10;
            case 7: goto L9;
            case 8: goto L8;
            default: goto L7;
        };
    L7:
        String r43 = null;
    L14:
        this.zzd = r43;     // Catch: NullPointerException -> L22 JSONException -> L24
        if (TextUtils.isEmpty(r43) == false) goto L53;
        String r44 = r32.optString("requestType");     // Catch: NullPointerException -> L22 JSONException -> L24
        switch(r44.hashCode()) {
            case -1874510116: goto L39;
            case -1452371317: goto L36;
            case -1341836234: goto L33;
            case -1099157829: goto L30;
            case 870738373: goto L27;
            case 970484929: goto L20;
            default: goto L41;
        };     // Catch: NullPointerException -> L22 JSONException -> L24
    L41:
        char r52 = 65535;
    L42:
        if (r52 == 0) goto L50;
        if (r52 == 1) goto L50;
        if (r52 == 2) goto L50;
        if (r52 == 3) goto L50;
        if (r52 == 4) goto L50;
        if (r52 == 5) goto L50;
        String r11 = null;
    L51:
        this.zzd = r11;     // Catch: NullPointerException -> L22 JSONException -> L24
    L50:
        r11 = r44;
        goto L51
    L20:
        if (r44.equals("RECOVER_EMAIL") == false) goto L41;
        r52 = 4;
        goto L42
    L27:
        if (r44.equals("EMAIL_SIGNIN") == false) goto L41;
        r52 = 2;
        goto L42
    L30:
        if (r44.equals("VERIFY_AND_CHANGE_EMAIL") == false) goto L41;
        r52 = 3;
        goto L42
    L33:
        if (r44.equals("VERIFY_EMAIL") == false) goto L41;
        r52 = 0;
        goto L42
    L36:
        if (r44.equals("PASSWORD_RESET") == false) goto L41;
        r52 = 1;
        goto L42
    L39:
        if (r44.equals("REVERT_SECOND_FACTOR_ADDITION") == false) goto L41;
        r52 = 5;
    L53:
        if (r32.has("mfaInfo") == false) goto L55;
        this.zze = zzahy.zza(r32.optJSONObject("mfaInfo"));     // Catch: NullPointerException -> L22 JSONException -> L24
    L55:
        return this;
    L8:
        r43 = "REVERT_SECOND_FACTOR_ADDITION";
        goto L14
    L9:
        r43 = "VERIFY_AND_CHANGE_EMAIL";
        goto L14
    L10:
        r43 = "EMAIL_SIGNIN";
        goto L14
    L11:
        r43 = "RECOVER_EMAIL";
        goto L14
    L12:
        r43 = "VERIFY_EMAIL";
        goto L14
    L13:
        r43 = "PASSWORD_RESET";
    L22:
        e = e;
    L57:
        throw zzajk.zza(e, zza, r17);
    L24:
        e = e;
        goto L57
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaez
    public final /* synthetic */ zzaez zza(String r12) {
        return zzb(r12);
    }

    public final String zzc() {
        return this.zzc;
    }

    public final String zzd() {
        return this.zzd;
    }

    public final boolean zze() {
        if (this.zzb == null) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean zzf() {
        if (this.zze == null) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean zzg() {
        if (this.zzc == null) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean zzh() {
        if (this.zzd == null) goto L6;
        return true;
    L6:
        return false;
    }

    public final zzahy zza() {
        return this.zze;
    }

    public final String zzb() {
        return this.zzb;
    }
}
