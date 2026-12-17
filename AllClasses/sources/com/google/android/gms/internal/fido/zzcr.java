package com.google.android.gms.internal.fido;

import java.util.Comparator;

/* loaded from: classes.dex */
final class zzcr implements Comparator {
    public zzcr() {
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(Object r52, Object r6) {
        zzcz r53 = (zzcz) r52;
        zzcz r62 = (zzcz) r6;
        zzcq r02 = new zzcq(r53);
        zzcq r12 = new zzcq(r62);
    L4:
        if (r02.hasNext() == false) goto L11;
        if (r12.hasNext() == false) goto L11;
        int r22 = Integer.valueOf(r02.zza() & 255).compareTo(Integer.valueOf(r12.zza() & 255));
        if (r22 == 0) goto L4;
        return r22;
    L11:
        return Integer.valueOf(r53.zzd()).compareTo(Integer.valueOf(r62.zzd()));
    }
}
