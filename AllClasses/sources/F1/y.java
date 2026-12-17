package f1;

import android.app.AppOpsManager;
import android.app.NotificationManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import java.lang.reflect.Method;
import java.util.HashSet;

/* loaded from: classes.dex */
public final class y {

    /* renamed from: c, reason: collision with root package name */
    public static final Object f11942c = null;

    /* renamed from: d, reason: collision with root package name */
    public static String f11943d;

    /* renamed from: e, reason: collision with root package name */
    public static HashSet f11944e;

    /* renamed from: f, reason: collision with root package name */
    public static final Object f11945f = null;
    public static x g;

    /* renamed from: a, reason: collision with root package name */
    public final Context f11946a;

    /* renamed from: b, reason: collision with root package name */
    public final NotificationManager f11947b;

    static {
        f11942c = new Object();
        f11944e = new HashSet();
        f11945f = new Object();
    }

    public y(Context r22) {
        this.f11946a = r22;
        this.f11947b = (NotificationManager) r22.getSystemService("notification");
    }

    public final boolean a() {
        if (Build.VERSION.SDK_INT >= 24) goto L5;
        Context r52 = this.f11946a;
        AppOpsManager r42 = (AppOpsManager) r52.getSystemService("appops");
        ApplicationInfo r6 = r52.getApplicationInfo();
        String r53 = r52.getApplicationContext().getPackageName();
        int r62 = r6.uid;
        Class<?> r7 = Class.forName(AppOpsManager.class.getName());     // Catch: Throwable -> L11
        Class<?> r10 = Integer.TYPE;     // Catch: Throwable -> L11
        Method r8 = r7.getMethod("checkOpNoThrow", new Class[]{r10, r10, String.class});     // Catch: Throwable -> L11
        Integer r72 = (Integer) r7.getDeclaredField("OP_POST_NOTIFICATION").get(Integer.class);     // Catch: Throwable -> L11
        r72.intValue();     // Catch: Throwable -> L11
        if (((Integer) r8.invoke(r42, new Object[]{r72, Integer.valueOf(r62), r53})).intValue() == 0) goto L10;
        return false;
    L10:
        return true;
    L11:
        return true;
    L5:
        return t.a(this.f11947b);
    }
}
