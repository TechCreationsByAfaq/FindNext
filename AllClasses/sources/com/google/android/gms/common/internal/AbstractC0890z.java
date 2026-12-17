package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.Log;
import com.neartrack.familygps.R;
import java.util.Locale;
import r.C1590H;

/* renamed from: com.google.android.gms.common.internal.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0890z {

    /* renamed from: a, reason: collision with root package name */
    public static final C1590H f10451a = null;

    /* renamed from: b, reason: collision with root package name */
    public static Locale f10452b;

    static {
        f10451a = new C1590H(0);
    }

    public static String a(Context r42) {
        String r02 = r42.getPackageName();
        Context r12 = (Context) I2.c.a(r42).f16851b;     // Catch: Throwable -> L5
        return r12.getPackageManager().getApplicationLabel(r12.getPackageManager().getApplicationInfo(r02, 0)).toString();
    L5:
        String r43 = r42.getApplicationInfo().name;
        if (TextUtils.isEmpty(r43) == false) goto L8;
        return r02;
    L8:
        return r43;
    }

    public static String b(Context r52, int r6) {
        Resources r22 = r52.getResources();
        String r32 = a(r52);
        if (r6 == 1) goto L42;
        if (r6 == 2) goto L36;
        if (r6 == 3) goto L34;
        if (r6 == 5) goto L32;
        if (r6 == 7) goto L30;
        if (r6 == 9) goto L28;
        if (r6 == 20) goto L26;
        switch(r6) {
            case 16: goto L24;
            case 17: goto L22;
            case 18: goto L20;
            default: goto L18;
        };
    L18:
        return r22.getString(R.string.common_google_play_services_unknown_issue, new Object[]{r32});
    L20:
        return r22.getString(R.string.common_google_play_services_updating_text, new Object[]{r32});
    L22:
        return d(r52, "common_google_play_services_sign_in_failed_text", r32);
    L24:
        return d(r52, "common_google_play_services_api_unavailable_text", r32);
    L26:
        return d(r52, "common_google_play_services_restricted_profile_text", r32);
    L28:
        return r22.getString(R.string.common_google_play_services_unsupported_text, new Object[]{r32});
    L30:
        return d(r52, "common_google_play_services_network_error_text", r32);
    L32:
        return d(r52, "common_google_play_services_invalid_account_text", r32);
    L34:
        return r22.getString(R.string.common_google_play_services_enable_text, new Object[]{r32});
    L36:
        if (G2.b.e(r52) == false) goto L40;
        return r22.getString(R.string.common_google_play_services_wear_update_text);
    L40:
        return r22.getString(R.string.common_google_play_services_update_text, new Object[]{r32});
    L42:
        return r22.getString(R.string.common_google_play_services_install_text, new Object[]{r32});
    }

    public static String c(Context r32, int r42) {
        Resources r02 = r32.getResources();
        switch(r42) {
            case 1: goto L30;
            case 2: goto L28;
            case 3: goto L26;
            case 4: goto L24;
            case 5: goto L22;
            case 6: goto L24;
            case 7: goto L20;
            case 8: goto L18;
            case 9: goto L16;
            case 10: goto L14;
            case 11: goto L12;
            case 12: goto L4;
            case 13: goto L4;
            case 14: goto L4;
            case 15: goto L4;
            case 16: goto L10;
            case 17: goto L8;
            case 18: goto L24;
            case 19: goto L4;
            case 20: goto L6;
            default: goto L4;
        };
    L4:
        Log.e("GoogleApiAvailability", "Unexpected error code " + r42);
        return null;
    L6:
        Log.e("GoogleApiAvailability", "The current user profile is restricted and could not use authenticated features.");
        return e(r32, "common_google_play_services_restricted_profile_title");
    L8:
        Log.e("GoogleApiAvailability", "The specified account could not be signed in.");
        return e(r32, "common_google_play_services_sign_in_failed_title");
    L10:
        Log.e("GoogleApiAvailability", "One of the API components you attempted to connect to is not available.");
        return null;
    L12:
        Log.e("GoogleApiAvailability", "The application is not licensed to the user.");
        return null;
    L14:
        Log.e("GoogleApiAvailability", "Developer error occurred. Please see logs for detailed information");
        return null;
    L16:
        Log.e("GoogleApiAvailability", "Google Play services is invalid. Cannot recover.");
        return null;
    L18:
        Log.e("GoogleApiAvailability", "Internal error occurred. Please see logs for detailed information");
        return null;
    L20:
        Log.e("GoogleApiAvailability", "Network error occurred. Please retry request later.");
        return e(r32, "common_google_play_services_network_error_title");
    L22:
        Log.e("GoogleApiAvailability", "An invalid account was specified when connecting. Please provide a valid account.");
        return e(r32, "common_google_play_services_invalid_account_title");
    L24:
        return null;
    L26:
        return r02.getString(R.string.common_google_play_services_enable_title);
    L28:
        return r02.getString(R.string.common_google_play_services_update_title);
    L30:
        return r02.getString(R.string.common_google_play_services_install_title);
    }

    public static String d(Context r22, String r32, String r42) {
        Resources r02 = r22.getResources();
        String r23 = e(r22, r32);
        if (r23 != null) goto L6;
        r23 = r02.getString(R.string.common_google_play_services_unknown_issue);
    L6:
        return String.format(r02.getConfiguration().locale, r23, new Object[]{r42});
    }

    public static String e(Context r6, String r7) {
        C1590H r22 = f10451a;
        monitor-enter(r22);
        Locale r32 = K2.h.y(r6.getResources().getConfiguration()).f13610a.get(0);     // Catch: Throwable -> L7
        if (r32.equals(f10452b) == true) goto L9;
        r22.clear();     // Catch: Throwable -> L7
        f10452b = r32;     // Catch: Throwable -> L7
    L9:
        String r33 = (String) r22.get(r7);     // Catch: Throwable -> L7
        if (r33 == null) goto L13;
        monitor-exit(r22);     // Catch: Throwable -> L7
        return r33;
    L13:
        int r34 = com.google.android.gms.common.g.f10324e;     // Catch: Throwable -> L7
        Resources r62 = r6.getPackageManager().getResourcesForApplication("com.google.android.gms");     // Catch: Throwable -> L7 PackageManager.NameNotFoundException -> L17
    L18:
        if (r62 != null) goto L21;
        monitor-exit(r22);     // Catch: Throwable -> L7
        return null;
    L21:
        int r42 = r62.getIdentifier(r7, "string", "com.google.android.gms");     // Catch: Throwable -> L7
        if (r42 != 0) goto L26;
        Log.w("GoogleApiAvailability", "Missing resource: ".concat(r7));     // Catch: Throwable -> L7
        monitor-exit(r22);     // Catch: Throwable -> L7
        return null;
    L26:
        String r63 = r62.getString(r42);     // Catch: Throwable -> L7
        if (TextUtils.isEmpty(r63) == false) goto L31;
        Log.w("GoogleApiAvailability", "Got empty resource: ".concat(r7));     // Catch: Throwable -> L7
        monitor-exit(r22);     // Catch: Throwable -> L7
        return null;
    L31:
        f10451a.put(r7, r63);     // Catch: Throwable -> L7
        monitor-exit(r22);     // Catch: Throwable -> L7
        return r63;
    L17:
        r62 = null;
    L7:
        th = move-exception;
        throw th;
    }
}
