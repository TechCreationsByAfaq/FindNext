package com.google.android.gms.internal.location;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public abstract class zzex extends zzeu implements List, RandomAccess {
    private static final zzfa zza = null;

    static {
        zza = new zzev(zzey.zza, 0);
    }

    public zzex() {
    }

    public static zzex zzi() {
        return zzey.zza;
    }

    public static zzex zzj(Collection r32) {
        if ((r32 instanceof zzeu) == false) goto L8;
        zzex r33 = ((zzeu) r32).zze();
        if (r33.zzf() == false) goto L19;
        Object[] r34 = r33.toArray();
        return zzk(r34, r34.length);
    L19:
        return r33;
    L8:
        Object[] r35 = r32.toArray();
        int r02 = r35.length;
        int r12 = 0;
    L9:
        if (r12 >= r02) goto L16;
        if (r35[r12] == null) goto L13;
        r12 = r12 + 1;
        goto L9
    L13:
        StringBuilder r22 = new StringBuilder(String.valueOf(r12).length() + 9);
        r22.append("at index ");
        r22.append(r12);
        throw new NullPointerException(r22.toString());
    L16:
        return zzk(r35, r02);
    }

    public static zzex zzk(Object[] r12, int r22) {
        if (r22 != 0) goto L6;
        return zzey.zza;
    L6:
        return new zzey(r12, r22);
    }

    @Override // java.util.List
    @Deprecated
    public final void add(int r12, Object r22) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final boolean addAll(int r12, Collection r22) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object r12) {
        if (indexOf(r12) < 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object r7) {
        if (r7 != this) goto L6;
        return true;
    L6:
        if ((r7 instanceof List) == false) goto L30;
        List r72 = (List) r7;
        int r12 = size();
        if (r12 != r72.size()) goto L30;
        if ((r72 instanceof RandomAccess) == false) goto L19;
        int r32 = 0;
    L14:
        if (r32 >= r12) goto L39;
        if (zzeq.zza(get(r32), r72.get(r32)) == false) goto L30;
        r32 = r32 + 1;
        goto L14
    L39:
        return true;
    L19:
        Iterator r13 = iterator();
        Iterator r73 = r72.iterator();
    L21:
        if (r13.hasNext() == false) goto L29;
        if (r73.hasNext() == false) goto L30;
        if (zzeq.zza(r13.next(), r73.next()) == true) goto L21;
    L29:
        if (r73.hasNext() == true) goto L30;
        return true;
    L30:
        return false;
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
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

    @Override // java.util.List
    public final int indexOf(Object r52) {
        if (r52 != null) goto L5;
        return -1;
    L5:
        int r12 = size();
        int r22 = 0;
    L6:
        if (r22 >= r12) goto L14;
        if (r52.equals(get(r22)) == true) goto L11;
        r22 = r22 + 1;
        goto L6
    L11:
        return r22;
    L14:
        return -1;
    }

    @Override // com.google.android.gms.internal.location.zzeu, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return zzl(0);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object r42) {
        if (r42 != null) goto L5;
        return -1;
    L5:
        int r12 = size() - 1;
    L6:
        if (r12 < 0) goto L14;
        if (r42.equals(get(r12)) == true) goto L11;
        r12 = r12 - 1;
        goto L6
    L11:
        return r12;
    L14:
        return -1;
    }

    @Override // java.util.List
    public final /* synthetic */ ListIterator listIterator() {
        return zzl(0);
    }

    @Override // java.util.List
    @Deprecated
    public final Object remove(int r12) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final Object set(int r12, Object r22) {
        throw new UnsupportedOperationException();
    }

    public /* bridge */ /* synthetic */ List subList(int r12, int r22) {
        return zzh(r12, r22);
    }

    @Override // com.google.android.gms.internal.location.zzeu
    public final zzez zza() {
        return zzl(0);
    }

    @Override // com.google.android.gms.internal.location.zzeu
    @Deprecated
    public final zzex zze() {
        return this;
    }

    @Override // com.google.android.gms.internal.location.zzeu
    public int zzg(Object[] r32, int r42) {
        int r43 = size();
        int r02 = 0;
    L3:
        if (r02 >= r43) goto L5;
        r32[r02] = get(r02);
        r02 = r02 + 1;
        goto L3
    L5:
        return r43;
    }

    public zzex zzh(int r22, int r32) {
        zzer.zze(r22, r32, size());
        int r33 = r32 - r22;
        if (r33 != size()) goto L5;
        return this;
    L5:
        if (r33 != 0) goto L9;
        return zzey.zza;
    L9:
        return new zzew(this, r22, r33);
    }

    public final zzfa zzl(int r32) {
        zzer.zzd(r32, size(), "index");
        if (isEmpty() == false) goto L7;
        return zza;
    L7:
        return new zzev(this, r32);
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int r12) {
        return zzl(r12);
    }
}
