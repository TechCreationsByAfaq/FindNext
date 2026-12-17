package com.google.android.gms.internal.mlkit_vision_common;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class zzjo implements zzjs {
    final List zza;

    public zzjo(Context r32, zzjn r42) {
        ArrayList r02 = new ArrayList();
        this.zza = r02;
        if (r42.zzc() == false) goto L6;
        r02.add(new zzjz(r32, r42));
        return;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzjs
    public final void zza(zzju r32) {
        Iterator r02 = this.zza.iterator();
    L4:
        if (r02.hasNext() == false) goto L6;
        ((zzjs) r02.next()).zza(r32);
        goto L4
    }
}
