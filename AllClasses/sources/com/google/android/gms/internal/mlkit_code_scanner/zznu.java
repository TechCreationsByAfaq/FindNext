package com.google.android.gms.internal.mlkit_code_scanner;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class zznu implements zznr {
    final List zza;

    public zznu(Context r32, zznt r42) {
        ArrayList r02 = new ArrayList();
        this.zza = r02;
        if (r42.zzc() == false) goto L6;
        r02.add(new zzog(r32, r42));
        return;
    }

    @Override // com.google.android.gms.internal.mlkit_code_scanner.zznr
    public final void zza(zznq r32) {
        Iterator r02 = this.zza.iterator();
    L4:
        if (r02.hasNext() == false) goto L6;
        ((zznr) r02.next()).zza(r32);
        goto L4
    }
}
