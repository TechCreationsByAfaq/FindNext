package com.google.android.gms.internal.auth;

/* loaded from: classes.dex */
final class zzfn implements zzfu {
    private final zzfu[] zza;

    public zzfn(zzfu... r12) {
        this.zza = r12;
    }

    @Override // com.google.android.gms.internal.auth.zzfu
    public final zzft zzb(Class r52) {
        zzfu[] r02 = this.zza;
        int r12 = 0;
    L4:
        if (r12 >= 2) goto L11;
        zzfu r22 = r02[r12];
        if (r22.zzc(r52) == true) goto L8;
        r12 = r12 + 1;
        goto L4
    L8:
        return r22.zzb(r52);
    L11:
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(r52.getName()));
    }

    @Override // com.google.android.gms.internal.auth.zzfu
    public final boolean zzc(Class r52) {
        zzfu[] r02 = this.zza;
        int r22 = 0;
    L4:
        if (r22 >= 2) goto L10;
        if (r02[r22].zzc(r52) == true) goto L7;
        r22 = r22 + 1;
        goto L4
    L7:
        return true;
    L10:
        return false;
    }
}
