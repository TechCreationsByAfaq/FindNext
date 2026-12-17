package androidx.lifecycle;

import android.app.Application;
import java.lang.reflect.Constructor;
import java.util.Arrays;
import java.util.List;
import p5.AbstractC1544j;
import p5.AbstractC1546l;

/* loaded from: classes.dex */
public abstract class W {

    /* renamed from: a, reason: collision with root package name */
    public static final List f9377a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final List f9378b = null;

    static {
        f9377a = AbstractC1546l.e0(new Class[]{Application.class, O.class});
        f9378b = v0.c.W(O.class);
    }

    public static final Constructor a(List r6, Class r7) {
        kotlin.jvm.internal.l.g(r6, "signature");
        Constructor<?>[] r02 = r7.getConstructors();
        kotlin.jvm.internal.l.f(r02, "modelClass.constructors");
        int r12 = r02.length;
        int r22 = 0;
    L3:
        if (r22 >= r12) goto L15;
        Constructor<?> r32 = r02[r22];
        Class<?>[] r42 = r32.getParameterTypes();
        kotlin.jvm.internal.l.f(r42, "constructor.parameterTypes");
        List r43 = AbstractC1544j.k0(r42);
        if (r6.equals(r43) == true) goto L6;
        if (r6.size() != r43.size()) goto L14;
        if (r43.containsAll(r6) == false) goto L14;
        throw new UnsupportedOperationException("Class " + r7.getSimpleName() + " must have parameters in the proper order: " + r6);
    L14:
        r22 = r22 + 1;
        goto L3
    L6:
        return r32;
    L15:
        return null;
    }

    public static final X b(Class r22, Constructor r32, Object... r42) {
        return (X) r32.newInstance(Arrays.copyOf(r42, r42.length));
    L8:
        e = move-exception;
        throw new RuntimeException("Failed to access " + r22, e);
    L6:
        e = move-exception;
        throw new RuntimeException("A " + r22 + " cannot be instantiated.", e);
    L4:
        e = move-exception;
        throw new RuntimeException("An exception happened in constructor of " + r22, e.getCause());
    }
}
