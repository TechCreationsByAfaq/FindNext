package com.google.android.gms.internal.auth;

import B3.AbstractC0083h;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.StrictMode;
import android.util.Log;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import r.C1590H;

/* loaded from: classes.dex */
public final class zzcp {
    private static volatile zzdh zza;

    private zzcp() {
    }

    public static zzdh zza(Context r14) {
        monitor-enter(zzcp.class);
        zzdh r32 = zza;     // Catch: Throwable -> L11
        if (r32 != null) goto L76;
        String r33 = Build.TYPE;     // Catch: Throwable -> L11
        String r42 = Build.TAGS;     // Catch: Throwable -> L11
        if (r33.equals("eng") == true) goto L14;
        if (r33.equals("userdebug") == true) goto L14;
    L18:
        zzdh r142 = zzdh.zzc();     // Catch: Throwable -> L11
    L19:
        r32 = r142;
        zza = r32;     // Catch: Throwable -> L11
    L14:
        if (r42.contains("dev-keys") == true) goto L21;
        if (r42.contains("test-keys") == false) goto L18;
    L21:
        if (zzcc.zzb() == true) goto L23;
    L25:
        StrictMode.ThreadPolicy r34 = StrictMode.allowThreadDiskReads();     // Catch: Throwable -> L11
        StrictMode.allowThreadDiskWrites();     // Catch: Throwable -> L31
        File r43 = new File(r14.getDir("phenotype_hermetic", 0), "overrides.txt");     // Catch: Throwable -> L31 RuntimeException -> L34
    L29:
        if (r43.exists() == false) goto L33;
        zzdh r44 = zzdh.zzd(r43);     // Catch: Throwable -> L31
    L37:
        if (r44.zzb() == false) goto L71;
        File r45 = (File) r44.zza();     // Catch: Throwable -> L31
        BufferedReader r52 = new BufferedReader(new InputStreamReader(new FileInputStream(r45)));     // Catch: Throwable -> L31 IOException -> L62
        C1590H r6 = new C1590H(0);     // Catch: Throwable -> L46
        HashMap r7 = new HashMap();     // Catch: Throwable -> L46
    L41:
        String r8 = r52.readLine();     // Catch: Throwable -> L46
        if (r8 == null) goto L58;
        String[] r9 = r8.split(" ", 3);     // Catch: Throwable -> L46
        if (r9.length != 3) goto L45;
        String r10 = new String(r9[0]);     // Catch: Throwable -> L46
        String r82 = Uri.decode(new String(r9[1]));     // Catch: Throwable -> L46
        String r12 = (String) r7.get(r9[2]);     // Catch: Throwable -> L46
        if (r12 != null) goto L55;
        String r11 = new String(r9[2]);     // Catch: Throwable -> L46
        r12 = Uri.decode(r11);     // Catch: Throwable -> L46
        if (r12.length() < 1024) goto L53;
        if (r12 != r11) goto L55;
    L53:
        r7.put(r11, r12);     // Catch: Throwable -> L46
    L55:
        if (r6.containsKey(r10) == true) goto L57;
        r6.put(r10, new C1590H(0));     // Catch: Throwable -> L46
    L57:
        ((C1590H) r6.get(r10)).put(r82, r12);     // Catch: Throwable -> L46
        goto L41
    L45:
        Log.e("HermeticFileOverrides", "Invalid: " + r8);     // Catch: Throwable -> L46
        goto L41
    L58:
        Log.w("HermeticFileOverrides", "Parsed " + r45.toString() + " for Android package " + r14.getPackageName());     // Catch: Throwable -> L46
        zzci r143 = new zzci(r6);     // Catch: Throwable -> L46
        r52.close();     // Catch: Throwable -> L31 IOException -> L62
        r142 = zzdh.zzd(r143);     // Catch: Throwable -> L31
    L72:
        StrictMode.setThreadPolicy(r34);     // Catch: Throwable -> L11
    L46:
        th = move-exception;
        r52.close();     // Catch: Throwable -> L66
    L68:
        throw th;     // Catch: Throwable -> L31 IOException -> L62
    L66:
        th = move-exception;
        Throwable.class.getDeclaredMethod("addSuppressed", new Class[]{Throwable.class}).invoke(th, new Object[]{th});     // Catch: Throwable -> L31 Exception -> L80
    L62:
        e = move-exception;
        throw new RuntimeException(e);     // Catch: Throwable -> L31
    L71:
        r142 = zzdh.zzc();     // Catch: Throwable -> L31
        goto L72
    L33:
        r44 = zzdh.zzc();     // Catch: Throwable -> L31
    L34:
        e = move-exception;
        Log.e("HermeticFileOverrides", "no data dir", e);     // Catch: Throwable -> L31
        r44 = zzdh.zzc();     // Catch: Throwable -> L31
    L31:
        th = move-exception;
        StrictMode.setThreadPolicy(r34);     // Catch: Throwable -> L11
        throw th;     // Catch: Throwable -> L11
    L23:
        if (AbstractC0083h.A(r14) == true) goto L25;
        r14 = AbstractC0083h.e(r14);     // Catch: Throwable -> L11
    L76:
        monitor-exit(zzcp.class);     // Catch: Throwable -> L11
        return r32;
    L11:
        th = move-exception;
        throw th;
    }
}
