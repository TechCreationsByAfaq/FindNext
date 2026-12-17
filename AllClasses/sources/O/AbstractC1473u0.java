package o;

import android.widget.AbsListView;
import java.lang.reflect.Field;

/* renamed from: o.u0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1473u0 {

    /* renamed from: a, reason: collision with root package name */
    public static final Field f13929a = null;

    static {
        Field r02 = null;
        r02 = AbsListView.class.getDeclaredField("mIsChildViewEnabled");     // Catch: NoSuchFieldException -> L5
        r02.setAccessible(true);     // Catch: NoSuchFieldException -> L5
    L7:
        f13929a = r02;
        return;
    L5:
        e = move-exception;
        e.printStackTrace();
        goto L7
    }
}
