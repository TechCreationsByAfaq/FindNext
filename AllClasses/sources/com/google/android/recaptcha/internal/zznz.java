package com.google.android.recaptcha.internal;

/* loaded from: classes.dex */
final class zznz implements zzog {
    private final zzog[] zza;

    public zznz(zzog... r12) {
        this.zza = r12;
    }

    @Override // com.google.android.recaptcha.internal.zzog
    public final zzof zzb(Class r42) {
        int r02 = 0;
    L4:
        if (r02 >= 2) goto L11;
        zzog r12 = this.zza[r02];
        if (r12.zzc(r42) == true) goto L8;
        r02 = r02 + 1;
        goto L4
    L8:
        return r12.zzb(r42);
    L11:
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(r42.getName()));
    }

    @Override // com.google.android.recaptcha.internal.zzog
    public final boolean zzc(Class r42) {
        int r12 = 0;
    L4:
        if (r12 >= 2) goto L10;
        if (this.zza[r12].zzc(r42) == true) goto L7;
        r12 = r12 + 1;
        goto L4
    L7:
        return true;
    L10:
        return false;
    }
}
