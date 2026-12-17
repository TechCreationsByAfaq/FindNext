package com.google.android.recaptcha.internal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p5.AbstractC1544j;
import p5.AbstractC1547m;

/* loaded from: classes.dex */
public final class zzgn implements zzgx {
    public static final zzgn zza = null;

    static {
        zza = new zzgn();
    }

    private zzgn() {
    }

    private static final boolean zzb(List r22) {
        ArrayList r02 = new ArrayList(AbstractC1547m.i0(r22));
        Iterator r23 = r22.iterator();
    L4:
        if (r23.hasNext() == false) goto L7;
        r02.add(Boolean.valueOf(((zzue) r23.next()).zzR()));
        goto L4
    L7:
        if (r02.contains(Boolean.FALSE) == true) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // com.google.android.recaptcha.internal.zzgx
    public final void zza(int r42, zzgd r52, zzue... r6) {
        if (zzb(AbstractC1544j.k0(r6)) == false) goto L9;
        int r43 = r6.length;
        int r02 = 0;
    L5:
        if (r02 >= r43) goto L7;
        zzue r12 = r6[r02];
        r52.zzc().zzb(r12.zzi());
        r02 = r02 + 1;
        goto L5
    L7:
        return;
    L9:
        throw new zzce(4, 5, null);
    }
}
