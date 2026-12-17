package com.google.android.gms.internal.p002firebaseauthapi;

import f5.f;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Objects;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public abstract class zzah<E> extends zzag<E> implements List<E>, RandomAccess {
    private static final zzax<Object> zza = null;

    static {
        zza = new zzaj(zzap.zza, 0);
    }

    public zzah() {
    }

    public static <E> zzah<E> zzb(Object[] r12, int r22) {
        if (r22 != 0) goto L6;
        return (zzah<E>) zzap.zza;
    L6:
        return new zzap(r12, r22);
    }

    public static <E> zzak<E> zzf() {
        return new zzak();
    }

    public static <E> zzah<E> zzg() {
        return (zzah<E>) zzap.zza;
    }

    @Override // java.util.List
    @Deprecated
    public final void add(int r12, E r22) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final boolean addAll(int r12, Collection<? extends E> r22) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzag, java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object r12) {
        if (indexOf(r12) < 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(Object r7) {
        if (r7 != zzu.zza(this)) goto L6;
        return true;
    L6:
        if ((r7 instanceof List) == false) goto L27;
        List r72 = (List) r7;
        int r02 = size();
        if (r02 != r72.size()) goto L27;
        if ((r72 instanceof RandomAccess) == false) goto L17;
        int r32 = 0;
    L12:
        if (r32 >= r02) goto L16;
        if (Objects.equals(get(r32), r72.get(r32)) == false) goto L27;
        r32 = r32 + 1;
        goto L12
    L16:
        return true;
    L17:
        int r03 = size();
        Iterator<E> r73 = r72.iterator();
        int r33 = 0;
    L18:
        if (r33 >= r03) goto L25;
        if (r73.hasNext() == false) goto L27;
        E r42 = get(r33);
        r33 = r33 + 1;
        if (Objects.equals(r42, r73.next()) == false) goto L27;
    L25:
        if (r73.hasNext() == true) goto L27;
        return true;
    L27:
        return false;
    }

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        int r02 = size();
        int r12 = 1;
        int r22 = 0;
    L3:
        if (r22 >= r02) goto L5;
        int r32 = get(r22).hashCode();
        r12 = ~(~(r32 + (r12 * 31)));
        r22 = r22 + 1;
        goto L3
    L5:
        return r12;
    }

    @Override // java.util.List
    public int indexOf(Object r52) {
        if (r52 != null) goto L5;
        return -1;
    L5:
        int r12 = size();
        int r22 = 0;
    L6:
        if (r22 >= r12) goto L11;
        if (r52.equals(get(r22)) == true) goto L9;
        r22 = r22 + 1;
        goto L6
    L9:
        return r22;
    L11:
        return -1;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzag, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public /* synthetic */ Iterator iterator() {
        return zzd();
    }

    @Override // java.util.List
    public int lastIndexOf(Object r42) {
        if (r42 != null) goto L5;
        return -1;
    L5:
        int r12 = size() - 1;
    L6:
        if (r12 < 0) goto L11;
        if (r42.equals(get(r12)) == true) goto L9;
        r12 = r12 - 1;
        goto L6
    L9:
        return r12;
    L11:
        return -1;
    }

    @Override // java.util.List
    public /* synthetic */ ListIterator listIterator() {
        return (zzax) listIterator(0);
    }

    @Override // java.util.List
    @Deprecated
    public final E remove(int r12) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final E set(int r12, E r22) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public /* synthetic */ List subList(int r12, int r22) {
        return zza(r12, r22);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzag
    public int zza(Object[] r52, int r6) {
        int r02 = size();
        int r12 = 0;
    L3:
        if (r12 >= r02) goto L6;
        r52[r6 + r12] = get(r12);
        r12 = r12 + 1;
        goto L3
    L6:
        return r6 + r02;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzag
    @Deprecated
    public final zzah<E> zzc() {
        return this;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzag
    public final zzay<E> zzd() {
        return (zzax) listIterator();
    }

    @Override // java.util.List
    public /* synthetic */ ListIterator listIterator(int r22) {
        zzu.zzb(r22, size());
        if (isEmpty() == false) goto L7;
        return zza;
    L7:
        return new zzaj(this, r22);
    }

    public static <E> zzah<E> zza(Object[] r12) {
        return zzb(r12, r12.length);
    }

    public static <E> zzah<E> zza(E r32, E r42, E r52, E r6, E r7, E r8, E r9, E r10) {
        int r22 = 0;
        Object[] r12 = {r32, r42, r52, r6, r7, r8, r9, r10};
    L3:
        if (r22 >= 8) goto L10;
        if (r12[r22] == null) goto L8;
        r22 = r22 + 1;
        goto L3
    L8:
        throw new NullPointerException(f.q(r22, "at index "));
    L10:
        return zzb(r12, 8);
    }

    public zzah<E> zza(int r22, int r32) {
        zzu.zza(r22, r32, size());
        int r33 = r32 - r22;
        if (r33 != size()) goto L5;
        return this;
    L5:
        if (r33 != 0) goto L9;
        return (zzah<E>) zzap.zza;
    L9:
        return new zzam(this, r22, r33);
    }
}
