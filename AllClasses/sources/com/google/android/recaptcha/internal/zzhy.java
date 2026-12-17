package com.google.android.recaptcha.internal;

import java.util.Iterator;
import java.util.List;
import p5.AbstractC1544j;
import p5.AbstractC1545k;
import p5.C1553s;

/* loaded from: classes.dex */
public final class zzhy {
    private List zza;

    public zzhy() {
        this.zza = C1553s.f14914a;
    }

    public final long zza(long[] r6) {
        Iterator r62 = AbstractC1545k.C0(this.zza, AbstractC1544j.j0(r6)).iterator();
        if (r62.hasNext() == false) goto L11;
        Object r02 = r62.next();
    L6:
        if (r62.hasNext() == false) goto L9;
        long r12 = ((Number) r62.next()).longValue();
        r02 = Long.valueOf(((Number) r02).longValue() ^ r12);
        goto L6
    L9:
        return ((Number) r02).longValue();
    L11:
        throw new UnsupportedOperationException("Empty collection can't be reduced.");
    }

    public final void zzb(long[] r12) {
        this.zza = AbstractC1544j.j0(r12);
    }
}
