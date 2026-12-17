package com.google.android.gms.internal.mlkit_common;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class zzpu implements zzpr {
    final List zza;

    public zzpu(Context r32, zzpt r42) {
        ArrayList r02 = new ArrayList();
        this.zza = r02;
        if (r42.zzc() == false) goto L6;
        r02.add(new zzqh(r32, r42));
        return;
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzpr
    public final void zza(zzpq r32) {
        Iterator r02 = this.zza.iterator();
    L4:
        if (r02.hasNext() == false) goto L6;
        ((zzpr) r02.next()).zza(r32);
        goto L4
    }
}
