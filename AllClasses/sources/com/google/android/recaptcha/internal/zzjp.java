package com.google.android.recaptcha.internal;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
final class zzjp extends zzjk {
    final /* synthetic */ Iterable zza;
    final /* synthetic */ int zzb;

    public zzjp(Iterable r12, int r22) {
        this.zza = r12;
        this.zzb = r22;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        Iterable r02 = this.zza;
        if ((r02 instanceof List) == false) goto L6;
        List r03 = (List) r02;
        return r03.subList(Math.min(r03.size(), this.zzb), r03.size()).iterator();
    L6:
        int r12 = this.zzb;
        Iterator r04 = r02.iterator();
        r04.getClass();
        int r22 = 0;
        if (r12 < 0) goto L9;
        boolean r32 = true;
    L10:
        zzjf.zzb(r32, "numberToAdvance must be nonnegative");
    L11:
        if (r22 >= r12) goto L16;
        if (r04.hasNext() == false) goto L16;
        r04.next();
        r22 = r22 + 1;
    L16:
        return new zzjo(this, r04);
    L9:
        r32 = false;
        goto L10
    }
}
