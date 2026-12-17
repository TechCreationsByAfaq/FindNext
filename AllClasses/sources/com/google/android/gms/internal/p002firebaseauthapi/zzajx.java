package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Comparator;

/* loaded from: classes.dex */
final class zzajx implements Comparator<zzajv> {
    public zzajx() {
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(zzajv r52, zzajv r6) {
        zzajv r53 = r52;
        zzajv r62 = r6;
        zzakb r02 = (zzakb) r53.iterator();
        zzakb r12 = (zzakb) r62.iterator();
    L4:
        if (r02.hasNext() == false) goto L11;
        if (r12.hasNext() == false) goto L11;
        int r22 = Integer.compare(zzajv.zza(r02.zza()), zzajv.zza(r12.zza()));
        if (r22 == 0) goto L4;
        return r22;
    L11:
        return Integer.compare(r53.zzb(), r62.zzb());
    }
}
