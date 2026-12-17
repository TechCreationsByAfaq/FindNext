package com.google.android.gms.internal.auth;

import A.AbstractC0028w;
import S0.r;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* loaded from: classes.dex */
final class zzgf extends zzdq implements RandomAccess {
    private static final zzgf zza = null;
    private Object[] zzb;
    private int zzc;

    static {
        zzgf r02 = new zzgf(new Object[0], 0);
        zza = r02;
        r02.zzb();
    }

    public zzgf() {
        this(new Object[10], 0);
    }

    public static zzgf zze() {
        return zza;
    }

    private final String zzf(int r42) {
        return AbstractC0028w.n("Index:", r42, this.zzc, ", Size:");
    }

    private final void zzg(int r22) {
        if (r22 < 0) goto L7;
        if (r22 >= this.zzc) goto L7;
        return;
    L7:
        throw new IndexOutOfBoundsException(zzf(r22));
    }

    @Override // com.google.android.gms.internal.auth.zzdq, java.util.AbstractList, java.util.List
    public final void add(int r6, Object r7) {
        zza();
        if (r6 < 0) goto L13;
        int r02 = this.zzc;
        if (r6 > r02) goto L13;
        Object[] r12 = this.zzb;
        if (r02 >= r12.length) goto L9;
        System.arraycopy(r12, r6, r12, r6 + 1, r02 - r6);
    L10:
        this.zzb[r6] = r7;
        this.zzc++;
        ((AbstractList) this).modCount++;
        return;
    L9:
        Object[] r03 = new Object[r.k(r02, 3, 2, 1)];
        System.arraycopy(r12, 0, r03, 0, r6);
        System.arraycopy(this.zzb, r6, r03, r6 + 1, this.zzc - r6);
        this.zzb = r03;
    L13:
        throw new IndexOutOfBoundsException(zzf(r6));
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int r22) {
        zzg(r22);
        return this.zzb[r22];
    }

    @Override // com.google.android.gms.internal.auth.zzdq, java.util.AbstractList, java.util.List
    public final Object remove(int r52) {
        zza();
        zzg(r52);
        Object[] r02 = this.zzb;
        Object r12 = r02[r52];
        if (r52 >= (this.zzc - 1)) goto L5;
        System.arraycopy(r02, r52 + 1, r02, r52, (r2 - r52) - 1);
    L5:
        this.zzc--;
        ((AbstractList) this).modCount++;
        return r12;
    }

    @Override // com.google.android.gms.internal.auth.zzdq, java.util.AbstractList, java.util.List
    public final Object set(int r32, Object r42) {
        zza();
        zzg(r32);
        Object[] r02 = this.zzb;
        Object r12 = r02[r32];
        r02[r32] = r42;
        ((AbstractList) this).modCount++;
        return r12;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.auth.zzey
    public final /* bridge */ /* synthetic */ zzey zzd(int r32) {
        if (r32 < this.zzc) goto L7;
        return new zzgf(Arrays.copyOf(this.zzb, r32), this.zzc);
    L7:
        throw new IllegalArgumentException();
    }

    private zzgf(Object[] r12, int r22) {
        this.zzb = r12;
        this.zzc = r22;
    }

    @Override // com.google.android.gms.internal.auth.zzdq, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object r52) {
        zza();
        int r02 = this.zzc;
        Object[] r12 = this.zzb;
        if (r02 != r12.length) goto L5;
        this.zzb = Arrays.copyOf(r12, ((r02 * 3) / 2) + 1);
    L5:
        Object[] r03 = this.zzb;
        int r13 = this.zzc;
        this.zzc = r13 + 1;
        r03[r13] = r52;
        ((AbstractList) this).modCount++;
        return true;
    }
}
