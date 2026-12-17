package com.google.android.recaptcha.internal;

import I2.b;
import java.io.InputStreamReader;
import java.io.StringWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.zip.GZIPInputStream;
import kotlin.jvm.internal.l;
import o5.InterfaceC1505e;

/* loaded from: classes.dex */
public final class zzfa implements zzey {
    private final InterfaceC1505e zza;

    public zzfa() {
        int r02 = zzav.zza;
        this.zza = b.L(zzez.zza);
    }

    @Override // com.google.android.recaptcha.internal.zzey
    public final zzsc zza(String r42, zzto r52) {
        zzew r02 = null;
        r02 = ((zzex) this.zza.getValue()).zza(r42);     // Catch: Throwable -> L6 Exception -> L8 zzbd -> L10
        r02.zzc();     // Catch: Throwable -> L6 Exception -> L8 zzbd -> L10
        r02.zze(r52.zzd());     // Catch: Throwable -> L6 Exception -> L8 zzbd -> L10
        zzsc r43 = (zzsc) r02.zza(zzsc.zzi());     // Catch: Throwable -> L6 Exception -> L8 zzbd -> L10
        r02.zzd();
        return r43;
    L6:
        th = move-exception;
        if (r02 == null) goto L26;
        r02.zzd();
    L26:
        throw th;
    L10:
        e = move-exception;
        if (r02 != null) goto L16;
        throw e;     // Catch: Throwable -> L6
    L16:
        if (l.c(e.zza(), zzba.zzau) == true) goto L27;
        throw e;     // Catch: Throwable -> L6
    L27:
    L32:
        throw zzbc.zza(zztu.zzg(r02.zzb().getErrorStream()).zzi());     // Catch: Throwable -> L6
    L20:
        e = move-exception;
        throw new zzbd(zzbb.zzc, zzba.zzG, e.getMessage());     // Catch: Throwable -> L6
    L8:
        e = move-exception;
        throw new zzbd(zzbb.zzc, zzba.zzF, e.getMessage());     // Catch: Throwable -> L6
    }

    @Override // com.google.android.recaptcha.internal.zzey
    public final String zzb(String r6) {
        URLConnection r62 = new URL(r6).openConnection();     // Catch: Exception -> L20
        l.e(r62, "null cannot be cast to non-null type java.net.HttpURLConnection");     // Catch: Exception -> L20
        HttpURLConnection r63 = (HttpURLConnection) r62;     // Catch: Exception -> L20
        r63.setRequestMethod("GET");     // Catch: Exception -> L20
        r63.setDoInput(true);     // Catch: Exception -> L20
        r63.setRequestProperty("Accept", "application/x-protobuffer");     // Catch: Exception -> L20
        r63.setRequestProperty("Accept-Encoding", "gzip");     // Catch: Exception -> L20
        r63.connect();     // Catch: Exception -> L20
        if (r63.getResponseCode() != 200) goto L19;
        if ("gzip".equals(r63.getContentEncoding()) == false) goto L10;
        InputStreamReader r02 = new InputStreamReader(new GZIPInputStream(r63.getInputStream()));     // Catch: Exception -> L16
    L11:
        StringWriter r64 = new StringWriter();     // Catch: Exception -> L16
        char[] r22 = new char[8192];     // Catch: Exception -> L16
        int r32 = r02.read(r22);     // Catch: Exception -> L16
    L12:
        if (r32 < 0) goto L14;
        r64.write(r22, 0, r32);     // Catch: Exception -> L16
        r32 = r02.read(r22);     // Catch: Exception -> L16
        goto L12
    L14:
        String r65 = r64.toString();     // Catch: Exception -> L16
        l.f(r65, "toString(...)");     // Catch: Exception -> L16
        return r65;
    L10:
        r02 = new InputStreamReader(r63.getInputStream());     // Catch: Exception -> L16
    L17:
        throw new zzbd(zzbb.zzc, zzba.zzP, null);
    L19:
        throw new zzbd(zzbb.zzc, new zzba(r63.getResponseCode()), null);
    L21:
        throw new zzbd(zzbb.zzc, zzba.zzO, null);
    L23:
        throw new zzbd(zzbb.zzb, zzba.zzN, null);
    }
}
