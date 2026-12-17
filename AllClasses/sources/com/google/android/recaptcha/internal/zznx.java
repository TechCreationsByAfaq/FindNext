package com.google.android.recaptcha.internal;

import A.AbstractC0028w;
import com.google.android.gms.common.api.f;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* loaded from: classes.dex */
final class zznx extends zzkr implements RandomAccess, zznj, zzor {
    private static final long[] zza = null;
    private static final zznx zzb = null;
    private long[] zzc;
    private int zzd;

    static {
        long[] r12 = new long[0];
        zza = r12;
        zzb = new zznx(r12, 0, false);
    }

    public zznx() {
        this(zza, 0, true);
    }

    public static zznx zzf() {
        return zzb;
    }

    private static int zzi(int r12) {
        return Math.max(((r12 * 3) / 2) + 1, 10);
    }

    private final String zzj(int r42) {
        return AbstractC0028w.n("Index:", r42, this.zzd, ", Size:");
    }

    private final void zzk(int r22) {
        if (r22 < 0) goto L7;
        if (r22 >= this.zzd) goto L7;
        return;
    L7:
        throw new IndexOutOfBoundsException(zzj(r22));
    }

    @Override // com.google.android.recaptcha.internal.zzkr, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int r6, Object r7) {
        long r02 = ((Long) r7).longValue();
        zza();
        if (r6 < 0) goto L13;
        int r72 = this.zzd;
        if (r6 > r72) goto L13;
        int r22 = r6 + 1;
        long[] r32 = this.zzc;
        int r42 = r32.length;
        if (r72 >= r42) goto L9;
        System.arraycopy(r32, r6, r32, r22, r72 - r6);
    L10:
        this.zzc[r6] = r02;
        this.zzd++;
        ((AbstractList) this).modCount++;
        return;
    L9:
        long[] r73 = new long[zzi(r42)];
        System.arraycopy(this.zzc, 0, r73, 0, r6);
        System.arraycopy(this.zzc, r6, r73, r22, this.zzd - r6);
        this.zzc = r73;
    L13:
        throw new IndexOutOfBoundsException(zzj(r6));
    }

    @Override // com.google.android.recaptcha.internal.zzkr, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection r6) {
        zza();
        byte[] r02 = zznl.zzb;
        r6.getClass();
        if ((r6 instanceof zznx) == false) goto L5;
        zznx r62 = (zznx) r6;
        int r03 = r62.zzd;
        if (r03 != 0) goto L9;
        return false;
    L9:
        int r22 = this.zzd;
        if ((f.API_PRIORITY_OTHER - r22) < r03) goto L17;
        int r23 = r22 + r03;
        long[] r04 = this.zzc;
        if (r23 <= r04.length) goto L14;
        this.zzc = Arrays.copyOf(r04, r23);
    L14:
        System.arraycopy(r62.zzc, 0, this.zzc, this.zzd, r62.zzd);
        this.zzd = r23;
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

    @Override // com.google.android.recaptcha.internal.zzkr, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object r9) {
        if (this != r9) goto L6;
        return true;
    L6:
        if ((r9 instanceof zznx) == false) goto L8;
        zznx r92 = (zznx) r9;
        if (this.zzd == r92.zzd) goto L12;
        return false;
    L12:
        long[] r93 = r92.zzc;
        int r12 = 0;
    L14:
        if (r12 >= this.zzd) goto L19;
        if (this.zzc[r12] != r93[r12]) goto L17;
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
        zzk(r42);
        return Long.valueOf(this.zzc[r42]);
    }

    @Override // com.google.android.recaptcha.internal.zzkr, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int r02 = 0;
        int r22 = 1;
    L4:
        if (r02 >= this.zzd) goto L6;
        long r42 = this.zzc[r02];
        byte[] r32 = zznl.zzb;
        r22 = (r22 * 31) + ((int) (r42 ^ (r42 >>> 32)));
        r02 = r02 + 1;
        goto L4
    L6:
        return r22;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object r8) {
        if ((r8 instanceof Long) == true) goto L5;
        return -1;
    L5:
        long r22 = ((Long) r8).longValue();
        int r82 = this.zzd;
        int r02 = 0;
    L6:
        if (r02 >= r82) goto L11;
        if (this.zzc[r02] == r22) goto L9;
        r02 = r02 + 1;
        goto L6
    L9:
        return r02;
    L11:
        return -1;
    }

    @Override // com.google.android.recaptcha.internal.zzkr, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int r6) {
        zza();
        zzk(r6);
        long[] r02 = this.zzc;
        long r12 = r02[r6];
        if (r6 >= (this.zzd - 1)) goto L5;
        System.arraycopy(r02, r6 + 1, r02, r6, (r3 - r6) - 1);
    L5:
        this.zzd--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(r12);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int r32, int r42) {
        zza();
        if (r42 < r32) goto L7;
        long[] r02 = this.zzc;
        System.arraycopy(r02, r42, r02, r32, this.zzd - r42);
        this.zzd -= r42 - r32;
        ((AbstractList) this).modCount++;
        return;
    L7:
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    @Override // com.google.android.recaptcha.internal.zzkr, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int r52, Object r6) {
        long r02 = ((Long) r6).longValue();
        zza();
        zzk(r52);
        long[] r62 = this.zzc;
        long r22 = r62[r52];
        r62[r52] = r02;
        return Long.valueOf(r22);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzd;
    }

    @Override // com.google.android.recaptcha.internal.zznk
    public final /* bridge */ /* synthetic */ zznk zzd(int r42) {
        if (r42 < this.zzd) goto L10;
        if (r42 != 0) goto L6;
        long[] r43 = zza;
    L8:
        return new zznx(r43, this.zzd, true);
    L6:
        r43 = Arrays.copyOf(this.zzc, r42);
        goto L8
    L10:
        throw new IllegalArgumentException();
    }

    public final long zze(int r42) {
        zzk(r42);
        return this.zzc[r42];
    }

    public final void zzg(long r52) {
        zza();
        int r02 = this.zzd;
        int r12 = this.zzc.length;
        if (r02 != r12) goto L5;
        long[] r03 = new long[zzi(r12)];
        System.arraycopy(this.zzc, 0, r03, 0, this.zzd);
        this.zzc = r03;
    L5:
        long[] r04 = this.zzc;
        int r13 = this.zzd;
        this.zzd = r13 + 1;
        r04[r13] = r52;
    }

    public final void zzh(int r22) {
        int r02 = this.zzc.length;
        if (r22 > r02) goto L5;
        return;
    L5:
        if (r02 == 0) goto L10;
    L6:
        if (r02 >= r22) goto L8;
        r02 = zzi(r02);
        goto L6
    L8:
        this.zzc = Arrays.copyOf(this.zzc, r02);
        return;
    L10:
        this.zzc = new long[Math.max(r22, 10)];
    }

    private zznx(long[] r12, int r22, boolean r32) {
        super(r32);
        this.zzc = r12;
        this.zzd = r22;
    }

    @Override // com.google.android.recaptcha.internal.zzkr, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object r32) {
        zzg(((Long) r32).longValue());
        return true;
    }
}
