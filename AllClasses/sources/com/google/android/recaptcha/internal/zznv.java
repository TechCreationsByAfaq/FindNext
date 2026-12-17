package com.google.android.recaptcha.internal;

import java.util.List;

/* loaded from: classes.dex */
final class zznv {
    public zznv() {
    }

    public static final List zza(Object r22, long r32) {
        zznk r02 = (zznk) zzps.zzf(r22, r32);
        if (r02.zzc() == true) goto L10;
        int r12 = r02.size();
        if (r12 != 0) goto L7;
        int r13 = 10;
    L8:
        zznk r03 = r02.zzd(r13);
        zzps.zzs(r22, r32, r03);
        return r03;
    L7:
        r13 = r12 + r12;
        goto L8
    L10:
        return r02;
    }
}
