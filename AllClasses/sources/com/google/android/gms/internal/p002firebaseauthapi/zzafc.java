package com.google.android.gms.internal.p002firebaseauthapi;

import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.internal.C0883s;
import f5.f;
import java.util.List;

/* loaded from: classes.dex */
public final class zzafc {
    private final int zza;

    private zzafc(String r12) {
        this.zza = zza(r12);
    }

    private static int zza(String r7) {
        List<String> r42 = zzt.zza("[.-]").zza(r7);     // Catch: IllegalArgumentException -> L7
        if (r42.size() != 1) goto L10;
        return Integer.parseInt(r7);
    L10:
        if (r42.size() >= 3) goto L13;
        return -1;
    L13:
        return ((Integer.parseInt(r42.get(1)) * 1000) + (Integer.parseInt(r42.get(0)) * 1000000)) + Integer.parseInt(r42.get(2));
    L7:
        e = move-exception;
        if (Log.isLoggable("LibraryVersionContainer", 3) == false) goto L21;
        Log.d("LibraryVersionContainer", String.format("Version code parsing failed for: %s with exception %s.", new Object[]{r7, e}));
        return -1;
    L21:
        return -1;
    }

    public final String zzb() {
        return f.r("X", Integer.toString(this.zza));
    }

    public static zzafc zza() {
        String r12 = C0883s.f10428c.a("firebase-auth");
        if (TextUtils.isEmpty(r12) == false) goto L5;
    L6:
        r12 = "-1";
    L8:
        return new zzafc(r12);
    L5:
        if (r12.equals("UNKNOWN") == false) goto L8;
        goto L6
    }
}
