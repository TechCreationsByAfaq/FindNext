package com.google.android.gms.internal.p002firebaseauthapi;

import java.lang.reflect.Field;
import java.security.PrivilegedExceptionAction;
import sun.misc.Unsafe;

/* loaded from: classes.dex */
final class zzany implements PrivilegedExceptionAction<Unsafe> {
    public zzany() {
    }

    @Override // java.security.PrivilegedExceptionAction
    public final /* synthetic */ Unsafe run() {
        Field[] r12 = Unsafe.class.getDeclaredFields();
        int r22 = r12.length;
        int r32 = 0;
    L4:
        if (r32 >= r22) goto L10;
        Field r52 = r12[r32];
        r52.setAccessible(true);
        Object r42 = r52.get(null);
        if (Unsafe.class.isInstance(r42) == true) goto L8;
        r32 = r32 + 1;
        goto L4
    L8:
        return (Unsafe) Unsafe.class.cast(r42);
    L10:
        return null;
    }
}
