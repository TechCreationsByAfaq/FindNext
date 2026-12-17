package com.google.android.recaptcha.internal;

import android.net.TrafficStats;
import android.webkit.URLUtil;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.HttpsURLConnection;
import kotlin.jvm.internal.l;
import p5.AbstractC1546l;

/* loaded from: classes.dex */
public final class zzeu implements zzet {
    private final String zza;

    public zzeu(String r12) {
        this.zza = r12;
    }

    private static final void zzb(byte[] r52) {
        Iterator r53 = zzrf.zzk(r52).zzl().iterator();
    L4:
        if (r53.hasNext() == false) goto L54;
        zzrc r02 = (zzrc) r53.next();
        String r12 = "INIT_TOTAL";
        List r32 = AbstractC1546l.e0(new String[]{"INIT_TOTAL", "EXECUTE_TOTAL"});
        switch(r02.zzY()) {
            case 2: goto L47;
            case 3: goto L46;
            case 4: goto L45;
            case 5: goto L44;
            case 6: goto L49;
            case 7: goto L43;
            case 8: goto L42;
            case 9: goto L41;
            case 10: goto L40;
            case 11: goto L39;
            case 12: goto L38;
            case 13: goto L37;
            case 14: goto L36;
            case 15: goto L35;
            case 16: goto L34;
            case 17: goto L33;
            case 18: goto L32;
            case 19: goto L31;
            case 20: goto L30;
            case 21: goto L29;
            case 22: goto L28;
            case 23: goto L27;
            case 24: goto L26;
            case 25: goto L25;
            case 26: goto L24;
            case 27: goto L23;
            case 28: goto L22;
            case 29: goto L21;
            case 30: goto L20;
            case 31: goto L19;
            case 32: goto L18;
            case 33: goto L17;
            case 34: goto L16;
            case 35: goto L15;
            case 36: goto L14;
            case 37: goto L13;
            case 38: goto L12;
            case 39: goto L11;
            case 40: goto L10;
            case 41: goto L9;
            case 42: goto L8;
            default: goto L7;
        };
    L7:
        r12 = "UNRECOGNIZED";
        goto L49
    L8:
        r12 = "WEBVIEW_INITIALIZATION";
        goto L49
    L9:
        r12 = "INIT_ATTEMPT";
        goto L49
    L10:
        r12 = "GMSCORE_ENGINE_SIGNAL_COLLECTION";
        goto L49
    L11:
        r12 = "GMSCORE_ENGINE_INITIALIZATION";
        goto L49
    L12:
        r12 = "PIA_WARMUP";
        goto L49
    L13:
        r12 = "NATIVE_SIGNAL_COLLECTION";
        goto L49
    L14:
        r12 = "NATIVE_SIGNAL_INITIALIZATION";
        goto L49
    L15:
        r12 = "NATIVE_ENGINE_SIGNAL_COLLECTION";
        goto L49
    L16:
        r12 = "NATIVE_ENGINE_INITIALIZATION";
        goto L49
    L17:
        r12 = "WEBVIEW_ENGINE_SIGNAL_COLLECTION";
        goto L49
    L18:
        r12 = "WEBVIEW_ENGINE_INITIALIATION";
        goto L49
    L19:
        r12 = "SIGNAL_MANAGER_COLLECT_SIGNALS";
        goto L49
    L20:
        r12 = "SIGNAL_MANAGER_INITIALIZATION";
        goto L49
    L21:
        r12 = "POST_EXECUTE";
        goto L49
    L22:
        r12 = "FETCH_TOKEN";
        goto L49
    L23:
        r12 = "COLLECT_SIGNALS";
        goto L49
    L24:
        r12 = "LOAD_WEBVIEW";
        goto L49
    L25:
        r12 = "LOAD_CACHE_JS";
        goto L49
    L26:
        r12 = "SAVE_CACHE_JS";
        goto L49
    L27:
        r12 = "DOWNLOAD_JS";
        goto L49
    L28:
        r12 = "VALIDATE_INPUT";
        goto L49
    L29:
        r12 = "INIT_DOWNLOAD_JS";
        goto L49
    L30:
        r12 = "INIT_NETWORK_MRI_ACTION";
        goto L49
    L31:
        r12 = "WEB_VIEW_RELOAD_JS";
        goto L49
    L32:
        r12 = "JS_LOAD";
        goto L49
    L33:
        r12 = "FETCH_ALLOWLIST";
        goto L49
    L34:
        r12 = "RUN_PROGRAM";
        goto L49
    L35:
        r12 = "VERIFY_PIN_TOTAL";
        goto L49
    L36:
        r12 = "VERIFY_PIN_JS";
        goto L49
    L37:
        r12 = "VERIFY_PIN_NATIVE";
        goto L49
    L38:
        r12 = "CHALLENGE_ACCOUNT_TOTAL";
        goto L49
    L39:
        r12 = "CHALLENGE_ACCOUNT_JS";
        goto L49
    L40:
        r12 = "CHALLENGE_ACCOUNT_NATIVE";
        goto L49
    L41:
        r12 = "EXECUTE_TOTAL";
        goto L49
    L42:
        r12 = "EXECUTE_JS";
        goto L49
    L43:
        r12 = "EXECUTE_NATIVE";
        goto L49
    L44:
        r12 = "INIT_JS";
        goto L49
    L45:
        r12 = "INIT_NETWORK";
        goto L49
    L46:
        r12 = "INIT_NATIVE";
        goto L49
    L47:
        r12 = "UNKNOWN";
    L49:
        if (r32.contains(r12) == false) goto L53;
        if (r02.zzX() == false) goto L53;
        r02.zzM();
        r02.zzN();
        r02.zzY();
        r02.zzg().zzk();
        r02.zzg().zzf();
        r02.zzZ();
    L53:
        r02.zzM();
        r02.zzN();
        r02.zzY();
        r02.zzZ();
        goto L4
    }

    @Override // com.google.android.recaptcha.internal.zzet
    public final boolean zza(byte[] r6) {
        TrafficStats.setThreadStatsTag((int) Thread.currentThread().getId());     // Catch: Exception -> L6
        zzb(r6);     // Catch: Exception -> L6
        if (URLUtil.isHttpUrl(this.zza) == false) goto L9;
        URLConnection r12 = new URL(this.zza).openConnection();     // Catch: Exception -> L6
        l.e(r12, "null cannot be cast to non-null type java.net.HttpURLConnection");     // Catch: Exception -> L6
        HttpURLConnection r13 = (HttpURLConnection) r12;     // Catch: Exception -> L6
    L11:
        r13.setRequestMethod("POST");     // Catch: Exception -> L6
        r13.setDoOutput(true);     // Catch: Exception -> L6
        r13.setRequestProperty("Content-Type", "application/x-protobuffer");     // Catch: Exception -> L6
        r13.connect();     // Catch: Exception -> L6
        r13.getOutputStream().write(r6);     // Catch: Exception -> L6
        if (r13.getResponseCode() != 200) goto L14;
        return true;
    L14:
        return false;
    L9:
        if (URLUtil.isHttpsUrl(this.zza) == false) goto L16;
        URLConnection r14 = new URL(this.zza).openConnection();     // Catch: Exception -> L6
        l.e(r14, "null cannot be cast to non-null type javax.net.ssl.HttpsURLConnection");     // Catch: Exception -> L6
        r13 = (HttpsURLConnection) r14;     // Catch: Exception -> L6
        goto L11
    L16:
        throw new MalformedURLException("Recaptcha server url only allows using Http or Https.");     // Catch: Exception -> L6
    L6:
        e = move-exception;
        e.getMessage();
        return false;
    }
}
