package com.google.android.gms.common;

import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.internal.I;
import com.neartrack.familygps.R;

/* loaded from: classes.dex */
public class d {
    public static final String GOOGLE_PLAY_SERVICES_PACKAGE = "com.google.android.gms";
    public static final int GOOGLE_PLAY_SERVICES_VERSION_CODE = 0;
    public static final String GOOGLE_PLAY_STORE_PACKAGE = "com.android.vending";
    static final String TRACKING_SOURCE_DIALOG = "d";
    static final String TRACKING_SOURCE_NOTIFICATION = "n";
    private static final d zza = null;

    static {
        int r02 = g.f10324e;
        GOOGLE_PLAY_SERVICES_VERSION_CODE = 12451000;
        zza = new d();
    }

    public static d getInstance() {
        return zza;
    }

    public void cancelAvailabilityErrorNotifications(Context r32) {
        if (g.f10320a.getAndSet(true) == true) goto L15;
        NotificationManager r33 = (NotificationManager) r32.getSystemService("notification");     // Catch: SecurityException -> L9
        if (r33 == null) goto L14;
        r33.cancel(10436);     // Catch: SecurityException -> L9
        return;
    L14:
        return;
    L9:
        e = move-exception;
        Log.d("GooglePlayServicesUtil", "Suppressing Security Exception %s in cancelAvailabilityErrorNotifications.", e);
        return;
    }

    public int getApkVersion(Context r32) {
        int r02 = g.f10324e;
        return r32.getPackageManager().getPackageInfo("com.google.android.gms", 0).versionCode;
    L5:
        Log.w("GooglePlayServicesUtil", "Google Play services is missing.");
        return 0;
    }

    @Deprecated
    public Intent getErrorResolutionIntent(int r22) {
        return getErrorResolutionIntent(null, r22, null);
    }

    public PendingIntent getErrorResolutionPendingIntent(Context r12, int r22, int r32, String r42) {
        Intent r23 = getErrorResolutionIntent(r12, r22, r42);
        if (r23 != null) goto L7;
        return null;
    L7:
        return PendingIntent.getActivity(r12, r32, r23, 201326592);
    }

    public int isGooglePlayServicesAvailable(Context r22) {
        return isGooglePlayServicesAvailable(r22, GOOGLE_PLAY_SERVICES_VERSION_CODE);
    }

    public boolean isPlayServicesPossiblyUpdating(Context r32, int r42) {
        int r02 = g.f10324e;
        if (r42 == 18) goto L10;
        if (r42 == 1) goto L9;
        return false;
    L9:
        return g.a(r32, "com.google.android.gms");
    L10:
        return true;
    }

    public boolean isPlayStorePossiblyUpdating(Context r22, int r32) {
        if (r32 == 9) goto L7;
        int r23 = g.f10324e;
        return false;
    L7:
        return g.a(r22, GOOGLE_PLAY_STORE_PACKAGE);
    }

    public boolean isUninstalledAppPossiblyUpdating(Context r12, String r22) {
        return g.a(r12, r22);
    }

    public void verifyGooglePlayServicesIsAvailable(Context r32, int r42) {
        int r02 = g.f10324e;
        int r43 = getInstance().isGooglePlayServicesAvailable(r32, r42);
        if (r43 == 0) goto L10;
        Intent r33 = getInstance().getErrorResolutionIntent(r32, r43, "e");
        StringBuilder r12 = new StringBuilder(String.valueOf(r43).length() + 46);
        r12.append("GooglePlayServices not available due to error ");
        r12.append(r43);
        Log.e("GooglePlayServicesUtil", r12.toString());
        if (r33 != null) goto L9;
        throw new e();
    L9:
        throw new f("Google Play Services not available");
    }

    public Intent getErrorResolutionIntent(Context r42, int r52, String r6) {
        if (r52 != 1) goto L5;
    L11:
        if (r42 != null) goto L13;
    L17:
        StringBuilder r53 = new StringBuilder("gcore_");
        r53.append(GOOGLE_PLAY_SERVICES_VERSION_CODE);
        r53.append("-");
        if (TextUtils.isEmpty(r6) == true) goto L20;
        r53.append(r6);
    L20:
        r53.append("-");
        if (r42 == null) goto L23;
        r53.append(r42.getPackageName());
    L23:
        r53.append("-");
        if (r42 != null) goto L32;
    L26:
        String r43 = r53.toString();
        Intent r54 = new Intent("android.intent.action.VIEW");
        Uri.Builder r62 = Uri.parse("market://details").buildUpon().appendQueryParameter("id", "com.google.android.gms");
        if (TextUtils.isEmpty(r43) == true) goto L29;
        r62.appendQueryParameter("pcampaignid", r43);
    L29:
        r54.setData(r62.build());
        r54.setPackage(GOOGLE_PLAY_STORE_PACKAGE);
        r54.addFlags(524288);
        return r54;
    L32:
        r53.append(I2.c.a(r42).B(0, r42.getPackageName()).versionCode);     // Catch: PackageManager.NameNotFoundException -> L31
        goto L26
    L13:
        if (G2.b.e(r42) == false) goto L17;
        Intent r44 = new Intent("com.google.android.clockwork.home.UPDATE_ANDROID_WEAR_ACTION");
        r44.setPackage("com.google.android.wearable.app");
        return r44;
    L5:
        if (r52 == 2) goto L11;
        if (r52 == 3) goto L9;
        return null;
    L9:
        Uri r45 = Uri.fromParts("package", "com.google.android.gms", null);
        Intent r55 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        r55.setData(r45);
        return r55;
    }

    public int isGooglePlayServicesAvailable(Context r10, int r11) {
        int r02 = g.f10324e;
        r10.getResources().getString(R.string.common_google_play_services_unknown_issue);     // Catch: Throwable -> L5
    L6:
        boolean r12 = true;
        if ("com.google.android.gms".equals(r10.getPackageName()) == true) goto L41;
        if (g.f10323d.get() == true) goto L41;
        Object r03 = I.f10354a;
        monitor-enter(r03);
    L17:
        th = move-exception;
        throw th;
    L14:
        if (I.f10355b == false) goto L19;
        monitor-exit(r03);     // Catch: Throwable -> L17
    L29:
        int r04 = I.f10356c;
        if (r04 == 0) goto L37;
        if (r04 == 12451000) goto L41;
        int r112 = GOOGLE_PLAY_SERVICES_VERSION_CODE;
        StringBuilder r22 = new StringBuilder(((String.valueOf(r112).length() + 104) + String.valueOf(r04).length()) + 194);
        r22.append("The meta-data tag in your app's AndroidManifest.xml does not have the right value.  Expected ");
        r22.append(r112);
        r22.append(" but found ");
        r22.append(r04);
        r22.append(".  You must have the following declaration within the <application> element:     <meta-data android:name=\"com.google.android.gms.version\" android:value=\"@integer/google_play_services_version\" />");
        throw new GooglePlayServicesIncorrectManifestValueException(r22.toString());
    L37:
        throw new GooglePlayServicesMissingManifestValueException();
    L19:
        I.f10355b = true;     // Catch: Throwable -> L17
        Bundle r23 = ((Context) I2.c.a(r10).f16851b).getPackageManager().getApplicationInfo(r10.getPackageName(), 128).metaData;     // Catch: Throwable -> L17 PackageManager.NameNotFoundException -> L26
        if (r23 != null) goto L24;
        monitor-exit(r03);     // Catch: Throwable -> L17
        goto L29
    L24:
        r23.getString("com.google.app.id");     // Catch: Throwable -> L17 PackageManager.NameNotFoundException -> L26
        I.f10356c = r23.getInt("com.google.android.gms.version");     // Catch: Throwable -> L17 PackageManager.NameNotFoundException -> L26
    L28:
        monitor-exit(r03);     // Catch: Throwable -> L17
        goto L29
    L26:
        e = move-exception;
        Log.wtf("MetadataValueReader", "This should never happen.", e);     // Catch: Throwable -> L17
    L41:
        if (G2.b.e(r10) == false) goto L43;
    L52:
        boolean r05 = false;
    L53:
        if (r11 < 0) goto L55;
        boolean r32 = true;
    L56:
        I.b(r32);
        String r33 = r10.getPackageName();
        PackageManager r42 = r10.getPackageManager();
        int r6 = 9;
        if (r05 == true) goto L113;
        PackageInfo r7 = null;
    L120:
    L103:
        Log.w("GooglePlayServicesUtil", String.valueOf(r33).concat(" requires Google Play services, but they are missing."));
    L98:
        r6 = 1;
    L105:
        if (r6 == 18) goto L110;
        if (r6 != 1) goto L109;
        r12 = g.a(r10, "com.google.android.gms");
        goto L110
    L109:
        r12 = false;
    L110:
        if (r12 == false) goto L112;
        return 18;
    L112:
        return r6;
    L67:
        if (Build.VERSION.SDK_INT < 28) goto L69;
        int r52 = 134217792;
    L70:
        PackageInfo r53 = r42.getPackageInfo("com.google.android.gms", r52);     // Catch: PackageManager.NameNotFoundException -> L103
        h.b(r10);
        if (h.c(r53, true) == true) goto L74;
        Log.w("GooglePlayServicesUtil", String.valueOf(r33).concat(" requires Google Play services, but their signature is invalid."));
        goto L105
    L74:
        if (r05 == false) goto L78;
        I.g(r7);
        if (h.c(r7, true) == true) goto L78;
        Log.w("GooglePlayServicesUtil", String.valueOf(r33).concat(" requires Google Play Store, but its signature is invalid."));
    L78:
        if (r05 == false) goto L83;
        if (r7 == null) goto L83;
        if (r7.signatures[0].equals(r53.signatures[0]) == true) goto L83;
        Log.w("GooglePlayServicesUtil", String.valueOf(r33).concat(" requires Google Play Store, but its signature doesn't match that of Google Play services."));
    L83:
        int r06 = r53.versionCode;
        int r62 = -1;
        if (r06 != (-1)) goto L86;
        int r72 = -1;
    L87:
        if (r11 == (-1)) goto L90;
        r62 = r11 / 1000;
    L90:
        if (r72 >= r62) goto L92;
        int r43 = String.valueOf(r33).length();
        StringBuilder r63 = new StringBuilder((((r43 + 49) + String.valueOf(r11).length()) + 11) + String.valueOf(r06).length());
        r63.append("Google Play services out of date for ");
        r63.append(r33);
        r63.append(".  Requires ");
        r63.append(r11);
        r63.append(" but found ");
        r63.append(r06);
        Log.w("GooglePlayServicesUtil", r63.toString());
        r6 = 2;
        goto L105
    L92:
        ApplicationInfo r113 = r53.applicationInfo;
        if (r113 != null) goto L100;
        r113 = r42.getApplicationInfo("com.google.android.gms", 0);     // Catch: PackageManager.NameNotFoundException -> L96
    L96:
        e = move-exception;
        Log.wtf("GooglePlayServicesUtil", String.valueOf(r33).concat(" requires Google Play services, but they're missing when getting application info."), e);
    L100:
        if (r113.enabled == true) goto L102;
        r6 = 3;
        goto L105
    L102:
        r6 = 0;
        goto L105
    L86:
        r72 = r06 / 1000;
        goto L87
    L69:
        r52 = 64;
        goto L70
    L113:
    L64:
        Log.w("GooglePlayServicesUtil", String.valueOf(r33).concat(" requires the Google Play Store, but it is missing."));
        goto L105
    L59:
        if (Build.VERSION.SDK_INT < 28) goto L61;
        int r73 = 134225984;
    L62:
        r7 = r42.getPackageInfo(GOOGLE_PLAY_STORE_PACKAGE, r73);     // Catch: PackageManager.NameNotFoundException -> L64
        goto L120
    L61:
        r73 = 8256;
        goto L62
    L55:
        r32 = false;
        goto L56
    L43:
        if (G2.b.f2712d != null) goto L50;
        if (G2.b.d() == false) goto L47;
        boolean r07 = r10.getPackageManager().hasSystemFeature("android.hardware.type.embedded");
    L48:
        G2.b.f2712d = Boolean.valueOf(r07);
        goto L50
    L47:
        r07 = r10.getPackageManager().hasSystemFeature("android.hardware.type.iot");
    L50:
        if (G2.b.f2712d.booleanValue() == true) goto L52;
        r05 = true;
    L5:
        Log.e("GooglePlayServicesUtil", "The Google Play services resources were not found. Check your project configuration to ensure that the resources are included.");
        goto L6
    }
}
