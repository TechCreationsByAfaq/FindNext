package com.google.android.gms.internal.p002firebaseauthapi;

import B3.AbstractC0083h;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Spliterator;

/* loaded from: classes.dex */
public abstract class zzag<E> extends AbstractCollection<E> implements Serializable {
    private static final Object[] zza = null;

    static {
        zza = new Object[0];
    }

    public zzag() {
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean add(E r12) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean addAll(Collection<? extends E> r12) {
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
    public /* synthetic */ Iterator iterator() {
        return zzd();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean remove(Object r12) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean removeAll(Collection<?> r12) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean retainAll(Collection<?> r12) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Spliterator<E> spliterator() {
        return AbstractC0083h.o(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray() {
        return toArray(zza);
    }

    public int zza(Object[] r42, int r52) {
        zzay r02 = (zzay) iterator();
    L4:
        if (r02.hasNext() == false) goto L6;
        r42[r52] = r02.next();
        r52 = r52 + 1;
        goto L4
    L6:
        return r52;
    }

    public int zzb() {
        throw new UnsupportedOperationException();
    }

    public zzah<E> zzc() {
        if (isEmpty() == false) goto L7;
        return zzah.zzg();
    L7:
        return zzah.zza(toArray());
    }

    public abstract zzay<E> zzd();

    public Object[] zze() {
        return null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final <T> T[] toArray(T[] r42) {
        zzu.zza(r42);
        int r02 = size();
        if (r42.length >= r02) goto L14;
        Object[] r12 = zze();
        if (r12 == null) goto L9;
        return (T[]) Arrays.copyOfRange(r12, zzb(), zza(), r42.getClass());
    L9:
        if (r42.length == 0) goto L12;
        r42 = (T[]) Arrays.copyOf(r42, 0);
    L12:
        r42 = (T[]) Arrays.copyOf(r42, r02);
    L16:
        zza(r42, 0);
        return r42;
    L14:
        if (r42.length <= r02) goto L16;
        r42[r02] = null;
        goto L16
    }

    public int zza() {
        throw new UnsupportedOperationException();
    }
}
