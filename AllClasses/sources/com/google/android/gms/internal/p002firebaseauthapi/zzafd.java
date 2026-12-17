package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Locale;

/* loaded from: classes.dex */
public final class zzafd {
    public static String zza() {
        Locale r02 = Locale.getDefault();
        StringBuilder r12 = new StringBuilder();
        zza(r12, r02);
        Locale r22 = Locale.US;
        if (r02.equals(r22) == true) goto L9;
        if (r12.length() <= 0) goto L7;
        r12.append(", ");
    L7:
        zza(r12, r22);
    L9:
        return r12.toString();
    }

    private static void zza(StringBuilder r12, Locale r22) {
        String r02 = r22.getLanguage();
        if (r02 == null) goto L8;
        r12.append(r02);
        String r23 = r22.getCountry();
        if (r23 == null) goto L9;
        r12.append("-");
        r12.append(r23);
        return;
    L9:
        return;
    }
}
