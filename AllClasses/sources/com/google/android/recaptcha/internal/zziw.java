package com.google.android.recaptcha.internal;

import B5.a;
import android.app.Application;
import kotlin.jvm.internal.m;

/* loaded from: classes.dex */
public final class zziw extends m implements a {
    public static final zziw zza = null;

    static {
        zza = new zziw();
    }

    public zziw() {
        super(0);
    }

    @Override // B5.a
    public final Object invoke() {
        int r02 = zzav.zza;
        Object r03 = zzau.zza().zzb(735120228);
        if (r03 == null) goto L7;
        return (Application) r03;
    L7:
        throw new zzbd(zzbb.zzb, zzba.zzax, null);
    }
}
