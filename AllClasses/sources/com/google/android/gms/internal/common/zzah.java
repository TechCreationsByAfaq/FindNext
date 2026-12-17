package com.google.android.gms.internal.common;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Objects;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public abstract class zzah extends zzac implements List, RandomAccess {
    private static final zzal zza = null;
    public static final /* synthetic */ int zzd = 0;

    static {
        zza = new zzae(zzaj.zza, 0);
    }

    public zzah() {
    }

    public static zzah zzj() {
        return zzaj.zza;
    }

    public static zzah zzk(Object r32) {
        Object[] r12 = {r32};
        zzai.zza(r12, 1);
        return zzq(r12, 1);
    }

    public static zzah zzl(Object r32, Object r42) {
        Object[] r12 = {r32, r42};
        zzai.zza(r12, 2);
        return zzq(r12, 2);
    }

    public static zzah zzm(Object r32, Object r42, Object r52) {
        Object[] r12 = {r32, r42, r52};
        zzai.zza(r12, 3);
        return zzq(r12, 3);
    }

    public static zzah zzn(Object r32, Object r42, Object r52, Object r6, Object r7, Object r8) {
        Object[] r12 = {r32, r42, r52, r6, r7, r8};
        zzai.zza(r12, 6);
        return zzq(r12, 6);
    }

    public static zzah zzo(Iterable r32) {
        r32.getClass();
        if ((r32 instanceof Collection) == true) goto L13;
        Iterator r33 = r32.iterator();
        if (r33.hasNext() == false) goto L14;
        Object r02 = r33.next();
        if (r33.hasNext() == false) goto L15;
        zzad r12 = new zzad(4);
        r12.zzb(r02);
        r12.zzc(r33);
        return r12.zzd();
    L15:
        return zzk(r02);
    L14:
        return zzaj.zza;
    L13:
        return zzp((Collection) r32);
    }

    public static zzah zzp(Collection r12) {
        if ((r12 instanceof zzac) == false) goto L8;
        zzah r13 = ((zzac) r12).zze();
        if (r13.zzf() == false) goto L10;
        Object[] r14 = r13.toArray();
        return zzq(r14, r14.length);
    L10:
        return r13;
    L8:
        Object[] r15 = r12.toArray();
        int r02 = r15.length;
        zzai.zza(r15, r02);
        return zzq(r15, r02);
    }

    public static zzah zzq(Object[] r12, int r22) {
        if (r22 != 0) goto L6;
        return zzaj.zza;
    L6:
        return new zzaj(r12, r22);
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
    public boolean contains(Object r12) {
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
        if (Objects.equals(get(r32), r72.get(r32)) == false) goto L30;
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
        if (Objects.equals(r13.next(), r73.next()) == true) goto L21;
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

    public int indexOf(Object r52) {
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

    @Override // com.google.android.gms.internal.common.zzac, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return zzr(0);
    }

    public int lastIndexOf(Object r42) {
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
        return zzr(0);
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
        return zzi(r12, r22);
    }

    @Override // com.google.android.gms.internal.common.zzac
    public final zzak zza() {
        return zzr(0);
    }

    @Override // com.google.android.gms.internal.common.zzac
    @Deprecated
    public final zzah zze() {
        return this;
    }

    @Override // com.google.android.gms.internal.common.zzac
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

    public zzah zzh() {
        if (size() > 1) goto L6;
        return this;
    L6:
        return new zzaf(this);
    }

    public zzah zzi(int r22, int r32) {
        zzr.zzd(r22, r32, size());
        int r33 = r32 - r22;
        if (r33 != size()) goto L5;
        return this;
    L5:
        if (r33 != 0) goto L9;
        return zzaj.zza;
    L9:
        return new zzag(this, r22, r33);
    }

    public final zzal zzr(int r32) {
        zzr.zzc(r32, size(), "index");
        if (isEmpty() == false) goto L7;
        return zza;
    L7:
        return new zzae(this, r32);
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int r12) {
        return zzr(r12);
    }
}
