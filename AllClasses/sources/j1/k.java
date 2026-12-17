package j1;

import android.graphics.Typeface;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public final class k extends j {
    @Override // j1.j
    public final Typeface Z(Object r7) {
        Object r22 = Array.newInstance(this.f12684n, 1);     // Catch: InvocationTargetException -> L5 Throwable -> L7
        Array.set(r22, 0, r7);     // Catch: InvocationTargetException -> L5 Throwable -> L7
        return (Typeface) this.f12690t.invoke(null, new Object[]{r22, "sans-serif", -1, -1});
    L7:
        e = move-exception;
        throw new RuntimeException(e);
    }

    @Override // j1.j
    public final Method e0(Class r42) {
        Class r43 = Integer.TYPE;
        Method r44 = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", new Class[]{Array.newInstance(r42, 1).getClass(), String.class, r43, r43});
        r44.setAccessible(true);
        return r44;
    }
}
