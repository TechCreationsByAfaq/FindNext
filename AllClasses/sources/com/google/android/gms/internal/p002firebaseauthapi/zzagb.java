package com.google.android.gms.internal.p002firebaseauthapi;

import android.app.Activity;
import i3.t;
import java.util.Map;
import java.util.concurrent.Executor;
import r.C1596e;

/* loaded from: classes.dex */
public final class zzagb {
    private static final Map<String, zzagd> zza = null;

    static {
        zza = new C1596e(0);
    }

    public static t zza(String r02, t r12, zzaff r22) {
        zza(r02, r22);
        return new zzaga(r12, r02);
    }

    public static /* synthetic */ void zza(String r12) {
        zza.remove(r12);
    }

    public static void zza() {
        zza.clear();
    }

    private static void zza(String r42, zzaff r52) {
        zza.put(r42, new zzagd(r52, System.currentTimeMillis()));
    }

    public static boolean zza(String r8, t r9, Activity r10, Executor r11) {
        Map<String, zzagd> r02 = zza;
        if (r02.containsKey(r8) == false) goto L13;
        zzagd r03 = r02.get(r8);
        if ((System.currentTimeMillis() - r03.zzb) >= 120000) goto L11;
        zzaff r04 = r03.zza;
        if (r04 == null) goto L15;
        r04.zza(r9, r10, r11, r8);
        return true;
    L15:
        return true;
    L11:
        zza(r8, null);
        return false;
    L13:
        zza(r8, null);
        return false;
    }
}
