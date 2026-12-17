package r1;

import android.util.Log;
import android.view.View;
import java.lang.reflect.Field;

/* loaded from: classes.dex */
public abstract class g0 {

    /* renamed from: a, reason: collision with root package name */
    public static final Field f15314a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final Field f15315b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final Field f15316c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final boolean f15317d = false;

    static {
        Field r02 = View.class.getDeclaredField("mAttachInfo");     // Catch: ReflectiveOperationException -> L4
        f15314a = r02;     // Catch: ReflectiveOperationException -> L4
        r02.setAccessible(true);     // Catch: ReflectiveOperationException -> L4
        Class<?> r03 = Class.forName("android.view.View$AttachInfo");     // Catch: ReflectiveOperationException -> L4
        Field r22 = r03.getDeclaredField("mStableInsets");     // Catch: ReflectiveOperationException -> L4
        f15315b = r22;     // Catch: ReflectiveOperationException -> L4
        r22.setAccessible(true);     // Catch: ReflectiveOperationException -> L4
        Field r04 = r03.getDeclaredField("mContentInsets");     // Catch: ReflectiveOperationException -> L4
        f15316c = r04;     // Catch: ReflectiveOperationException -> L4
        r04.setAccessible(true);     // Catch: ReflectiveOperationException -> L4
        f15317d = true;     // Catch: ReflectiveOperationException -> L4
        return;
    L4:
        e = move-exception;
        Log.w("WindowInsetsCompat", "Failed to get visible insets from AttachInfo " + e.getMessage(), e);
    }
}
