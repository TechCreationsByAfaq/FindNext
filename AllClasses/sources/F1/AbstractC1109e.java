package f1;

import android.app.Activity;
import android.content.ComponentName;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;

/* renamed from: f1.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1109e {

    /* renamed from: a, reason: collision with root package name */
    public static final Object f11905a = null;

    static {
        f11905a = new Object();
    }

    public static String a(Activity r42) {
        ComponentName r02 = r42.getComponentName();     // Catch: PackageManager.NameNotFoundException -> L24
        PackageManager r12 = r42.getPackageManager();     // Catch: PackageManager.NameNotFoundException -> L24
        int r22 = Build.VERSION.SDK_INT;     // Catch: PackageManager.NameNotFoundException -> L24
        if (r22 < 29) goto L6;
        int r23 = 269222528;
    L9:
        ActivityInfo r03 = r12.getActivityInfo(r02, r23);     // Catch: PackageManager.NameNotFoundException -> L24
        String r13 = r03.parentActivityName;     // Catch: PackageManager.NameNotFoundException -> L24
        if (r13 != null) goto L29;
        Bundle r04 = r03.metaData;     // Catch: PackageManager.NameNotFoundException -> L24
        if (r04 == null) goto L30;
        String r05 = r04.getString("android.support.PARENT_ACTIVITY");     // Catch: PackageManager.NameNotFoundException -> L24
        if (r05 != null) goto L19;
        return null;
    L19:
        if (r05.charAt(0) != '.') goto L23;
        return r42.getPackageName() + r05;
    L23:
        return r05;
    L30:
        return null;
    L29:
        return r13;
    L6:
        if (r22 < 24) goto L8;
        r23 = 787072;
        goto L9
    L8:
        r23 = 640;
    L24:
        e = move-exception;
        throw new IllegalArgumentException(e);
    }
}
