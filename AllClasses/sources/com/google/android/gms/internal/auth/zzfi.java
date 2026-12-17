package com.google.android.gms.internal.auth;

/* loaded from: classes.dex */
final class zzfi extends zzfk {
    public /* synthetic */ zzfi(zzfh r12) {
        super(null);
    }

    @Override // com.google.android.gms.internal.auth.zzfk
    public final void zza(Object r12, long r22) {
        ((zzey) zzhi.zzf(r12, r22)).zzb();
    }

    @Override // com.google.android.gms.internal.auth.zzfk
    public final void zzb(Object r52, Object r6, long r7) {
        zzey r02 = (zzey) zzhi.zzf(r52, r7);
        zzey r62 = (zzey) zzhi.zzf(r6, r7);
        int r12 = r02.size();
        int r22 = r62.size();
        if (r12 <= 0) goto L9;
        if (r22 <= 0) goto L9;
        if (r02.zzc() == true) goto L8;
        r02 = r02.zzd(r22 + r12);
    L8:
        r02.addAll(r62);
    L9:
        if (r12 <= 0) goto L12;
        r62 = r02;
    L12:
        zzhi.zzp(r52, r7, r62);
    }

    private zzfi() {
        super(null);
    }
}
