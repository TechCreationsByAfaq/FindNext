package com.google.firebase.remoteconfig.internal;

import G2.b;
import M3.c;
import M3.d;
import N3.f;
import N3.g;
import N3.j;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.util.Log;
import h1.AbstractC1140a;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class ConfigFetchHttpClient {

    /* renamed from: h, reason: collision with root package name */
    public static final Pattern f10691h = null;

    /* renamed from: a, reason: collision with root package name */
    public final Context f10692a;

    /* renamed from: b, reason: collision with root package name */
    public final String f10693b;

    /* renamed from: c, reason: collision with root package name */
    public final String f10694c;

    /* renamed from: d, reason: collision with root package name */
    public final String f10695d;

    /* renamed from: e, reason: collision with root package name */
    public final String f10696e;

    /* renamed from: f, reason: collision with root package name */
    public final long f10697f;
    public final long g;

    static {
        f10691h = Pattern.compile("^[^:]+:([0-9]+):(android|ios|web):([0-9a-f]+)");
    }

    public ConfigFetchHttpClient(Context r12, String r22, String r32, long r42, long r6) {
        this.f10692a = r12;
        this.f10693b = r22;
        this.f10694c = r32;
        Matcher r13 = f10691h.matcher(r22);
        if (r13.matches() == false) goto L5;
        String r14 = r13.group(1);
    L6:
        this.f10695d = r14;
        this.f10696e = "firebase";
        this.f10697f = r42;
        this.g = r6;
        return;
    L5:
        r14 = null;
        goto L6
    }

    public static JSONObject c(HttpURLConnection r32) {
        BufferedReader r02 = new BufferedReader(new InputStreamReader(r32.getInputStream(), "utf-8"));
        StringBuilder r33 = new StringBuilder();
    L3:
        int r12 = r02.read();
        if (r12 == (-1)) goto L7;
        r33.append((char) r12);
        goto L3
    L7:
        return new JSONObject(r33.toString());
    }

    public static void d(HttpURLConnection r12, byte[] r22) {
        r12.setFixedLengthStreamingMode(r22.length);
        BufferedOutputStream r02 = new BufferedOutputStream(r12.getOutputStream());
        r02.write(r22);
        r02.flush();
        r02.close();
    }

    public final JSONObject a(String r6, String r7, Map r8, Long r9, Map r10) {
        HashMap r02 = new HashMap();
        if (r6 == null) goto L20;
        r02.put("appInstanceId", r6);
        r02.put("appInstanceIdToken", r7);
        r02.put("appId", this.f10693b);
        Context r62 = this.f10692a;
        Locale r72 = r62.getResources().getConfiguration().locale;
        r02.put("countryCode", r72.getCountry());
        int r12 = Build.VERSION.SDK_INT;
        r02.put("languageCode", r72.toLanguageTag());
        r02.put("platformVersion", Integer.toString(r12));
        r02.put("timeZone", TimeZone.getDefault().getID());
        PackageInfo r73 = r62.getPackageManager().getPackageInfo(r62.getPackageName(), 0);     // Catch: PackageManager.NameNotFoundException -> L21
        if (r73 == null) goto L12;
        r02.put("appVersion", r73.versionName);     // Catch: PackageManager.NameNotFoundException -> L21
        if (r12 < 28) goto L10;
        long r32 = AbstractC1140a.b(r73);     // Catch: PackageManager.NameNotFoundException -> L21
    L11:
        r02.put("appBuild", Long.toString(r32));     // Catch: PackageManager.NameNotFoundException -> L21
        goto L12
    L10:
        r32 = r73.versionCode;     // Catch: PackageManager.NameNotFoundException -> L21
    L12:
        r02.put("packageName", r62.getPackageName());
        r02.put("sdkVersion", "23.0.1");
        r02.put("analyticsUserProperties", new JSONObject(r8));
        if (r10.isEmpty() == true) goto L15;
        r02.put("customSignals", new JSONObject(r10));
        Log.d("FirebaseRemoteConfig", "Keys of custom signals during fetch: " + r10.keySet());
    L15:
        if (r9 == null) goto L18;
        SimpleDateFormat r63 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
        r63.setTimeZone(TimeZone.getTimeZone("UTC"));
        r02.put("firstOpenTime", r63.format(r9));
    L18:
        return new JSONObject(r02);
    L20:
        throw new c("Fetch failed: Firebase installation id is null.");
    }

    public final HttpURLConnection b() {
        return (HttpURLConnection) new URL("https://firebaseremoteconfig.googleapis.com/v1/projects/" + this.f10695d + "/namespaces/" + this.f10696e + ":fetch").openConnection();
    L4:
        e = move-exception;
        throw new d(e.getMessage());
    }

    public j fetch(HttpURLConnection r14, String r15, String r16, Map<String, String> r17, String r18, Map<String, String> r19, Long r20, Date r21, Map<String, String> r22) {
        r14.setDoOutput(true);
        TimeUnit r02 = TimeUnit.SECONDS;
        r14.setConnectTimeout((int) r02.toMillis(this.f10697f));
        r14.setReadTimeout((int) r02.toMillis(this.g));
        r14.setRequestProperty("If-None-Match", r18);
        r14.setRequestProperty("X-Goog-Api-Key", this.f10694c);
        Context r12 = this.f10692a;
        r14.setRequestProperty("X-Android-Package", r12.getPackageName());
        byte[] r32 = b.c(r12, r12.getPackageName());     // Catch: PackageManager.NameNotFoundException -> L7
        if (r32 != null) goto L9;
        Log.e("FirebaseRemoteConfig", "Could not get fingerprint hash for package: " + r12.getPackageName());     // Catch: PackageManager.NameNotFoundException -> L7
    L6:
        String r03 = null;
    L12:
        r14.setRequestProperty("X-Android-Cert", r03);
        r14.setRequestProperty("X-Google-GFE-Can-Retry", "yes");
        r14.setRequestProperty("X-Goog-Firebase-Installations-Auth", r16);
        r14.setRequestProperty("Content-Type", "application/json");
        r14.setRequestProperty("Accept", "application/json");
        Iterator<Map.Entry<String, String>> r04 = r19.entrySet().iterator();
    L14:
        if (r04.hasNext() == false) goto L96;
        Map.Entry<String, String> r13 = r04.next();
        r14.setRequestProperty(r13.getKey(), r13.getValue());
        goto L14
    L96:
        d(r14, a(r15, r16, r17, r20, r22).toString().getBytes("utf-8"));     // Catch: Throwable -> L63 JSONException -> L65 Throwable -> L67
        r14.connect();     // Catch: Throwable -> L63 JSONException -> L65 Throwable -> L67
        int r05 = r14.getResponseCode();     // Catch: Throwable -> L63 JSONException -> L65 Throwable -> L67
        if (r05 != 200) goto L70;
        String r06 = r14.getHeaderField("ETag");     // Catch: Throwable -> L63 JSONException -> L65 Throwable -> L67
        JSONObject r110 = c(r14);     // Catch: Throwable -> L63 JSONException -> L65 Throwable -> L67
        r14.disconnect();
        r14.getInputStream().close();     // Catch: IOException -> L76
    L88:
        f r33 = g.c();     // Catch: JSONException -> L42
        r33.f4155b = r21;     // Catch: JSONException -> L42
        JSONObject r42 = r110.getJSONObject("entries");     // Catch: JSONException -> L26
    L27:
        if (r42 != null) goto L103;
    L94:
        JSONArray r43 = r110.getJSONArray("experimentDescriptions");     // Catch: JSONException -> L31
    L32:
        if (r43 == null) goto L106;
        r33.f4156c = new JSONArray(r43.toString());     // Catch: JSONException -> L78
    L106:
        JSONObject r44 = r110.getJSONObject("personalizationMetadata");     // Catch: JSONException -> L36
    L37:
        if (r44 == null) goto L40;
        r33.f4157d = new JSONObject(r44.toString());     // Catch: JSONException -> L79
    L40:
        if (r110.has("templateVersion") == false) goto L44;
        String r23 = r110.getString("templateVersion");     // Catch: JSONException -> L42
    L45:
        if (r23 == null) goto L92;
        r33.f4158e = Long.parseLong(r23);     // Catch: JSONException -> L42
    L92:
        JSONArray r24 = r110.getJSONArray("rolloutMetadata");     // Catch: JSONException -> L49
    L50:
        if (r24 != null) goto L84;
    L52:
        g r25 = new g(r33.f4154a, r33.f4155b, r33.f4156c, r33.f4157d, r33.f4158e, r33.f4159f);     // Catch: JSONException -> L42
        boolean r111 = !r110.get("state").equals("NO_CHANGE");
    L56:
        if (r111 == true) goto L60;
        return new j(1, r25, null);
    L60:
        return new j(0, r25, r06);
    L55:
        r111 = true;
        goto L56
    L84:
        r33.f4159f = new JSONArray(r24.toString());     // Catch: JSONException -> L80
    L49:
        r24 = null;
        goto L50
    L44:
        r23 = null;
    L36:
        r44 = null;
    L31:
        r43 = null;
        goto L32
    L103:
        r33.f4154a = new JSONObject(r42.toString());     // Catch: JSONException -> L77
    L26:
        r42 = null;
    L42:
        e = move-exception;
        throw new c("Fetch failed: fetch response could not be parsed.", e);
    L70:
        throw new M3.f(r05, r14.getResponseMessage());     // Catch: Throwable -> L63 JSONException -> L65 Throwable -> L67
    L63:
        th = move-exception;
        r14.disconnect();
        r14.getInputStream().close();     // Catch: IOException -> L81
    L75:
        throw th;
    L67:
        e = move-exception;
        throw new c("The client had an error while calling the backend!", e);     // Catch: Throwable -> L63
    L9:
        r03 = b.a(r32);     // Catch: PackageManager.NameNotFoundException -> L7
    L7:
        e = move-exception;
        Log.e("FirebaseRemoteConfig", "No such package: " + r12.getPackageName(), e);
        goto L6
    }
}
