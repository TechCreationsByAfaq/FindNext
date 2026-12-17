package g1;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import android.util.Xml;
import android.view.Display;
import android.view.WindowManager;
import f1.AbstractC1109e;
import f1.y;
import i1.AbstractC1186c;
import i1.AbstractC1193j;
import i1.AbstractC1196m;
import i1.C1194k;
import i1.C1195l;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.concurrent.Executor;
import n1.i;
import n1.l;
import org.xmlpull.v1.XmlPullParser;

/* renamed from: g1.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1126h {
    private static final String DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION_SUFFIX = ".DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION";
    public static final int RECEIVER_EXPORTED = 2;
    public static final int RECEIVER_NOT_EXPORTED = 4;
    public static final int RECEIVER_VISIBLE_TO_INSTANT_APPS = 1;
    private static final String TAG = "ContextCompat";
    private static final Object sSync = null;

    static {
        sSync = new Object();
    }

    public static int checkSelfPermission(Context r22, String r32) {
        if (r32 == null) goto L15;
        if (Build.VERSION.SDK_INT >= 33) goto L13;
        if (TextUtils.equals("android.permission.POST_NOTIFICATIONS", r32) == false) goto L13;
        if (new y(r22).a() == false) goto L10;
        return 0;
    L10:
        return -1;
    L13:
        return r22.checkPermission(r32, Process.myPid(), Process.myUid());
    L15:
        throw new NullPointerException("permission must be non-null");
    }

    public static Context createAttributionContext(Context r22, String r32) {
        if (Build.VERSION.SDK_INT >= 30) goto L5;
        return r22;
    L5:
        return AbstractC1124f.a(r22, r32);
    }

    public static Context createDeviceProtectedStorageContext(Context r22) {
        if (Build.VERSION.SDK_INT >= 24) goto L5;
        return null;
    L5:
        return AbstractC1121c.a(r22);
    }

    public static String getAttributionTag(Context r22) {
        if (Build.VERSION.SDK_INT >= 30) goto L5;
        return null;
    L5:
        return AbstractC1124f.b(r22);
    }

    public static File getCodeCacheDir(Context r02) {
        return AbstractC1119a.a(r02);
    }

    public static int getColor(Context r02, int r12) {
        return AbstractC1120b.a(r02, r12);
    }

    public static ColorStateList getColorStateList(Context r8, int r9) {
        Resources r02 = r8.getResources();
        Resources.Theme r82 = r8.getTheme();
        C1195l r12 = new C1195l(r02, r82);
        Object r22 = AbstractC1196m.f12520c;
        monitor-enter(r22);
        SparseArray r32 = (SparseArray) AbstractC1196m.f12519b.get(r12);     // Catch: Throwable -> L16
        ColorStateList r42 = null;
        if (r32 != null) goto L7;
    L25:
        monitor-exit(r22);     // Catch: Throwable -> L16
        ColorStateList r33 = null;
    L27:
        if (r33 != null) goto L52;
        ThreadLocal r23 = AbstractC1196m.f12518a;
        TypedValue r34 = (TypedValue) r23.get();
        if (r34 != null) goto L32;
        r34 = new TypedValue();
        r23.set(r34);
    L32:
        r02.getValue(r9, r34, true);
        int r24 = r34.type;
        if (r24 < 28) goto L48;
        if (r24 > 31) goto L48;
    L42:
        if (r42 == null) goto L45;
        AbstractC1196m.a(r12, r9, r42, r82);
        return r42;
    L45:
        return AbstractC1193j.b(r02, r9, r82);
    L48:
        r42 = AbstractC1186c.a(r02, r02.getXml(r9), r82);     // Catch: Exception -> L40
    L40:
        e = move-exception;
        Log.w("ResourcesCompat", "Failed to inflate ColorStateList, leaving it to the framework", e);
        goto L42
    L52:
        return r33;
    L7:
        if (r32.size() <= 0) goto L25;
        C1194k r52 = (C1194k) r32.get(r9);     // Catch: Throwable -> L16
        if (r52 == null) goto L25;
        if (r52.f12514b.equals(r02.getConfiguration()) == false) goto L24;
        if (r82 == null) goto L14;
    L18:
        if (r82 == null) goto L24;
        if (r52.f12515c != r82.hashCode()) goto L24;
    L21:
        r33 = r52.f12513a;     // Catch: Throwable -> L16
        monitor-exit(r22);     // Catch: Throwable -> L16
        goto L27
    L14:
        if (r52.f12515c == 0) goto L21;
    L24:
        r32.remove(r9);     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        throw th;
    }

    public static Context getContextForLanguage(Context r8) {
        if (Build.VERSION.SDK_INT < 33) goto L8;
        Object r02 = r8.getSystemService("locale");
        if (r02 == null) goto L7;
        i r12 = new i(new l(f1.i.a(r02)));
    L48:
        int r03 = Build.VERSION.SDK_INT;
        if (r03 <= 32) goto L51;
        return r8;
    L51:
        if (r12.f13610a.isEmpty() == true) goto L83;
        Configuration r22 = new Configuration(r8.getResources().getConfiguration());
        if (r03 < 24) goto L56;
        n1.e.b(r22, r12);
    L59:
        return r8.createConfigurationContext(r22);
    L56:
        if (r12.f13610a.isEmpty() == true) goto L59;
        r22.setLocale(r12.f13610a.get(0));
        goto L59
    L83:
        return r8;
    L7:
        r12 = i.f13609b;
        goto L48
    L8:
        Object r04 = AbstractC1109e.f11905a;
        monitor-enter(r04);
        String r13 = "";
        FileInputStream r23 = r8.openFileInput("androidx.appcompat.app.AppCompatDelegate.application_locales_record_file");     // Catch: Throwable -> L32 FileNotFoundException -> L46
        XmlPullParser r32 = Xml.newPullParser();     // Catch: Throwable -> L20 Throwable -> L34
        r32.setInput(r23, "UTF-8");     // Catch: Throwable -> L20 Throwable -> L34
        int r42 = r32.getDepth();     // Catch: Throwable -> L20 Throwable -> L34
    L13:
        int r52 = r32.next();     // Catch: Throwable -> L20 Throwable -> L34
        if (r52 == 1) goto L29;
        if (r52 == 3) goto L18;
    L22:
        if (r52 == 3) goto L13;
        if (r52 == 4) goto L13;
        if (r32.getName().equals("locales") == false) goto L13;
        r13 = r32.getAttributeValue(null, "application_locales");     // Catch: Throwable -> L20 Throwable -> L34
    L18:
        if (r32.getDepth() > r42) goto L22;
    L29:
        if (r23 == null) goto L38;
    L64:
        r23.close();     // Catch: Throwable -> L32 IOException -> L62
    L38:
        if (r13.isEmpty() == false) goto L41;
        r8.deleteFile("androidx.appcompat.app.AppCompatDelegate.application_locales_record_file");     // Catch: Throwable -> L32
    L41:
        monitor-exit(r04);     // Catch: Throwable -> L32
    L20:
        th = move-exception;
        if (r23 != null) goto L70;
    L45:
        throw th;     // Catch: Throwable -> L32
    L70:
        r23.close();     // Catch: Throwable -> L32 IOException -> L63
    L34:
        Log.w("AppLocalesStorageHelper", "Reading app Locales : Unable to parse through file :androidx.appcompat.app.AppCompatDelegate.application_locales_record_file");     // Catch: Throwable -> L20
        if (r23 == null) goto L38;
    L32:
        th = move-exception;
        throw th;
    L47:
        r12 = i.b(r13);
        goto L48
    }

    public static File getDataDir(Context r22) {
        if (Build.VERSION.SDK_INT >= 24) goto L5;
        String r23 = r22.getApplicationInfo().dataDir;
        if (r23 != null) goto L11;
        return null;
    L11:
        return new File(r23);
    L5:
        return AbstractC1121c.b(r22);
    }

    public static Display getDisplayOrDefault(Context r22) {
        if (Build.VERSION.SDK_INT < 30) goto L7;
        return AbstractC1124f.c(r22);
    L7:
        return ((WindowManager) r22.getSystemService("window")).getDefaultDisplay();
    }

    public static Drawable getDrawable(Context r02, int r12) {
        return AbstractC1119a.b(r02, r12);
    }

    public static File[] getExternalCacheDirs(Context r02) {
        return r02.getExternalCacheDirs();
    }

    public static File[] getExternalFilesDirs(Context r02, String r12) {
        return r02.getExternalFilesDirs(r12);
    }

    public static Executor getMainExecutor(Context r22) {
        if (Build.VERSION.SDK_INT < 28) goto L7;
        return AbstractC1123e.a(r22);
    L7:
        return new H2.a(new Handler(r22.getMainLooper()), 3);
    }

    public static File getNoBackupFilesDir(Context r02) {
        return AbstractC1119a.c(r02);
    }

    public static File[] getObbDirs(Context r02) {
        return r02.getObbDirs();
    }

    public static String getString(Context r02, int r12) {
        return getContextForLanguage(r02).getString(r12);
    }

    public static <T> T getSystemService(Context r02, Class<T> r12) {
        return (T) AbstractC1120b.b(r02, r12);
    }

    public static String getSystemServiceName(Context r02, Class<?> r12) {
        return AbstractC1120b.c(r02, r12);
    }

    public static boolean isDeviceProtectedStorage(Context r22) {
        if (Build.VERSION.SDK_INT >= 24) goto L5;
        return false;
    L5:
        return AbstractC1121c.c(r22);
    }

    public static String obtainAndCheckReceiverPermission(Context r32) {
        String r02 = r32.getPackageName() + DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION_SUFFIX;
        if (v0.c.x(r32, r02) != 0) goto L6;
        return r02;
    L6:
        throw new RuntimeException(f5.f.s("Permission ", r02, " is required by your application to receive broadcasts, please add it to your manifest"));
    }

    public static Intent registerReceiver(Context r6, BroadcastReceiver r7, IntentFilter r8, int r9) {
        return registerReceiver(r6, r7, r8, null, null, r9);
    }

    public static boolean startActivities(Context r12, Intent[] r22) {
        return startActivities(r12, r22, null);
    }

    public static void startActivity(Context r02, Intent r12, Bundle r22) {
        r02.startActivity(r12, r22);
    }

    public static void startForegroundService(Context r22, Intent r32) {
        if (Build.VERSION.SDK_INT < 26) goto L5;
        AbstractC1122d.b(r22, r32);
        return;
    L5:
        r22.startService(r32);
    }

    public static Intent registerReceiver(Context r6, BroadcastReceiver r7, IntentFilter r8, String r9, Handler r10, int r11) {
        int r02 = r11 & 1;
        if (r02 != 0) goto L5;
    L9:
        if (r02 == 0) goto L11;
        r11 = r11 | 2;
    L11:
        int r52 = r11;
        int r112 = r52 & 2;
        if (r112 == 0) goto L14;
    L18:
        if (r112 != 0) goto L20;
    L24:
        int r113 = Build.VERSION.SDK_INT;
        if (r113 < 33) goto L29;
        return AbstractC1125g.a(r6, r7, r8, r9, r10, r52);
    L29:
        if (r113 < 26) goto L33;
        return AbstractC1122d.a(r6, r7, r8, r9, r10, r52);
    L33:
        if ((r52 & 4) == 0) goto L38;
        if (r9 != null) goto L38;
        return r6.registerReceiver(r7, r8, obtainAndCheckReceiverPermission(r6), r10);
    L38:
        return r6.registerReceiver(r7, r8, r9, r10);
    L20:
        if ((r52 & 4) == 0) goto L24;
        throw new IllegalArgumentException("Cannot specify both RECEIVER_EXPORTED and RECEIVER_NOT_EXPORTED");
    L14:
        if ((r52 & 4) != 0) goto L18;
        throw new IllegalArgumentException("One of either RECEIVER_EXPORTED or RECEIVER_NOT_EXPORTED is required");
    L5:
        if ((r11 & 4) == 0) goto L9;
        throw new IllegalArgumentException("Cannot specify both RECEIVER_VISIBLE_TO_INSTANT_APPS and RECEIVER_NOT_EXPORTED");
    }

    public static boolean startActivities(Context r02, Intent[] r12, Bundle r22) {
        r02.startActivities(r12, r22);
        return true;
    }
}
