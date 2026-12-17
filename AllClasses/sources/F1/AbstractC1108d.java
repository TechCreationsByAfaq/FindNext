package f1;

import android.app.Activity;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;

/* renamed from: f1.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1108d {

    /* renamed from: a, reason: collision with root package name */
    public static final Class f11899a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final Field f11900b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final Field f11901c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final Method f11902d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final Method f11903e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final Method f11904f = null;
    public static final Handler g = null;

    static {
        g = new Handler(Looper.getMainLooper());
        Method r6 = null;
        Class<?> r7 = Class.forName("android.app.ActivityThread");     // Catch: Throwable -> L5
    L6:
        f11899a = r7;
        Field r72 = Activity.class.getDeclaredField("mMainThread");     // Catch: Throwable -> L9
        r72.setAccessible(true);     // Catch: Throwable -> L9
    L10:
        f11900b = r72;
        Field r52 = Activity.class.getDeclaredField("mToken");     // Catch: Throwable -> L13
        r52.setAccessible(true);     // Catch: Throwable -> L13
    L14:
        f11901c = r52;
        Class r53 = f11899a;
        if (r53 != null) goto L45;
    L16:
        Method r54 = null;
    L18:
        f11902d = r54;
        Class r55 = f11899a;
        if (r55 != null) goto L39;
    L20:
        Method r56 = null;
    L22:
        f11903e = r56;
        Class r57 = f11899a;
        int r73 = Build.VERSION.SDK_INT;
        if (r73 != 26) goto L25;
    L26:
        if (r57 != null) goto L41;
    L30:
        f11904f = r6;
        return;
    L41:
        Class<?> r02 = Boolean.TYPE;     // Catch: Throwable -> L34
        Method r03 = r57.getDeclaredMethod("requestRelaunchActivity", new Class[]{IBinder.class, List.class, List.class, Integer.TYPE, r02, Configuration.class, Configuration.class, r02, r02});     // Catch: Throwable -> L34
        r03.setAccessible(true);     // Catch: Throwable -> L34
        r6 = r03;
        goto L30
    L25:
        if (r73 != 27) goto L30;
    L39:
        r56 = r55.getDeclaredMethod("performStopActivity", new Class[]{IBinder.class, Boolean.TYPE});     // Catch: Throwable -> L33
        r56.setAccessible(true);     // Catch: Throwable -> L33
    L45:
        r54 = r53.getDeclaredMethod("performStopActivity", new Class[]{IBinder.class, Boolean.TYPE, String.class});     // Catch: Throwable -> L32
        r54.setAccessible(true);     // Catch: Throwable -> L32
    L13:
        r52 = null;
    L9:
        r72 = null;
    L5:
        r7 = null;
        goto L6
    }
}
