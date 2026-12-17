package com.google.gson.internal;

import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public abstract class UnsafeAllocator {
    public static final UnsafeAllocator INSTANCE = null;

    static {
        INSTANCE = create();
    }

    public UnsafeAllocator() {
    }

    public static /* synthetic */ void access$000(Class r02) {
        assertInstantiable(r02);
    }

    private static void assertInstantiable(Class<?> r22) {
        String r23 = ConstructorConstructor.checkInstantiable(r22);
        if (r23 != null) goto L6;
        return;
    L6:
        throw new AssertionError("UnsafeAllocator is used for non-instantiable type: ".concat(r23));
    }

    private static UnsafeAllocator create() {
        Class<?> r7 = Class.forName("sun.misc.Unsafe");     // Catch: Exception -> L5
        Field r8 = r7.getDeclaredField("theUnsafe");     // Catch: Exception -> L5
        r8.setAccessible(true);     // Catch: Exception -> L5
        final Object r82 = r8.get(null);     // Catch: Exception -> L5
        final Method r72 = r7.getMethod("allocateInstance", new Class[]{Class.class});     // Catch: Exception -> L5
        return new AnonymousClass1(r72, r82);
    L5:
        Method r73 = ObjectStreamClass.class.getDeclaredMethod("getConstructorId", new Class[]{Class.class});     // Catch: Exception -> L7
        r73.setAccessible(true);     // Catch: Exception -> L7
        final int r6 = ((Integer) r73.invoke(null, new Object[]{Object.class})).intValue();     // Catch: Exception -> L7
        final Method r42 = ObjectStreamClass.class.getDeclaredMethod("newInstance", new Class[]{Class.class, Integer.TYPE});     // Catch: Exception -> L7
        r42.setAccessible(true);     // Catch: Exception -> L7
        return new AnonymousClass2(r42, r6);
    L7:
        final Method r02 = ObjectInputStream.class.getDeclaredMethod("newInstance", new Class[]{Class.class, Class.class});     // Catch: Exception -> L9
        r02.setAccessible(true);     // Catch: Exception -> L9
        return new AnonymousClass3(r02);
    L10:
        return new AnonymousClass4();
    }

    public abstract <T> T newInstance(Class<T> r12);
}
