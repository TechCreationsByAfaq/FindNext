package com.google.android.recaptcha.internal;

import android.os.Build;
import java.util.LinkedHashMap;
import java.util.Map;
import o5.C1507g;
import p5.AbstractC1557w;

/* loaded from: classes.dex */
public final class zzjb {
    public static final Map zza() {
        LinkedHashMap r02 = AbstractC1557w.a0(new C1507g[]{new C1507g(-4, zzba.zzo), new C1507g(-12, zzba.zzp), new C1507g(-6, zzba.zzk), new C1507g(-11, zzba.zzm), new C1507g(-13, zzba.zzq), new C1507g(-14, zzba.zzr), new C1507g(-2, zzba.zzl), new C1507g(-7, zzba.zzs), new C1507g(-5, zzba.zzt), new C1507g(-9, zzba.zzu), new C1507g(-8, zzba.zzE), new C1507g(-15, zzba.zzn), new C1507g(-1, zzba.zzv), new C1507g(-3, zzba.zzx), new C1507g(-10, zzba.zzy)});
        int r12 = Build.VERSION.SDK_INT;
        if (r12 < 26) goto L6;
        r02.put(-16, zzba.zzw);
    L6:
        if (r12 < 27) goto L9;
        r02.put(1, zzba.zzA);
        r02.put(2, zzba.zzB);
        r02.put(0, zzba.zzC);
        r02.put(3, zzba.zzD);
    L9:
        if (r12 < 29) goto L11;
        r02.put(4, zzba.zzz);
    L11:
        return r02;
    }
}
