package o;

import android.view.View;
import android.widget.AbsListView;
import android.widget.AdapterView;
import java.lang.reflect.Method;

/* renamed from: o.r0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1467r0 {

    /* renamed from: a, reason: collision with root package name */
    public static final Method f13899a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final Method f13900b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final Method f13901c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final boolean f13902d = false;

    static {
        Class r52 = Integer.TYPE;     // Catch: NoSuchMethodException -> L5
        Class r7 = Float.TYPE;     // Catch: NoSuchMethodException -> L5
        Method r32 = AbsListView.class.getDeclaredMethod("positionSelector", new Class[]{r52, View.class, Boolean.TYPE, r7, r7});     // Catch: NoSuchMethodException -> L5
        f13899a = r32;     // Catch: NoSuchMethodException -> L5
        r32.setAccessible(true);     // Catch: NoSuchMethodException -> L5
        Method r33 = AdapterView.class.getDeclaredMethod("setSelectedPositionInt", new Class[]{r52});     // Catch: NoSuchMethodException -> L5
        f13900b = r33;     // Catch: NoSuchMethodException -> L5
        r33.setAccessible(true);     // Catch: NoSuchMethodException -> L5
        Method r02 = AdapterView.class.getDeclaredMethod("setNextSelectedPositionInt", new Class[]{r52});     // Catch: NoSuchMethodException -> L5
        f13901c = r02;     // Catch: NoSuchMethodException -> L5
        r02.setAccessible(true);     // Catch: NoSuchMethodException -> L5
        f13902d = true;     // Catch: NoSuchMethodException -> L5
        return;
    L5:
        e = move-exception;
        e.printStackTrace();
    }
}
