package M5;

import L5.A;
import L5.B;
import android.os.Build;
import java.lang.Thread;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import s5.AbstractC1687a;

/* loaded from: classes.dex */
public final class b extends AbstractC1687a implements B {
    private volatile Object _preHandler;

    public b() {
        super(A.f3529a);
        this._preHandler = this;
    }

    @Override // L5.B
    public final void k(Throwable r6) {
        int r02 = Build.VERSION.SDK_INT;
        if (26 <= r02) goto L5;
        return;
    L5:
        if (r02 >= 28) goto L29;
        Object r03 = this._preHandler;
        Thread.UncaughtExceptionHandler r22 = null;
        if (r03 == this) goto L26;
        Method r04 = (Method) r03;
    L16:
        if (r04 == null) goto L18;
        Object r05 = r04.invoke(null, new Object[0]);
    L20:
        if ((r05 instanceof Thread.UncaughtExceptionHandler) == false) goto L22;
        r22 = (Thread.UncaughtExceptionHandler) r05;
    L22:
        if (r22 == null) goto L30;
        r22.uncaughtException(Thread.currentThread(), r6);
        return;
    L30:
        return;
    L18:
        r05 = null;
        goto L20
    L26:
        r04 = Thread.class.getDeclaredMethod("getUncaughtExceptionPreHandler", new Class[0]);     // Catch: Throwable -> L25
        if (Modifier.isPublic(r04.getModifiers()) == false) goto L14;
        if (Modifier.isStatic(r04.getModifiers()) == false) goto L14;
    L15:
        this._preHandler = r04;
    L14:
        r04 = null;
        goto L15
    }
}
