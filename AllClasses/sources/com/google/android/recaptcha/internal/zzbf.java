package com.google.android.recaptcha.internal;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public final class zzbf {
    private final SharedPreferences zza;

    public zzbf(Context r32) {
        this.zza = r32.getSharedPreferences("_GRECAPTCHA", 0);
    }

    public final String zza() {
        String r02 = this.zza.getString("_GRECAPTCHA_KC", null);
        if (r02 != null) goto L6;
        return "";
    L6:
        return r02;
    }

    public final void zzb(Map r42) {
        SharedPreferences.Editor r02 = this.zza.edit();
        Iterator r43 = r42.entrySet().iterator();
    L4:
        if (r43.hasNext() == false) goto L6;
        Map.Entry r12 = (Map.Entry) r43.next();
        r02.putString((String) r12.getKey(), (String) r12.getValue());
        goto L4
    L6:
        r02.commit();
    }
}
