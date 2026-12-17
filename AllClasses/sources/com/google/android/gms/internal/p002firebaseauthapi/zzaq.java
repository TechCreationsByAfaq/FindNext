package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Iterator;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class zzaq<E> extends zzag<E> implements Set<E> {
    private transient zzah<E> zza;

    public zzaq() {
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object r12) {
        if (r12 != this) goto L6;
        return true;
    L6:
        return zzav.zza(this, r12);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return zzav.zza(this);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzag, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public /* synthetic */ Iterator iterator() {
        return zzd();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzag
    public zzah<E> zzc() {
        zzah<E> r02 = this.zza;
        if (r02 != null) goto L6;
        zzah<E> r03 = zzf();
        this.zza = r03;
        return r03;
    L6:
        return r02;
    }

    public zzah<E> zzf() {
        return zzah.zza(toArray());
    }
}
