package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.AbstractList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* loaded from: classes.dex */
abstract class zzajp<E> extends AbstractList<E> implements zzalm<E> {
    private boolean zza;

    public zzajp(boolean r12) {
        this.zza = r12;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int r12, E r22) {
        zza();
        super.add(r12, r22);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends E> r12) {
        zza();
        return super.addAll(r12);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        zza();
        super.clear();
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object r7) {
        if (r7 != this) goto L6;
        return true;
    L6:
        if ((r7 instanceof List) == true) goto L9;
        return false;
    L9:
        if ((r7 instanceof RandomAccess) == false) goto L11;
        List r72 = (List) r7;
        int r12 = size();
        if (r12 == r72.size()) goto L15;
        return false;
    L15:
        int r32 = 0;
    L16:
        if (r32 >= r12) goto L21;
        if (get(r32).equals(r72.get(r32)) == false) goto L19;
        r32 = r32 + 1;
        goto L16
    L19:
        return false;
    L21:
        return true;
    L11:
        return super.equals(r7);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int r02 = size();
        int r12 = 1;
        int r22 = 0;
    L3:
        if (r22 >= r02) goto L5;
        r12 = (r12 * 31) + get(r22).hashCode();
        r22 = r22 + 1;
        goto L3
    L5:
        return r12;
    }

    @Override // java.util.AbstractList, java.util.List
    public E remove(int r12) {
        zza();
        return (E) super.remove(r12);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection<?> r12) {
        zza();
        return super.removeAll(r12);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection<?> r12) {
        zza();
        return super.retainAll(r12);
    }

    @Override // java.util.AbstractList, java.util.List
    public E set(int r12, E r22) {
        zza();
        return (E) super.set(r12, r22);
    }

    public final void zza() {
        if (this.zza == false) goto L6;
        return;
    L6:
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalm
    public final void zzb() {
        if (this.zza == false) goto L6;
        this.zza = false;
        return;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalm
    public final boolean zzc() {
        return this.zza;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E r12) {
        zza();
        return super.add(r12);
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int r12, Collection<? extends E> r22) {
        zza();
        return super.addAll(r12, r22);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object r22) {
        zza();
        int r23 = indexOf(r22);
        if (r23 != (-1)) goto L6;
        return false;
    L6:
        remove(r23);
        return true;
    }
}
