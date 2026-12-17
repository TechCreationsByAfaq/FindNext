package com.google.android.gms.internal.auth;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
final class zzgq implements Iterator {
    final /* synthetic */ zzgu zza;
    private int zzb;
    private boolean zzc;
    private Iterator zzd;

    public /* synthetic */ zzgq(zzgu r12, zzgp r22) {
        this.zza = r12;
        this.zzb = -1;
    }

    private final Iterator zza() {
        if (this.zzd != null) goto L6;
        this.zzd = zzgu.zzh(this.zza).entrySet().iterator();
    L6:
        return this.zzd;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if ((this.zzb + 1) >= zzgu.zzf(this.zza).size()) goto L5;
        return true;
    L5:
        if (zzgu.zzh(this.zza).isEmpty() == true) goto L11;
        if (zza().hasNext() == true) goto L13;
        return false;
    L13:
        return true;
    L11:
        return false;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        this.zzc = true;
        int r12 = this.zzb + 1;
        this.zzb = r12;
        if (r12 >= zzgu.zzf(this.zza).size()) goto L6;
        return (Map.Entry) zzgu.zzf(this.zza).get(this.zzb);
    L6:
        return (Map.Entry) zza().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (this.zzc == false) goto L11;
        this.zzc = false;
        zzgu.zzi(this.zza);
        if (this.zzb >= zzgu.zzf(this.zza).size()) goto L8;
        zzgu r02 = this.zza;
        int r12 = this.zzb;
        this.zzb = r12 - 1;
        zzgu.zzd(r02, r12);
        return;
    L8:
        zza().remove();
        return;
    L11:
        throw new IllegalStateException("remove() was called before next()");
    }
}
