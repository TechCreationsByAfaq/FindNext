package o;

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public abstract class y1 {

    /* renamed from: a, reason: collision with root package name */
    public static final Method f13982a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final boolean f13983b = false;

    static {
        if (Build.VERSION.SDK_INT < 27) goto L5;
        boolean r12 = true;
    L6:
        f13983b = r12;
        Method r02 = View.class.getDeclaredMethod("computeFitSystemWindows", new Class[]{Rect.class, Rect.class});     // Catch: NoSuchMethodException -> L11
        f13982a = r02;     // Catch: NoSuchMethodException -> L11
        if (r02.isAccessible() == true) goto L15;
        r02.setAccessible(true);     // Catch: NoSuchMethodException -> L11
        return;
    L15:
        return;
    L11:
        Log.d("ViewUtils", "Could not find method computeFitSystemWindows. Oh well.");
        return;
    L5:
        r12 = false;
        goto L6
    }

    public static boolean a(View r12) {
        WeakHashMap r02 = r1.N.f15274a;
        if (r12.getLayoutDirection() == 1) goto L7;
        return false;
    L7:
        return true;
    }
}
