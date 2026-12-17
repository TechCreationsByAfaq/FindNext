package E0;

import java.lang.reflect.Method;
import s5.InterfaceC1695i;

/* loaded from: classes.dex */
public final class K0 implements InterfaceC1695i, R0.c {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ K0 f1861a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final r1 f1862b = null;

    static {
        f1861a = new K0();
        f1862b = new r1();
    }

    public static final boolean a() {
        Class r32 = B.f1720E0;
        if (B.f1720E0 != null) goto L6;
        Class<?> r33 = Class.forName("android.os.SystemProperties");     // Catch: Exception -> L16
        B.f1720E0 = r33;     // Catch: Exception -> L16
        B.F0 = r33.getDeclaredMethod("getBoolean", new Class[]{String.class, Boolean.TYPE});     // Catch: Exception -> L16
    L6:
        Method r34 = B.F0;     // Catch: Exception -> L16
        Boolean r42 = null;
        if (r34 == null) goto L9;
        Object r02 = r34.invoke(null, new Object[]{"debug.layout", Boolean.FALSE});     // Catch: Exception -> L16
    L11:
        if ((r02 instanceof Boolean) == false) goto L13;
        r42 = (Boolean) r02;     // Catch: Exception -> L16
    L13:
        if (r42 == null) goto L19;
        return r42.booleanValue();
    L19:
        return false;
    L9:
        r02 = null;
    L20:
        return false;
    }
}
