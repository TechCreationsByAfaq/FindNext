package com.google.android.recaptcha.internal;

import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class zzjl extends zzjm implements Collection {
    public zzjl() {
    }

    public boolean add(Object r22) {
        return zzc().add(r22);
    }

    public boolean addAll(Collection r22) {
        return zzc().addAll(r22);
    }

    @Override // java.util.Collection
    public final void clear() {
        zzc().clear();
    }

    @Override // java.util.Collection
    public final boolean contains(Object r22) {
        return zzc().contains(r22);
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection r22) {
        return zzc().containsAll(r22);
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return zzc().isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return zzc().iterator();
    }

    @Override // java.util.Collection
    public final boolean remove(Object r22) {
        return zzc().remove(r22);
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection r22) {
        return zzc().removeAll(r22);
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection r22) {
        return zzc().retainAll(r22);
    }

    @Override // java.util.Collection
    public final int size() {
        return zzc().size();
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        return zzc().toArray();
    }

    @Override // com.google.android.recaptcha.internal.zzjm
    public /* bridge */ /* synthetic */ Object zzb() {
        throw null;
    }

    public abstract Collection zzc();

    @Override // java.util.Collection
    public final Object[] toArray(Object[] r22) {
        return zzc().toArray(r22);
    }
}
