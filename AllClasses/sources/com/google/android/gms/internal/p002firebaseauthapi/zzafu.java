package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.common.internal.I;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class zzafu {
    private static final boolean zza(int r12) {
        if (r12 >= 200) goto L5;
        return false;
    L5:
        if (r12 >= 300) goto L10;
        return true;
    L10:
        return false;
    }

    private static void zza(HttpURLConnection r6, zzafv<?> r7, Type r8) {
        int r02 = r6.getResponseCode();     // Catch: Throwable -> L5 zzacn -> L7 IOException -> L9 SocketTimeoutException -> L33
        if (zza(r02) == false) goto L11;
        InputStream r12 = r6.getInputStream();     // Catch: Throwable -> L5 zzacn -> L7 IOException -> L9 SocketTimeoutException -> L33
    L12:
        StringBuilder r22 = new StringBuilder();     // Catch: Throwable -> L5 zzacn -> L7 IOException -> L9 SocketTimeoutException -> L33
        BufferedReader r32 = new BufferedReader(new InputStreamReader(r12, "UTF-8"));     // Catch: Throwable -> L5 zzacn -> L7 IOException -> L9 SocketTimeoutException -> L33
    L40:
        String r13 = r32.readLine();     // Catch: Throwable -> L17
        if (r13 == null) goto L19;
        r22.append(r13);     // Catch: Throwable -> L17
        goto L40
    L19:
        r32.close();     // Catch: Throwable -> L5 zzacn -> L7 IOException -> L9 SocketTimeoutException -> L33
        String r14 = r22.toString();     // Catch: Throwable -> L5 zzacn -> L7 IOException -> L9 SocketTimeoutException -> L33
        if (zza(r02) == true) goto L22;
        r7.zza((String) zzaex.zza(r14, String.class));     // Catch: Throwable -> L5 zzacn -> L7 IOException -> L9 SocketTimeoutException -> L33
    L23:
        r6.disconnect();
        return;
    L22:
        r7.zza((zzaez) zzaex.zza(r14, r8));     // Catch: Throwable -> L5 zzacn -> L7 IOException -> L9 SocketTimeoutException -> L33
    L17:
        th = move-exception;
        r32.close();     // Catch: Throwable -> L27
    L29:
        throw th;     // Catch: Throwable -> L5 zzacn -> L7 IOException -> L9 SocketTimeoutException -> L33
    L27:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Throwable -> L5 zzacn -> L7 IOException -> L9 SocketTimeoutException -> L33
        goto L29
    L11:
        r12 = r6.getErrorStream();     // Catch: Throwable -> L5 zzacn -> L7 IOException -> L9 SocketTimeoutException -> L33
    L5:
        th = move-exception;
        r6.disconnect();
        throw th;
    L7:
        e = e;
    L30:
        r7.zza(e.getMessage());     // Catch: Throwable -> L5
        r6.disconnect();
        return;
    L33:
        r7.zza("TIMEOUT");     // Catch: Throwable -> L5
        r6.disconnect();
        return;
    L9:
        e = e;
        goto L30
    }

    public static void zza(String r12, zzafv<?> r22, Type r32, zzafe r42) {
        HttpURLConnection r13 = (HttpURLConnection) new URL(r12).openConnection();     // Catch: IOException -> L4 UnknownHostException -> L7 SocketTimeoutException -> L9
        r13.setConnectTimeout(60000);     // Catch: IOException -> L4 UnknownHostException -> L7 SocketTimeoutException -> L9
        r42.zza(r13);     // Catch: IOException -> L4 UnknownHostException -> L7 SocketTimeoutException -> L9
        zza(r13, r22, r32);     // Catch: IOException -> L4 UnknownHostException -> L7 SocketTimeoutException -> L9
        return;
    L9:
        r22.zza("TIMEOUT");
        return;
    L7:
        r22.zza("<<Network Error>>");
        return;
    L4:
        e = move-exception;
        r22.zza(e.getMessage());
    }

    public static void zza(String r22, zzafa r32, zzafv<?> r42, Type r52, zzafe r6) {
        I.g(r32);     // Catch: NullPointerException -> L6 JSONException -> L8 IOException -> L10 UnknownHostException -> L20 SocketTimeoutException -> L22
        HttpURLConnection r23 = (HttpURLConnection) new URL(r22).openConnection();     // Catch: NullPointerException -> L6 JSONException -> L8 IOException -> L10 UnknownHostException -> L20 SocketTimeoutException -> L22
        r23.setDoOutput(true);     // Catch: NullPointerException -> L6 JSONException -> L8 IOException -> L10 UnknownHostException -> L20 SocketTimeoutException -> L22
        byte[] r33 = r32.zza().getBytes(Charset.defaultCharset());     // Catch: NullPointerException -> L6 JSONException -> L8 IOException -> L10 UnknownHostException -> L20 SocketTimeoutException -> L22
        r23.setFixedLengthStreamingMode(r33.length);     // Catch: NullPointerException -> L6 JSONException -> L8 IOException -> L10 UnknownHostException -> L20 SocketTimeoutException -> L22
        r23.setRequestProperty("Content-Type", "application/json");     // Catch: NullPointerException -> L6 JSONException -> L8 IOException -> L10 UnknownHostException -> L20 SocketTimeoutException -> L22
        r23.setConnectTimeout(60000);     // Catch: NullPointerException -> L6 JSONException -> L8 IOException -> L10 UnknownHostException -> L20 SocketTimeoutException -> L22
        r6.zza(r23);     // Catch: NullPointerException -> L6 JSONException -> L8 IOException -> L10 UnknownHostException -> L20 SocketTimeoutException -> L22
        BufferedOutputStream r62 = new BufferedOutputStream(r23.getOutputStream(), r33.length);     // Catch: NullPointerException -> L6 JSONException -> L8 IOException -> L10 UnknownHostException -> L20 SocketTimeoutException -> L22
        r62.write(r33, 0, r33.length);     // Catch: Throwable -> L12
        r62.close();     // Catch: NullPointerException -> L6 JSONException -> L8 IOException -> L10 UnknownHostException -> L20 SocketTimeoutException -> L22
        zza(r23, r42, r52);     // Catch: NullPointerException -> L6 JSONException -> L8 IOException -> L10 UnknownHostException -> L20 SocketTimeoutException -> L22
        return;
    L12:
        th = move-exception;
        r62.close();     // Catch: Throwable -> L15
    L17:
        throw th;     // Catch: NullPointerException -> L6 JSONException -> L8 IOException -> L10 UnknownHostException -> L20 SocketTimeoutException -> L22
    L15:
        th = move-exception;
        th.addSuppressed(th);     // Catch: NullPointerException -> L6 JSONException -> L8 IOException -> L10 UnknownHostException -> L20 SocketTimeoutException -> L22
    L22:
        r42.zza("TIMEOUT");
        return;
    L10:
        e = e;
    L18:
        r42.zza(e.getMessage());
        return;
    L6:
        e = e;
    L20:
        r42.zza("<<Network Error>>");
        return;
    L8:
        e = e;
        goto L18
    }
}
