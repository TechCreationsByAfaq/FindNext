package com.google.android.recaptcha.internal;

/* loaded from: classes.dex */
public class zzkq implements zzoq {
    private static final zzmo zza = null;

    static {
        int r02 = zzmo.zzb;
        int r03 = zzos.zza;
        zza = zzmo.zza;
    }

    public zzkq() {
    }

    public zzoi zza(byte[] r12, int r22, int r32, zzmo r42) {
        throw null;
    }

    @Override // com.google.android.recaptcha.internal.zzoq
    public final /* synthetic */ Object zzb(byte[] r42) {
        zzmo r02 = zza;
        zzoi r43 = zza(r42, 0, r42.length, r02);
        if (r43 != null) goto L5;
    L9:
        return r43;
    L5:
        if (r43.zzp() == true) goto L9;
        throw new zzpk((zzko) r43).zza();
    }
}
