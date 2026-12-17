package com.google.android.gms.internal.common;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
abstract class zzk implements Iterator {
    private Object zza;
    private int zzb;

    public zzk() {
        this.zzb = 2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.zzb == 4) goto L5;
        boolean r02 = true;
    L6:
        zzr.zza(r02);
        int r03 = this.zzb;
        int r42 = r03 - 1;
        if (r03 == 0) goto L18;
        if (r42 != 0) goto L10;
        return true;
    L10:
        if (r42 == 2) goto L15;
        this.zzb = 4;
        this.zza = zza();
        if (this.zzb == 3) goto L15;
        this.zzb = 1;
        return true;
    L15:
        return false;
    L18:
        throw null;
    L5:
        r02 = false;
        goto L6
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (hasNext() == false) goto L7;
        this.zzb = 2;
        Object r02 = this.zza;
        this.zza = null;
        return r02;
    L7:
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    public abstract Object zza();

    public final Object zzb() {
        this.zzb = 3;
        return null;
    }
}
