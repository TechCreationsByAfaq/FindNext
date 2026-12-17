package com.google.android.recaptcha.internal;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.os.Build;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.l;
import o5.C1507g;
import p5.AbstractC1557w;
import p5.C1555u;

/* loaded from: classes.dex */
public final class zzbe {
    public zzbe() {
        new ConcurrentHashMap();
        zzb();
    }

    public static final Set zza(Context r32) {
        LinkedHashSet r02 = new LinkedHashSet();     // Catch: Exception -> L24
        Object r33 = r32.getSystemService("connectivity");     // Catch: Exception -> L24
        l.e(r33, "null cannot be cast to non-null type android.net.ConnectivityManager");     // Catch: Exception -> L24
        ConnectivityManager r34 = (ConnectivityManager) r33;     // Catch: Exception -> L24
        NetworkCapabilities r35 = r34.getNetworkCapabilities(r34.getActiveNetwork());     // Catch: Exception -> L24
        if (r35 != null) goto L5;
    L7:
        if (r35 != null) goto L9;
    L11:
        if (r35 != null) goto L13;
    L15:
        if (r35 != null) goto L17;
    L19:
        if (r35 != null) goto L21;
    L23:
        return r02;
    L21:
        if (r35.hasCapability(16) != true) goto L23;
        r02.add(zzqi.zzr);     // Catch: Exception -> L24
    L17:
        if (r35.hasTransport(3) != true) goto L19;
        r02.add(zzqi.zzP);     // Catch: Exception -> L24
        goto L19
    L13:
        if (r35.hasTransport(4) != true) goto L15;
        r02.add(zzqi.zzO);     // Catch: Exception -> L24
        goto L15
    L9:
        if (r35.hasTransport(0) != true) goto L11;
        r02.add(zzqi.zzN);     // Catch: Exception -> L24
        goto L11
    L5:
        if (r35.hasTransport(1) != true) goto L7;
        r02.add(zzqi.zzM);     // Catch: Exception -> L24
    L25:
        return C1555u.f14916a;
    }

    private static final Map zzb() {
        LinkedHashMap r02 = AbstractC1557w.a0(new C1507g[]{new C1507g(0, zzqi.zzb), new C1507g(1, zzqi.zzc), new C1507g(2, zzqi.zzd), new C1507g(3, zzqi.zze), new C1507g(4, zzqi.zzf), new C1507g(5, zzqi.zzg), new C1507g(6, zzqi.zzh), new C1507g(7, zzqi.zzi), new C1507g(8, zzqi.zzj), new C1507g(9, zzqi.zzk), new C1507g(10, zzqi.zzl), new C1507g(11, zzqi.zzm), new C1507g(12, zzqi.zzn), new C1507g(13, zzqi.zzo), new C1507g(14, zzqi.zzp), new C1507g(15, zzqi.zzq)});
        int r12 = Build.VERSION.SDK_INT;
        r02.put(17, zzqi.zzs);
        r02.put(16, zzqi.zzr);
        if (r12 < 28) goto L6;
        r02.put(18, zzqi.zzt);
        r02.put(19, zzqi.zzu);
        r02.put(20, zzqi.zzv);
        r02.put(21, zzqi.zzw);
    L6:
        if (r12 < 29) goto L9;
        r02.put(23, zzqi.zzy);
    L9:
        if (r12 < 30) goto L12;
        r02.put(25, zzqi.zzA);
    L12:
        if (r12 < 31) goto L15;
        r02.put(32, zzqi.zzH);
        r02.put(29, zzqi.zzE);
    L15:
        if (r12 < 33) goto L17;
        r02.put(35, zzqi.zzK);
        r02.put(34, zzqi.zzJ);
        r02.put(33, zzqi.zzI);
    L17:
        return r02;
    }
}
