package com.google.android.recaptcha.internal;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class zzkm {
    private static final Map zza = null;

    static {
        LinkedHashMap r02 = new LinkedHashMap(16);
        LinkedHashMap r22 = new LinkedHashMap(16);
        zzb(r02, r22, Boolean.TYPE, Boolean.class);
        zzb(r02, r22, Byte.TYPE, Byte.class);
        zzb(r02, r22, Character.TYPE, Character.class);
        zzb(r02, r22, Double.TYPE, Double.class);
        zzb(r02, r22, Float.TYPE, Float.class);
        zzb(r02, r22, Integer.TYPE, Integer.class);
        zzb(r02, r22, Long.TYPE, Long.class);
        zzb(r02, r22, Short.TYPE, Short.class);
        zzb(r02, r22, Void.TYPE, Void.class);
        zza = Collections.unmodifiableMap(r02);
        Collections.unmodifiableMap(r22);
    }

    public static Class zza(Class r12) {
        r12.getClass();
        Class r02 = (Class) zza.get(r12);
        if (r02 != null) goto L5;
        return r12;
    L5:
        return r02;
    }

    private static void zzb(Map r02, Map r12, Class r22, Class r32) {
        r02.put(r22, r32);
        r12.put(r32, r22);
    }
}
