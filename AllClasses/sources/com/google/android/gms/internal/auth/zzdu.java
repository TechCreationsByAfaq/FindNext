package com.google.android.gms.internal.auth;

import A.AbstractC0028w;
import S0.r;
import com.google.android.gms.common.api.f;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* loaded from: classes.dex */
final class zzdu extends zzdq implements RandomAccess, zzey, zzgd {
    private static final zzdu zza = null;
    private boolean[] zzb;
    private int zzc;

    static {
        zzdu r02 = new zzdu(new boolean[0], 0);
        zza = r02;
        r02.zzb();
    }

    public zzdu() {
        this(new boolean[10], 0);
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
    public final /* synthetic */ void add(int r6, Object r7) {
        boolean r72 = ((Boolean) r7).booleanValue();
        zza();
        if (r6 < 0) goto L13;
        int r02 = this.zzc;
        if (r6 > r02) goto L13;
        boolean[] r12 = this.zzb;
        if (r02 >= r12.length) goto L9;
        System.arraycopy(r12, r6, r12, r6 + 1, r02 - r6);
    L10:
        this.zzb[r6] = r72;
        this.zzc++;
        ((AbstractList) this).modCount++;
        return;
    L9:
        boolean[] r03 = new boolean[r.k(r02, 3, 2, 1)];
        System.arraycopy(r12, 0, r03, 0, r6);
        System.arraycopy(this.zzb, r6, r03, r6 + 1, this.zzc - r6);
        this.zzb = r03;
    L13:
        throw new IndexOutOfBoundsException(zzf(r6));
    }

    @Override // com.google.android.gms.internal.auth.zzdq, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection r6) {
        zza();
        zzez.zze(r6);
        if ((r6 instanceof zzdu) == false) goto L5;
        zzdu r62 = (zzdu) r6;
        int r02 = r62.zzc;
        if (r02 != 0) goto L9;
        return false;
    L9:
        int r22 = this.zzc;
        if ((f.API_PRIORITY_OTHER - r22) < r02) goto L17;
        int r23 = r22 + r02;
        boolean[] r03 = this.zzb;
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
    public final boolean equals(Object r6) {
        if (this != r6) goto L6;
        return true;
    L6:
        if ((r6 instanceof zzdu) == false) goto L8;
        zzdu r62 = (zzdu) r6;
        if (this.zzc == r62.zzc) goto L12;
        return false;
    L12:
        boolean[] r63 = r62.zzb;
        int r12 = 0;
    L14:
        if (r12 >= this.zzc) goto L19;
        if (this.zzb[r12] != r63[r12]) goto L17;
        r12 = r12 + 1;
        goto L14
    L17:
        return false;
    L19:
        return true;
    L8:
        return super.equals(r6);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int r22) {
        zzg(r22);
        return Boolean.valueOf(this.zzb[r22]);
    }

    @Override // com.google.android.gms.internal.auth.zzdq, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int r02 = 1;
        int r12 = 0;
    L4:
        if (r12 >= this.zzc) goto L6;
        r02 = (r02 * 31) + zzez.zza(this.zzb[r12]);
        r12 = r12 + 1;
        goto L4
    L6:
        return r02;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object r52) {
        if ((r52 instanceof Boolean) == true) goto L5;
        return -1;
    L5:
        boolean r53 = ((Boolean) r52).booleanValue();
        int r02 = this.zzc;
        int r22 = 0;
    L6:
        if (r22 >= r02) goto L11;
        if (this.zzb[r22] == r53) goto L9;
        r22 = r22 + 1;
        goto L6
    L9:
        return r22;
    L11:
        return -1;
    }

    @Override // com.google.android.gms.internal.auth.zzdq, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int r52) {
        zza();
        zzg(r52);
        boolean[] r02 = this.zzb;
        boolean r12 = r02[r52];
        if (r52 >= (this.zzc - 1)) goto L5;
        System.arraycopy(r02, r52 + 1, r02, r52, (r2 - r52) - 1);
    L5:
        this.zzc--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(r12);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int r32, int r42) {
        zza();
        if (r42 < r32) goto L7;
        boolean[] r02 = this.zzb;
        System.arraycopy(r02, r42, r02, r32, this.zzc - r42);
        this.zzc -= r42 - r32;
        ((AbstractList) this).modCount++;
        return;
    L7:
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    @Override // com.google.android.gms.internal.auth.zzdq, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int r32, Object r42) {
        boolean r43 = ((Boolean) r42).booleanValue();
        zza();
        zzg(r32);
        boolean[] r02 = this.zzb;
        boolean r12 = r02[r32];
        r02[r32] = r43;
        return Boolean.valueOf(r12);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.auth.zzey
    public final /* bridge */ /* synthetic */ zzey zzd(int r32) {
        if (r32 < this.zzc) goto L7;
        return new zzdu(Arrays.copyOf(this.zzb, r32), this.zzc);
    L7:
        throw new IllegalArgumentException();
    }

    public final void zze(boolean r6) {
        zza();
        int r02 = this.zzc;
        boolean[] r12 = this.zzb;
        if (r02 != r12.length) goto L5;
        boolean[] r22 = new boolean[r.k(r02, 3, 2, 1)];
        System.arraycopy(r12, 0, r22, 0, r02);
        this.zzb = r22;
    L5:
        boolean[] r03 = this.zzb;
        int r13 = this.zzc;
        this.zzc = r13 + 1;
        r03[r13] = r6;
    }

    private zzdu(boolean[] r12, int r22) {
        this.zzb = r12;
        this.zzc = r22;
    }

    @Override // com.google.android.gms.internal.auth.zzdq, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object r12) {
        zze(((Boolean) r12).booleanValue());
        return true;
    }
}
