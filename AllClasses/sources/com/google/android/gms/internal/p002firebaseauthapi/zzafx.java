package com.google.android.gms.internal.p002firebaseauthapi;

import G2.b;
import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;
import com.google.android.gms.common.internal.I;

/* loaded from: classes.dex */
public final class zzafx {
    private final String zza;
    private final String zzb;

    public zzafx(Context r22) {
        this(r22, r22.getPackageName());
    }

    public final String zza() {
        return this.zzb;
    }

    public final String zzb() {
        return this.zza;
    }

    private zzafx(Context r42, String r52) {
        I.g(r42);
        I.e(r52);
        this.zza = r52;
        byte[] r43 = b.c(r42, r52);     // Catch: PackageManager.NameNotFoundException -> L9
        if (r43 != null) goto L7;
        Log.e("FBA-PackageInfo", "single cert required: " + r52);
        this.zzb = null;
        return;
    L7:
        this.zzb = b.a(r43);
        return;
    L9:
        Log.e("FBA-PackageInfo", "no pkg: " + r52);
        this.zzb = null;
    }
}
