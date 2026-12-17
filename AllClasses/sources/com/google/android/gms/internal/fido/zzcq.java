package com.google.android.gms.internal.fido;

import java.util.NoSuchElementException;

/* loaded from: classes.dex */
final class zzcq extends zzcs {
    final /* synthetic */ zzcz zza;
    private int zzb;
    private final int zzc;

    public zzcq(zzcz r22) {
        this.zza = r22;
        this.zzb = 0;
        this.zzc = r22.zzd();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.zzb >= this.zzc) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.google.android.gms.internal.fido.zzcu
    public final byte zza() {
        int r02 = this.zzb;
        if (r02 >= this.zzc) goto L7;
        this.zzb = r02 + 1;
        return this.zza.zzb(r02);
    L7:
        throw new NoSuchElementException();
    }
}
