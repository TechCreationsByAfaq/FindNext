package com.google.android.gms.internal.auth;

import A.AbstractC0028w;
import S0.r;
import com.google.android.gms.common.api.f;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* loaded from: classes.dex */
final class zzej extends zzdq implements RandomAccess, zzey, zzgd {
    private static final zzej zza = null;
    private double[] zzb;
    private int zzc;

    static {
        zzej r02 = new zzej(new double[0], 0);
        zza = r02;
        r02.zzb();
    }

    public zzej() {
        this(new double[10], 0);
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
    public final /* synthetic */ void add(int r7, Object r8) {
        double r02 = ((Double) r8).doubleValue();
        zza();
        if (r7 < 0) goto L13;
        int r82 = this.zzc;
        if (r7 > r82) goto L13;
        double[] r22 = this.zzb;
        if (r82 >= r22.length) goto L9;
        System.arraycopy(r22, r7, r22, r7 + 1, r82 - r7);
    L10:
        this.zzb[r7] = r02;
        this.zzc++;
        ((AbstractList) this).modCount++;
        return;
    L9:
        double[] r83 = new double[r.k(r82, 3, 2, 1)];
        System.arraycopy(r22, 0, r83, 0, r7);
        System.arraycopy(this.zzb, r7, r83, r7 + 1, this.zzc - r7);
        this.zzb = r83;
    L13:
        throw new IndexOutOfBoundsException(zzf(r7));
    }

    @Override // com.google.android.gms.internal.auth.zzdq, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection r6) {
        zza();
        zzez.zze(r6);
        if ((r6 instanceof zzej) == false) goto L5;
        zzej r62 = (zzej) r6;
        int r02 = r62.zzc;
        if (r02 != 0) goto L9;
        return false;
    L9:
        int r22 = this.zzc;
        if ((f.API_PRIORITY_OTHER - r22) < r02) goto L17;
        int r23 = r22 + r02;
        double[] r03 = this.zzb;
        if (r23 <= r03.length) goto L14;
        this.zzb = Arrays.copyOf(r03, r23);
    L14:
        System.arraycopy(r62.zzb, 0, this.zzb, this.zzc, r62.zzc);
        this.zzc = r23;
        ((AbstractList) this).modCount++;
        return true;
    L17:
        throw new OutOfMemoryError();
    L5:
        return super.addAll(r6);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object r22) {
        if (indexOf(r22) == (-1)) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.google.android.gms.internal.auth.zzdq, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object r9) {
        if (this != r9) goto L6;
        return true;
    L6:
        if ((r9 instanceof zzej) == false) goto L8;
        zzej r92 = (zzej) r9;
        if (this.zzc == r92.zzc) goto L12;
        return false;
    L12:
        double[] r93 = r92.zzb;
        int r12 = 0;
    L14:
        if (r12 >= this.zzc) goto L19;
        if (Double.doubleToLongBits(this.zzb[r12]) != Double.doubleToLongBits(r93[r12])) goto L17;
        r12 = r12 + 1;
        goto L14
    L17:
        return false;
    L19:
        return true;
    L8:
        return super.equals(r9);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int r42) {
        zzg(r42);
        return Double.valueOf(this.zzb[r42]);
    }

    @Override // com.google.android.gms.internal.auth.zzdq, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int r02 = 1;
        int r12 = 0;
    L4:
        if (r12 >= this.zzc) goto L6;
        r02 = (r02 * 31) + zzez.zzc(Double.doubleToLongBits(this.zzb[r12]));
        r12 = r12 + 1;
        goto L4
    L6:
        return r02;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object r8) {
        if ((r8 instanceof Double) == true) goto L5;
        return -1;
    L5:
        double r22 = ((Double) r8).doubleValue();
        int r82 = this.zzc;
        int r02 = 0;
    L6:
        if (r02 >= r82) goto L11;
        if (this.zzb[r02] == r22) goto L9;
        r02 = r02 + 1;
        goto L6
    L9:
        return r02;
    L11:
        return -1;
    }

    @Override // com.google.android.gms.internal.auth.zzdq, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int r6) {
        zza();
        zzg(r6);
        double[] r02 = this.zzb;
        double r12 = r02[r6];
        if (r6 >= (this.zzc - 1)) goto L5;
        System.arraycopy(r02, r6 + 1, r02, r6, (r3 - r6) - 1);
    L5:
        this.zzc--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(r12);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int r32, int r42) {
        zza();
        if (r42 < r32) goto L7;
        double[] r02 = this.zzb;
        System.arraycopy(r02, r42, r02, r32, this.zzc - r42);
        this.zzc -= r42 - r32;
        ((AbstractList) this).modCount++;
        return;
    L7:
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    @Override // com.google.android.gms.internal.auth.zzdq, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int r52, Object r6) {
        double r02 = ((Double) r6).doubleValue();
        zza();
        zzg(r52);
        double[] r62 = this.zzb;
        double r22 = r62[r52];
        r62[r52] = r02;
        return Double.valueOf(r22);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.auth.zzey
    public final /* bridge */ /* synthetic */ zzey zzd(int r32) {
        if (r32 < this.zzc) goto L7;
        return new zzej(Arrays.copyOf(this.zzb, r32), this.zzc);
    L7:
        throw new IllegalArgumentException();
    }

    public final void zze(double r6) {
        zza();
        int r02 = this.zzc;
        double[] r12 = this.zzb;
        if (r02 != r12.length) goto L5;
        double[] r22 = new double[r.k(r02, 3, 2, 1)];
        System.arraycopy(r12, 0, r22, 0, r02);
        this.zzb = r22;
    L5:
        double[] r03 = this.zzb;
        int r13 = this.zzc;
        this.zzc = r13 + 1;
        r03[r13] = r6;
    }

    private zzej(double[] r12, int r22) {
        this.zzb = r12;
        this.zzc = r22;
    }

    @Override // com.google.android.gms.internal.auth.zzdq, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object r32) {
        zze(((Double) r32).doubleValue());
        return true;
    }
}
