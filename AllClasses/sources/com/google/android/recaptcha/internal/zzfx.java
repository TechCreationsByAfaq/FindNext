package com.google.android.recaptcha.internal;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import kotlin.jvm.internal.l;
import o5.C1514n;

/* loaded from: classes.dex */
public abstract class zzfx implements InvocationHandler {
    private final Object zza;

    public zzfx(Object r12) {
        this.zza = r12;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object r32, Method r42, Object[] r52) {
        if (l.c(r42.getName(), "toString") == false) goto L8;
        if (r42.getParameterTypes().length != 0) goto L8;
        return "Proxy@".concat(String.valueOf(Integer.toHexString(r32.hashCode())));
    L8:
        if (l.c(r42.getName(), "hashCode") == false) goto L13;
        if (r42.getParameterTypes().length != 0) goto L13;
        return Integer.valueOf(System.identityHashCode(r32));
    L13:
        if (l.c(r42.getName(), "equals") == true) goto L15;
    L30:
        boolean r33 = zza(r32, r42, r52);
        C1514n r53 = C1514n.f14137a;
        if (r33 == true) goto L34;
        return r53;
    L34:
        if (this.zza == null) goto L36;
    L38:
        Object r34 = this.zza;
        if (r34 == null) goto L47;
        if (l.c(zzkm.zza(r34.getClass()), zzkm.zza(r42.getReturnType())) == false) goto L47;
    L42:
        Object r35 = this.zza;
        if (r35 != null) goto L51;
        return r53;
    L51:
        return r35;
    L47:
        throw new IllegalArgumentException(this.zza + " cannot be returned from method with return type " + r42.getReturnType());
    L36:
        if (l.c(r42.getReturnType(), Void.TYPE) == false) goto L38;
    L15:
        if (r42.getParameterTypes().length == 0) goto L30;
        boolean r43 = false;
        if (r52 == null) goto L49;
        if (r52.length == 0) goto L49;
        Object r54 = r52[0];
        if (r54 == null) goto L25;
        int r55 = r54.hashCode();
    L27:
        if (r55 != r32.hashCode()) goto L49;
        r43 = true;
        goto L49
    L25:
        r55 = 0;
    L49:
        return Boolean.valueOf(r43);
    }

    public abstract boolean zza(Object r12, Method r22, Object[] r32);
}
