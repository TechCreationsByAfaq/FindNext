package com.google.android.recaptcha.internal;

import B5.c;
import kotlin.jvm.internal.j;

/* loaded from: classes.dex */
final /* synthetic */ class zzdz extends j implements c {
    public zzdz(Object r8) {
        super(1, 0, zzec.class, r8, "isRetriable", "isRetriable(Ljava/lang/Exception;)Z");
    }

    @Override // B5.c
    public final /* bridge */ /* synthetic */ Object invoke(Object r22) {
        zzec r02 = (zzec) this.receiver;
        return Boolean.valueOf(zzec.zzk(r02, (Exception) r22));
    }
}
