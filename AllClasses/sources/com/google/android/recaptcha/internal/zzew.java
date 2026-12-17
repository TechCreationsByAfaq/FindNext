package com.google.android.recaptcha.internal;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import kotlin.jvm.internal.l;
import v.x0;

/* loaded from: classes.dex */
public final class zzew {
    private final HttpURLConnection zza;

    public zzew(HttpURLConnection r12) {
        this.zza = r12;
    }

    private final InputStream zzf() {
        return this.zza.getInputStream();
    L8:
        e = move-exception;
        throw new zzbd(zzbb.zzc, zzba.zzaf, e.getMessage());
    L6:
        e = move-exception;
        throw new zzbd(zzbb.zzc, zzba.zzae, e.getMessage());
    L4:
        e = move-exception;
        throw new zzbd(zzbb.zzc, zzba.zzak, e.getMessage());
    }

    private final OutputStream zzg() {
        return this.zza.getOutputStream();
    L8:
        e = move-exception;
        throw new zzbd(zzbb.zzc, zzba.zzaf, e.getMessage());
    L6:
        e = move-exception;
        throw new zzbd(zzbb.zzc, zzba.zzae, e.getMessage());
    L4:
        e = move-exception;
        throw new zzbd(zzbb.zzc, zzba.zzak, e.getMessage());
    }

    public final zzoi zza(zzoi r6) {
        int r02 = this.zza.getResponseCode();     // Catch: Exception -> L28
        if (r02 != 200) goto L6;
        InputStream r03 = zzf();
        l.g(r03, "<this>");
        ByteArrayOutputStream r12 = new ByteArrayOutputStream(Math.max(8192, r03.available()));
        x0.b(r03, r12);
        byte[] r04 = r12.toByteArray();
        l.f(r04, "toByteArray(...)");
        if (r04.length == 0) goto L27;
        Object r62 = r6.zzD().zzb(r04);     // Catch: Exception -> L23
        l.e(r62, "null cannot be cast to non-null type T of com.google.android.libraries.abuse.recaptcha.network.CaptchaFeConnection.getResponse");     // Catch: Exception -> L23
        return (zzoi) r62;
    L23:
        e = move-exception;
        throw new zzbd(zzbb.zzc, zzba.zzG, e.getMessage());
    L27:
        throw new zzbd(zzbb.zzc, zzba.zzat, null);
    L6:
        if (r02 == 400) goto L18;
        if (r02 == 503) goto L38;
        if (r02 == 403) goto L37;
        if (r02 == 404) goto L36;
        throw new zzbd(zzbb.zzc, zzba.zzK, null);
    L36:
        throw new zzbd(zzbb.zzc, zzba.zzi, null);
    L37:
        throw new zzbd(zzbb.zzi, zzba.zzJ, null);
    L38:
        throw new zzbd(zzbb.zzi, zzba.zzJ, null);
    L18:
        throw new zzbd(zzbb.zzc, zzba.zzau, null);
    L28:
        e = move-exception;
        throw new zzbd(zzbb.zzc, zzba.zzah, e.getMessage());
    }

    public final HttpURLConnection zzb() {
        return this.zza;
    }

    public final void zzc() {
        this.zza.connect();     // Catch: Exception -> L4 IOException -> L6 SocketTimeoutException -> L8
        return;
    L8:
        e = move-exception;
        throw new zzbd(zzbb.zzc, zzba.zzac, e.getMessage());
    L6:
        e = move-exception;
        throw new zzbd(zzbb.zzc, zzba.zzad, e.getMessage());
    L4:
        e = move-exception;
        throw new zzbd(zzbb.zzc, zzba.zzaj, e.getMessage());
    }

    public final void zzd() {
        this.zza.disconnect();
    }

    public final void zze(byte[] r42) {
        zzg().write(r42);     // Catch: Exception -> L4 IOException -> L6 zzbd -> L8
        return;
    L8:
        e = move-exception;
        throw e;
    L6:
        e = move-exception;
        throw new zzbd(zzbb.zzc, zzba.zzag, e.getMessage());
    L4:
        e = move-exception;
        throw new zzbd(zzbb.zzc, zzba.zzal, e.getMessage());
    }
}
