package com.google.android.gms.internal.p002firebaseauthapi;

import G2.e;
import i3.D;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class zzahl implements zzaez<zzahl> {
    private static final String zza = "zzahl";
    private zzahn zzb;

    public zzahl() {
    }

    private final zzahl zzb(String r27) {
        JSONObject r32 = new JSONObject(r27);     // Catch: NullPointerException -> L6 JSONException -> L8
        if (r32.has("users") == true) goto L10;
        zzahn r02 = new zzahn();     // Catch: NullPointerException -> L6 JSONException -> L8
    L25:
        this.zzb = r02;     // Catch: NullPointerException -> L6 JSONException -> L8
        return this;
    L10:
        JSONArray r03 = r32.optJSONArray("users");     // Catch: NullPointerException -> L6 JSONException -> L8
        if (r03 != null) goto L13;
    L24:
        r02 = new zzahn(new ArrayList());     // Catch: NullPointerException -> L6 JSONException -> L8
        goto L25
    L13:
        if (r03.length() == 0) goto L24;
        ArrayList r33 = new ArrayList(r03.length());     // Catch: NullPointerException -> L6 JSONException -> L8
        boolean r42 = false;
        int r52 = 0;
    L17:
        if (r52 >= r03.length()) goto L23;
        JSONObject r6 = r03.getJSONObject(r52);     // Catch: NullPointerException -> L6 JSONException -> L8
        if (r6 != null) goto L21;
        zzahk r62 = new zzahk();     // Catch: NullPointerException -> L6 JSONException -> L8
        int r25 = r52;
    L22:
        r33.add(r62);     // Catch: NullPointerException -> L6 JSONException -> L8
        r52 = r25 + 1;     // Catch: NullPointerException -> L6 JSONException -> L8
        r42 = false;
        goto L17
    L21:
        r25 = r52;
        r62 = new zzahk(e.a(r6.optString("localId", null)), e.a(r6.optString("email", null)), r6.optBoolean("emailVerified", r42), e.a(r6.optString("displayName", null)), e.a(r6.optString("photoUrl", null)), zzaia.zza(r6.optJSONArray("providerUserInfo")), e.a(r6.optString("rawPassword", null)), e.a(r6.optString("phoneNumber", null)), r6.optLong("createdAt", 0), r6.optLong("lastLoginAt", 0), false, null, zzahy.zza(r6.optJSONArray("mfaInfo")), D.b(r6.optJSONArray("passkeyInfo")));     // Catch: NullPointerException -> L6 JSONException -> L8
        goto L22
    L23:
        r02 = new zzahn(r33);     // Catch: NullPointerException -> L6 JSONException -> L8
    L6:
        e = e;
    L28:
        throw zzajk.zza(e, zza, r27);
    L8:
        e = e;
        goto L28
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaez
    public final /* synthetic */ zzaez zza(String r12) {
        return zzb(r12);
    }

    public final List<zzahk> zza() {
        return this.zzb.zza();
    }
}
