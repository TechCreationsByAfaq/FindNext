package com.google.android.recaptcha.internal;

import I2.b;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import kotlin.jvm.internal.l;
import o5.InterfaceC1505e;

/* loaded from: classes.dex */
public final class zzfm {
    private final InterfaceC1505e zza;

    public zzfm() {
        int r02 = zzav.zza;
        this.zza = b.L(zzfl.zza);
    }

    public final HttpURLConnection zza(String r42) {
        if (((zzfk) this.zza.getValue()).zzb(r42) == false) goto L7;
        URLConnection r43 = new URL(r42).openConnection();
        l.e(r43, "null cannot be cast to non-null type java.net.HttpURLConnection");
        return (HttpURLConnection) r43;
    L7:
        throw new zzbd(zzbb.zzc, zzba.zzQ, null);
    }
}
