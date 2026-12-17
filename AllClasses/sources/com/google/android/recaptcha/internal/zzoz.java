package com.google.android.recaptcha.internal;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
final class zzoz extends zzpe {
    public zzoz() {
        super(null);
    }

    @Override // com.google.android.recaptcha.internal.zzpe
    public final void zza() {
        if (zzj() == true) goto L12;
        int r02 = 0;
    L6:
        if (r02 >= zzc()) goto L8;
        ((zzms) ((zzpa) zzg(r02)).zza()).zzg();
        r02 = r02 + 1;
        goto L6
    L8:
        Iterator r03 = zzd().iterator();
    L10:
        if (r03.hasNext() == false) goto L12;
        ((zzms) ((Map.Entry) r03.next()).getKey()).zzg();
    L12:
        super.zza();
    }
}
