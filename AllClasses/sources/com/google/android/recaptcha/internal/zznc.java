package com.google.android.recaptcha.internal;

/* loaded from: classes.dex */
public final class zznc extends zzmm {
    final zznb zza;

    public zznc(zzoi r12, Object r22, zzoi r32, zznb r42, Class r52) {
        if (r12 == null) goto L11;
        if (r42.zzb == zzpw.zzk) goto L9;
        this.zza = r42;
        return;
    L9:
        throw new IllegalArgumentException("Null messageDefaultInstance");
    L11:
        throw new IllegalArgumentException("Null containingTypeDefaultInstance");
    }
}
