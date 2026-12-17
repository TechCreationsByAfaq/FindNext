package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public final class zzox {
    private static final zzox zza = null;
    private final Map<String, zzcb> zzb;

    static {
        zza = new zzox();
    }

    public zzox() {
        this.zzb = new HashMap();
    }

    public static zzox zza() {
        return zza;
    }

    private final synchronized void zza(String r52, zzcb r6) {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (this.zzb.containsKey(r52) == true) goto L6;
        this.zzb.put(r52, r6);     // Catch: Throwable -> L11
        monitor-exit(this);
        return;
    L6:
        if (this.zzb.get(r52).equals(r6) == false) goto L10;
        monitor-exit(this);
        return;
    L10:
        throw new GeneralSecurityException("Parameters object with name " + r52 + " already exists (" + String.valueOf(this.zzb.get(r52)) + "), cannot insert " + String.valueOf(r6));     // Catch: Throwable -> L11
    }

    public final synchronized void zza(Map<String, zzcb> r32) {
        monitor-enter(this);
        Iterator<Map.Entry<String, zzcb>> r33 = r32.entrySet().iterator();     // Catch: Throwable -> L8
    L4:
        if (r33.hasNext() == false) goto L10;
        Map.Entry<String, zzcb> r02 = r33.next();     // Catch: Throwable -> L8
        zza(r02.getKey(), r02.getValue());     // Catch: Throwable -> L8
        goto L4
    L10:
        monitor-exit(this);
        return;
    L8:
        th = move-exception;
        throw th;
    }
}
