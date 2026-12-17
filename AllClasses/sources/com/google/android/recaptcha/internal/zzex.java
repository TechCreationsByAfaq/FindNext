package com.google.android.recaptcha.internal;

import java.net.HttpURLConnection;
import kotlin.jvm.internal.f;

/* loaded from: classes.dex */
public final class zzex {
    private final zzfm zza;

    /* JADX WARN: Multi-variable type inference failed */
    public zzex() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public final zzew zza(String r42) {
        HttpURLConnection r43 = this.zza.zza(r42);     // Catch: Exception -> L4 zzbd -> L6
        r43.setRequestMethod("POST");     // Catch: Exception -> L4 zzbd -> L6
        r43.setDoOutput(true);     // Catch: Exception -> L4 zzbd -> L6
        r43.setRequestProperty("Content-Type", "application/x-protobuffer");     // Catch: Exception -> L4 zzbd -> L6
        return new zzew(r43);
    L6:
        e = move-exception;
        throw e;
    L4:
        e = move-exception;
        throw new zzbd(zzbb.zzc, zzba.zzai, e.getMessage());
    }

    public /* synthetic */ zzex(zzfm r12, int r22, f r32) {
        this.zza = new zzfm();
    }
}
