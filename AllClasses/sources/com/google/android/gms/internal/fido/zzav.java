package com.google.android.gms.internal.fido;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class zzav extends AbstractCollection implements Serializable {
    private static final Object[] zzl = null;

    static {
        zzl = new Object[0];
    }

    public zzav() {
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean add(Object r12) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean addAll(Collection r12) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public abstract boolean contains(Object r12);

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return zzd();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean remove(Object r12) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean removeAll(Collection r12) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean retainAll(Collection r12) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray() {
        return toArray(zzl);
    }

    public int zza(Object[] r42, int r52) {
        zzcb r53 = zzd();
        int r02 = 0;
    L4:
        if (r53.hasNext() == false) goto L6;
        r42[r02] = r53.next();
        r02 = r02 + 1;
        goto L4
    L6:
        return r02;
    }

    public int zzb() {
        throw new UnsupportedOperationException();
    }

    public int zzc() {
        throw new UnsupportedOperationException();
    }

    public abstract zzcb zzd();

    public Object[] zze() {
        return null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray(Object[] r52) {
        r52.getClass();
        int r02 = size();
        int r12 = r52.length;
        if (r12 >= r02) goto L11;
        Object[] r32 = zze();
        if (r32 != null) goto L10;
        if (r12 == 0) goto L8;
        r52 = Arrays.copyOf(r52, 0);
    L8:
        r52 = Arrays.copyOf(r52, r02);
    L13:
        zza(r52, 0);
        return r52;
    L10:
        return Arrays.copyOfRange(r32, zzc(), zzb(), r52.getClass());
    L11:
        if (r12 <= r02) goto L13;
        r52[r02] = null;
        goto L13
    }
}
