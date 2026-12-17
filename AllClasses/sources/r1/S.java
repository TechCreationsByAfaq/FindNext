package r1;

import android.R;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.util.TypedValue;
import android.view.ViewConfiguration;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public abstract class S {

    /* renamed from: a, reason: collision with root package name */
    public static final Method f15279a = null;

    static {
        if (Build.VERSION.SDK_INT != 25) goto L10;
        f15279a = ViewConfiguration.class.getDeclaredMethod("getScaledScrollFactor", new Class[0]);     // Catch: Exception -> L6
        return;
    L6:
        Log.i("ViewConfigCompat", "Could not find method getScaledScrollFactor() on ViewConfiguration");
        return;
    }

    public static float a(ViewConfiguration r32, Context r42) {
        if (Build.VERSION.SDK_INT >= 25) goto L5;
    L11:
        TypedValue r33 = new TypedValue();
        if (r42.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, r33, true) == true) goto L14;
        return 0.0f;
    L14:
        return r33.getDimension(r42.getResources().getDisplayMetrics());
    L5:
        if (f15279a == null) goto L11;
        return ((Integer) r0.invoke(r32, new Object[0])).intValue();
    L10:
        Log.i("ViewConfigCompat", "Could not find method getScaledScrollFactor() on ViewConfiguration");
        goto L11
    }
}
