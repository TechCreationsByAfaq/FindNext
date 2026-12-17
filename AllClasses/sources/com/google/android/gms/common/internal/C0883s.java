package com.google.android.gms.common.internal;

import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.google.android.gms.common.internal.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0883s {

    /* renamed from: b, reason: collision with root package name */
    public static final C0879n f10427b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final C0883s f10428c = null;

    /* renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f10429a;

    static {
        f10427b = new C0879n("LibraryVersion", "");
        f10428c = new C0883s();
    }

    public C0883s() {
        this.f10429a = new ConcurrentHashMap();
    }

    public final String a(String r11) {
        C0879n r12 = f10427b;
        I.f(r11, "Please provide a valid libraryName");
        ConcurrentHashMap r52 = this.f10429a;
        if (r52.containsKey(r11) == true) goto L5;
        Properties r6 = new Properties();
        InputStream r7 = null;
        String r72 = null;
        r72 = null;
        r7 = null;
        InputStream r22 = C0883s.class.getResourceAsStream("/" + r11 + ".properties");     // Catch: IOException -> L29 Throwable -> L31
        if (r22 == null) goto L20;
        r6.load(r22);     // Catch: Throwable -> L16 IOException -> L18
        r72 = r6.getProperty("version", null);     // Catch: Throwable -> L16 IOException -> L18
        StringBuilder r8 = new StringBuilder((String.valueOf(r11).length() + 12) + String.valueOf(r72).length());     // Catch: Throwable -> L16 IOException -> L18
        r8.append(r11);     // Catch: Throwable -> L16 IOException -> L18
        r8.append(" version is ");     // Catch: Throwable -> L16 IOException -> L18
        r8.append(r72);     // Catch: Throwable -> L16 IOException -> L18
        String r32 = r8.toString();     // Catch: Throwable -> L16 IOException -> L18
        if (Log.isLoggable(r12.f10424a, 2) == false) goto L42;
        String r62 = r12.f10425b;     // Catch: Throwable -> L16 IOException -> L18
        if (r62 == null) goto L15;
        r32 = r62.concat(r32);     // Catch: Throwable -> L16 IOException -> L18
    L15:
        Log.v("LibraryVersion", r32);     // Catch: Throwable -> L16 IOException -> L18
    L42:
        if (r22 != null) goto L64;
    L44:
        if (r72 == null) goto L46;
    L53:
        r52.put(r11, r72);
        return r72;
    L46:
        if (Log.isLoggable(r12.f10424a, 3) == false) goto L52;
        String r23 = ".properties file is dropped during release process. Failure to read app version is expected during Google internal testing where locally-built libraries are used";
        String r13 = r12.f10425b;
        if (r13 == null) goto L51;
        r23 = r13.concat(".properties file is dropped during release process. Failure to read app version is expected during Google internal testing where locally-built libraries are used");
    L51:
        Log.d("LibraryVersion", r23);
    L52:
        r72 = "UNKNOWN";
        goto L53
    L64:
        r22.close();     // Catch: IOException -> L58
        goto L44
    L20:
        StringBuilder r63 = new StringBuilder(String.valueOf(r11).length() + 43);     // Catch: Throwable -> L16 IOException -> L18
        r63.append("Failed to get app version for libraryName: ");     // Catch: Throwable -> L16 IOException -> L18
        r63.append(r11);     // Catch: Throwable -> L16 IOException -> L18
        String r33 = r63.toString();     // Catch: Throwable -> L16 IOException -> L18
        if (Log.isLoggable(r12.f10424a, 5) == false) goto L42;
        String r64 = r12.f10425b;     // Catch: Throwable -> L16 IOException -> L18
        if (r64 == null) goto L26;
        r33 = r64.concat(r33);     // Catch: Throwable -> L16 IOException -> L18
    L26:
        Log.w("LibraryVersion", r33);     // Catch: Throwable -> L16 IOException -> L18
    L18:
        IOException e6 = e;
        r7 = r22;
        String r24 = null;
    L34:
        StringBuilder r82 = new StringBuilder(String.valueOf(r11).length() + 43);     // Catch: Throwable -> L31
        r82.append("Failed to get app version for libraryName: ");     // Catch: Throwable -> L31
        r82.append(r11);     // Catch: Throwable -> L31
        String r42 = r82.toString();     // Catch: Throwable -> L31
        if (Log.isLoggable(r12.f10424a, 6) == false) goto L41;
        String r65 = r12.f10425b;     // Catch: Throwable -> L31
        if (r65 == null) goto L40;
        r42 = r65.concat(r42);     // Catch: Throwable -> L31
    L40:
        Log.e("LibraryVersion", r42, e6);     // Catch: Throwable -> L31
    L41:
        InputStream r9 = r7;
        r72 = r24;
        r22 = r9;
    L16:
        th = th;
        r7 = r22;
    L55:
        if (r7 != null) goto L60;
    L57:
        throw th;
    L60:
        r7.close();     // Catch: IOException -> L59
    L29:
        e = move-exception;
        e6 = e;
        r24 = null;
    L31:
        th = th;
        goto L55
    L5:
        return (String) r52.get(r11);
    }
}
