package com.google.android.gms.internal.p002firebaseauthapi;

/* loaded from: classes.dex */
public final class zzagi {
    public static String zza(String r7) {
        Object r72 = Class.forName("android.os.SystemProperties").getDeclaredMethod("get", new Class[]{String.class}).invoke(null, new Object[]{r7});     // Catch: Exception -> L8
        if ((r72 instanceof String) == false) goto L7;
        return (String) r72;
    L7:
        return null;
    }
}
