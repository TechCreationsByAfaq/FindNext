package com.google.android.recaptcha.internal;

/* loaded from: classes.dex */
final class zzod {
    public zzod() {
    }

    public static final boolean zza(Object r02) {
        if (((zzoc) r02).zze() == true) goto L6;
        return true;
    L6:
        return false;
    }

    public static final Object zzb(Object r12, Object r22) {
        zzoc r13 = (zzoc) r12;
        zzoc r23 = (zzoc) r22;
        if (r23.isEmpty() == false) goto L5;
    L8:
        return r13;
    L5:
        if (r13.zze() == true) goto L7;
        r13 = r13.zzb();
    L7:
        r13.zzd(r23);
        goto L8
    }
}
