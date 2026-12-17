package com.google.android.gms.internal.common;

import B3.AbstractC0083h;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Spliterator;

/* loaded from: classes.dex */
public abstract class zzac extends AbstractCollection implements Serializable {
    private static final Object[] zza = null;

    static {
        zza = new Object[0];
    }

    public zzac() {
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

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return zza();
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

    @Override // java.util.Collection, java.lang.Iterable
    public final Spliterator spliterator() {
        return AbstractC0083h.n(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray() {
        return toArray(zza);
    }

    public abstract zzak zza();

    public Object[] zzb() {
        return null;
    }

    public int zzc() {
        throw new UnsupportedOperationException();
    }

    public int zzd() {
        throw new UnsupportedOperationException();
    }

    public zzah zze() {
        throw null;
    }

    public abstract boolean zzf();

    public int zzg(Object[] r12, int r22) {
        throw null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray(Object[] r52) {
        r52.getClass();
        int r02 = size();
        int r12 = r52.length;
        if (r12 >= r02) goto L11;
        Object[] r32 = zzb();
        if (r32 != null) goto L10;
        if (r12 == 0) goto L8;
        r52 = Arrays.copyOf(r52, 0);
    L8:
        r52 = Arrays.copyOf(r52, r02);
    L13:
        zzg(r52, 0);
        return r52;
    L10:
        return Arrays.copyOfRange(r32, zzc(), zzd(), r52.getClass());
    L11:
        if (r12 <= r02) goto L13;
        r52[r02] = null;
        goto L13
    }
}
