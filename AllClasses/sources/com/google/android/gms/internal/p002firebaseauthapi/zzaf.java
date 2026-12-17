package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Arrays;

/* loaded from: classes.dex */
class zzaf<E> extends zzai<E> {
    Object[] zza;
    int zzb;
    boolean zzc;

    public zzaf(int r22) {
        zzae.zza(4, "initialCapacity");
        this.zza = new Object[4];
        this.zzb = 0;
    }

    public zzaf<E> zza(E r42) {
        zzu.zza(r42);
        Object[] r02 = this.zza;
        int r12 = zzai.zza(r02.length, this.zzb + 1);
        if (r12 <= r02.length) goto L5;
    L6:
        this.zza = Arrays.copyOf(this.zza, r12);
        this.zzc = false;
    L7:
        Object[] r03 = this.zza;
        int r13 = this.zzb;
        this.zzb = r13 + 1;
        r03[r13] = r42;
        return this;
    L5:
        if (this.zzc == false) goto L7;
        goto L6
    }
}
