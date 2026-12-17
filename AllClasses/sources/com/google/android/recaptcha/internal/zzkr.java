package com.google.android.recaptcha.internal;

import java.util.AbstractList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* loaded from: classes.dex */
abstract class zzkr extends AbstractList implements zznk {
    private boolean zza;

    public zzkr(boolean r12) {
        this.zza = r12;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int r12, Object r22) {
        zza();
        super.add(r12, r22);
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int r12, Collection r22) {
        zza();
        return super.addAll(r12, r22);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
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
        if (r12 != r72.size()) goto L21;
        int r32 = 0;
    L15:
        if (r32 >= r12) goto L20;
        if (get(r32).equals(r72.get(r32)) == false) goto L18;
        r32 = r32 + 1;
        goto L15
    L18:
        return false;
    L20:
        return true;
    L21:
        return false;
    L11:
        return super.equals(r7);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int r02 = size();
        int r12 = 0;
        int r22 = 1;
    L3:
        if (r12 >= r02) goto L5;
        r22 = (r22 * 31) + get(r12).hashCode();
        r12 = r12 + 1;
        goto L3
    L5:
        return r22;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object remove(int r12) {
        zza();
        return super.remove(r12);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection r12) {
        zza();
        return super.removeAll(r12);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection r12) {
        zza();
        return super.retainAll(r12);
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int r12, Object r22) {
        zza();
        return super.set(r12, r22);
    }

    public final void zza() {
        if (this.zza == false) goto L6;
        return;
    L6:
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.recaptcha.internal.zznk
    public final void zzb() {
        if (this.zza == false) goto L6;
        this.zza = false;
        return;
    }

    @Override // com.google.android.recaptcha.internal.zznk
    public final boolean zzc() {
        return this.zza;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object r12) {
        zza();
        return super.add(r12);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection r12) {
        zza();
        return super.addAll(r12);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object r22) {
        zza();
        int r23 = indexOf(r22);
        if (r23 != (-1)) goto L6;
        return false;
    L6:
        remove(r23);
        return true;
    }
}
