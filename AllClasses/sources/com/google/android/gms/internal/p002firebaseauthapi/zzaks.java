package com.google.android.gms.internal.p002firebaseauthapi;

import A.AbstractC0028w;
import com.google.android.gms.common.api.f;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* loaded from: classes.dex */
final class zzaks extends zzajp<Double> implements zzalm<Double>, RandomAccess {
    private static final double[] zza = null;
    private double[] zzb;
    private int zzc;

    static {
        double[] r12 = new double[0];
        zza = r12;
        new zzaks(r12, 0, false);
    }

    public zzaks() {
        this(zza, 0, true);
    }

    private static int zzd(int r12) {
        return Math.max(((r12 * 3) / 2) + 1, 10);
    }

    private final String zze(int r42) {
        return AbstractC0028w.n("Index:", r42, this.zzc, ", Size:");
    }

    private final void zzf(int r22) {
        if (r22 < 0) goto L7;
        if (r22 >= this.zzc) goto L7;
        return;
    L7:
        throw new IndexOutOfBoundsException(zze(r22));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajp, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int r6, Object r7) {
        double r02 = ((Double) r7).doubleValue();
        zza();
        if (r6 < 0) goto L13;
        int r72 = this.zzc;
        if (r6 > r72) goto L13;
        double[] r22 = this.zzb;
        if (r72 >= r22.length) goto L9;
        System.arraycopy(r22, r6, r22, r6 + 1, r72 - r6);
    L10:
        this.zzb[r6] = r02;
        this.zzc++;
        ((AbstractList) this).modCount++;
        return;
    L9:
        double[] r73 = new double[zzd(r22.length)];
        System.arraycopy(this.zzb, 0, r73, 0, r6);
        System.arraycopy(this.zzb, r6, r73, r6 + 1, this.zzc - r6);
        this.zzb = r73;
    L13:
        throw new IndexOutOfBoundsException(zze(r6));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajp, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Double> r6) {
        zza();
        zzalh.zza(r6);
        if ((r6 instanceof zzaks) == false) goto L5;
        zzaks r62 = (zzaks) r6;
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

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajp, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object r9) {
        if (this != r9) goto L6;
        return true;
    L6:
        if ((r9 instanceof zzaks) == false) goto L8;
        zzaks r92 = (zzaks) r9;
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
    public final /* synthetic */ Object get(int r32) {
        return Double.valueOf(zzb(r32));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajp, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int r02 = 1;
        int r12 = 0;
    L4:
        if (r12 >= this.zzc) goto L6;
        r02 = (r02 * 31) + zzalh.zza(Double.doubleToLongBits(this.zzb[r12]));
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
        int r82 = size();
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

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajp, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int r6) {
        zza();
        zzf(r6);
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

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajp, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int r52, Object r6) {
        double r02 = ((Double) r6).doubleValue();
        zza();
        zzf(r52);
        double[] r62 = this.zzb;
        double r22 = r62[r52];
        r62[r52] = r02;
        return Double.valueOf(r22);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalm
    public final /* synthetic */ zzalm<Double> zza(int r42) {
        if (r42 < this.zzc) goto L10;
        if (r42 != 0) goto L6;
        double[] r43 = zza;
    L8:
        return new zzaks(r43, this.zzc, true);
    L6:
        r43 = Arrays.copyOf(this.zzb, r42);
        goto L8
    L10:
        throw new IllegalArgumentException();
    }

    public final double zzb(int r42) {
        zzf(r42);
        return this.zzb[r42];
    }

    public final void zzc(int r32) {
        double[] r02 = this.zzb;
        if (r32 > r02.length) goto L6;
        return;
    L6:
        if (r02.length != 0) goto L9;
        this.zzb = new double[Math.max(r32, 10)];
        return;
    L9:
        int r03 = r02.length;
    L10:
        if (r03 >= r32) goto L12;
        r03 = zzd(r03);
        goto L10
    L12:
        this.zzb = Arrays.copyOf(this.zzb, r03);
    }

    private zzaks(double[] r12, int r22, boolean r32) {
        super(r32);
        this.zzb = r12;
        this.zzc = r22;
    }

    public final void zza(double r52) {
        zza();
        int r02 = this.zzc;
        double[] r12 = this.zzb;
        if (r02 != r12.length) goto L5;
        double[] r03 = new double[zzd(r12.length)];
        System.arraycopy(this.zzb, 0, r03, 0, this.zzc);
        this.zzb = r03;
    L5:
        double[] r04 = this.zzb;
        int r13 = this.zzc;
        this.zzc = r13 + 1;
        r04[r13] = r52;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajp, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* synthetic */ boolean add(Object r32) {
        zza(((Double) r32).doubleValue());
        return true;
    }
}
