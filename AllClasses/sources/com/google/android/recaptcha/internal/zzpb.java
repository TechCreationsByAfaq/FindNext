package com.google.android.recaptcha.internal;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
final class zzpb implements Iterator {
    final /* synthetic */ zzpe zza;
    private int zzb;
    private boolean zzc;
    private Iterator zzd;

    public /* synthetic */ zzpb(zzpe r12, zzpd r22) {
        this.zza = r12;
        this.zzb = -1;
    }

    private final Iterator zza() {
        if (this.zzd != null) goto L6;
        this.zzd = zzpe.zzh(this.zza).entrySet().iterator();
    L6:
        return this.zzd;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int r02 = this.zzb + 1;
        zzpe r22 = this.zza;
        if (r02 >= zzpe.zzb(r22)) goto L5;
        return true;
    L5:
        if (zzpe.zzh(r22).isEmpty() == true) goto L11;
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
        zzpe r02 = this.zza;
        if (r12 >= zzpe.zzb(r02)) goto L6;
        return (zzpa) zzpe.zzk(r02)[r12];
    L6:
        return (Map.Entry) zza().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (this.zzc == false) goto L11;
        this.zzc = false;
        zzpe.zzi(this.zza);
        int r02 = this.zzb;
        zzpe r12 = this.zza;
        if (r02 >= zzpe.zzb(r12)) goto L8;
        this.zzb = r02 - 1;
        zzpe.zze(r12, r02);
        return;
    L8:
        zza().remove();
        return;
    L11:
        throw new IllegalStateException("remove() was called before next()");
    }
}
