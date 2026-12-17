package com.google.android.gms.internal.p002firebaseauthapi;

import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class zzajk {
    public static zzacn zza(Exception r52, String r6, String r7) {
        Log.e(r6, "Failed to parse " + r6 + " for string [" + r7 + "] with exception: " + r52.getMessage());
        return new zzacn("Failed to parse " + r6 + " for string [" + r7 + "]", r52);
    }

    public static List<String> zza(JSONArray r32) {
        ArrayList r02 = new ArrayList();
        if (r32 != null) goto L5;
    L11:
        return r02;
    L5:
        if (r32.length() == 0) goto L11;
        int r12 = 0;
    L9:
        if (r12 >= r32.length()) goto L11;
        r02.add(r32.getString(r12));
        r12 = r12 + 1;
        goto L9
    }

    public static void zza(JSONObject r22) {
        r22.put("clientType", "CLIENT_TYPE_ANDROID");
    }

    public static void zza(JSONObject r02, String r12, String r22) {
        r02.put(r12, r22);
        r02.put("recaptchaVersion", "RECAPTCHA_ENTERPRISE");
        r02.put("clientType", "CLIENT_TYPE_ANDROID");
    }
}
