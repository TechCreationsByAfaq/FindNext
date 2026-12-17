package com.google.android.gms.internal.p002firebaseauthapi;

import android.util.Base64;
import com.google.android.gms.common.internal.I;
import f5.f;
import java.io.UnsupportedEncodingException;
import java.util.List;

/* loaded from: classes.dex */
public final class zzahx {
    public static long zza(String r42) {
        zzahw r43 = zzb(r42);
        return r43.zza().longValue() - r43.zzb().longValue();
    }

    private static zzahw zzb(String r32) {
        I.e(r32);
        List<String> r02 = zzt.zza('.').zza(r32);
        if (r02.size() < 2) goto L15;
        String r33 = r02.get(1);
    L11:
        e = move-exception;
        throw new RuntimeException("Unable to decode token", e);
    L6:
        if (r33 != null) goto L8;
        byte[] r34 = null;
    L9:
        return zzahw.zza(new String(r34, "UTF-8"));
    L8:
        r34 = Base64.decode(r33, 11);     // Catch: UnsupportedEncodingException -> L11
        goto L9
    L15:
        throw new RuntimeException(f.r("Invalid idToken ", r32));
    }
}
