package com.google.android.recaptcha.internal;

import L5.C0316u;
import L5.F;
import L5.I;
import com.google.android.gms.tasks.Task;

/* loaded from: classes.dex */
public final class zzbx {
    public static final I zza(Task r32) {
        final C0316u r02 = F.a();
        r32.addOnCompleteListener(zzbv.zza, new zzbu(r02));
        return new zzbw(r02);
    }
}
