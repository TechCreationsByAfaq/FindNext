package com.google.android.gms.internal.p002firebaseauthapi;

import f5.f;
import java.lang.reflect.Type;

/* loaded from: classes.dex */
public class zzaex {
    private zzaex() {
    }

    public static Object zza(String r42, Type r52) {
        if (r52 != String.class) goto L15;
        zzagt r53 = (zzagt) new zzagt().zza(r42);     // Catch: Exception -> L8
        if (r53.zzb() == false) goto L11;
        return r53.zza();
    L11:
        throw new zzacn("No error message: " + r42);     // Catch: Exception -> L8
    L8:
        e = move-exception;
        throw new zzacn(f.r("Json conversion failed! ", e.getMessage()), e);
    L15:
        if (r52 != Void.class) goto L29;
        return null;
    L29:
        return ((zzaez) ((Class) r52).getConstructor(new Class[0]).newInstance(new Object[0])).zza(r42);
    L21:
        e = move-exception;
        throw new zzacn(f.r("Json conversion failed! ", e.getMessage()), e);
    L24:
        e = move-exception;
        throw new zzacn("Instantiation of JsonResponse failed! ".concat(String.valueOf(r52)), e);
    }
}
