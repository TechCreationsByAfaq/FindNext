package com.google.android.gms.internal.auth;

import java.util.Comparator;

/* loaded from: classes.dex */
final class zzdw implements Comparator {
    public zzdw() {
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(Object r52, Object r6) {
        zzee r53 = (zzee) r52;
        zzee r62 = (zzee) r6;
        zzdv r02 = new zzdv(r53);
        zzdv r12 = new zzdv(r62);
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
