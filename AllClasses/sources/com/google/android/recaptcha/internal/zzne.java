package com.google.android.recaptcha.internal;

import A.AbstractC0028w;
import com.google.android.gms.common.api.f;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* loaded from: classes.dex */
final class zzne extends zzkr implements RandomAccess, zzni, zzor {
    private static final int[] zza = null;
    private static final zzne zzb = null;
    private int[] zzc;
    private int zzd;

    static {
        int[] r12 = new int[0];
        zza = r12;
        zzb = new zzne(r12, 0, false);
    }

    public zzne() {
        this(zza, 0, true);
    }

    public static zzne zzf() {
        return zzb;
    }

    private static int zzj(int r12) {
        return Math.max(((r12 * 3) / 2) + 1, 10);
    }

    private final String zzk(int r42) {
        return AbstractC0028w.n("Index:", r42, this.zzd, ", Size:");
    }

    private final void zzl(int r22) {
        if (r22 < 0) goto L7;
        if (r22 >= this.zzd) goto L7;
        return;
    L7:
        throw new IndexOutOfBoundsException(zzk(r22));
    }

    @Override // com.google.android.recaptcha.internal.zzkr, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int r52, Object r6) {
        int r62 = ((Integer) r6).intValue();
        zza();
        if (r52 < 0) goto L13;
        int r02 = this.zzd;
        if (r52 > r02) goto L13;
        int r12 = r52 + 1;
        int[] r22 = this.zzc;
        int r32 = r22.length;
        if (r02 >= r32) goto L9;
        System.arraycopy(r22, r52, r22, r12, r02 - r52);
    L10:
        this.zzc[r52] = r62;
        this.zzd++;
        ((AbstractList) this).modCount++;
        return;
    L9:
        int[] r03 = new int[zzj(r32)];
        System.arraycopy(this.zzc, 0, r03, 0, r52);
        System.arraycopy(this.zzc, r52, r03, r12, this.zzd - r52);
        this.zzc = r03;
    L13:
        throw new IndexOutOfBoundsException(zzk(r52));
    }

    @Override // com.google.android.recaptcha.internal.zzkr, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection r6) {
        zza();
        byte[] r02 = zznl.zzb;
        r6.getClass();
        if ((r6 instanceof zzne) == false) goto L5;
        zzne r62 = (zzne) r6;
        int r03 = r62.zzd;
        if (r03 != 0) goto L9;
        return false;
    L9:
        int r22 = this.zzd;
        if ((f.API_PRIORITY_OTHER - r22) < r03) goto L17;
        int r23 = r22 + r03;
        int[] r04 = this.zzc;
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
    public final boolean equals(Object r6) {
        if (this != r6) goto L6;
        return true;
    L6:
        if ((r6 instanceof zzne) == false) goto L8;
        zzne r62 = (zzne) r6;
        if (this.zzd == r62.zzd) goto L12;
        return false;
    L12:
        int[] r63 = r62.zzc;
        int r12 = 0;
    L14:
        if (r12 >= this.zzd) goto L19;
        if (this.zzc[r12] != r63[r12]) goto L17;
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
        zzl(r22);
        return Integer.valueOf(this.zzc[r22]);
    }

    @Override // com.google.android.recaptcha.internal.zzkr, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int r02 = 0;
        int r12 = 1;
    L4:
        if (r02 >= this.zzd) goto L6;
        r12 = (r12 * 31) + this.zzc[r02];
        r02 = r02 + 1;
        goto L4
    L6:
        return r12;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object r52) {
        if ((r52 instanceof Integer) == true) goto L5;
        return -1;
    L5:
        int r53 = ((Integer) r52).intValue();
        int r02 = this.zzd;
        int r22 = 0;
    L6:
        if (r22 >= r02) goto L11;
        if (this.zzc[r22] == r53) goto L9;
        r22 = r22 + 1;
        goto L6
    L9:
        return r22;
    L11:
        return -1;
    }

    @Override // com.google.android.recaptcha.internal.zzkr, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int r52) {
        zza();
        zzl(r52);
        int[] r02 = this.zzc;
        int r12 = r02[r52];
        if (r52 >= (this.zzd - 1)) goto L5;
        System.arraycopy(r02, r52 + 1, r02, r52, (r2 - r52) - 1);
    L5:
        this.zzd--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(r12);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int r32, int r42) {
        zza();
        if (r42 < r32) goto L7;
        int[] r02 = this.zzc;
        System.arraycopy(r02, r42, r02, r32, this.zzd - r42);
        this.zzd -= r42 - r32;
        ((AbstractList) this).modCount++;
        return;
    L7:
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    @Override // com.google.android.recaptcha.internal.zzkr, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int r32, Object r42) {
        int r43 = ((Integer) r42).intValue();
        zza();
        zzl(r32);
        int[] r02 = this.zzc;
        int r12 = r02[r32];
        r02[r32] = r43;
        return Integer.valueOf(r12);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzd;
    }

    @Override // com.google.android.recaptcha.internal.zznk
    public final /* bridge */ /* synthetic */ zznk zzd(int r12) {
        return zzg(r12);
    }

    public final int zze(int r22) {
        zzl(r22);
        return this.zzc[r22];
    }

    @Override // com.google.android.recaptcha.internal.zzni
    public final zzni zzg(int r42) {
        if (r42 < this.zzd) goto L10;
        if (r42 != 0) goto L6;
        int[] r43 = zza;
    L8:
        return new zzne(r43, this.zzd, true);
    L6:
        r43 = Arrays.copyOf(this.zzc, r42);
        goto L8
    L10:
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.recaptcha.internal.zzni
    public final void zzh(int r52) {
        zza();
        int r02 = this.zzd;
        int r12 = this.zzc.length;
        if (r02 != r12) goto L5;
        int[] r03 = new int[zzj(r12)];
        System.arraycopy(this.zzc, 0, r03, 0, this.zzd);
        this.zzc = r03;
    L5:
        int[] r04 = this.zzc;
        int r13 = this.zzd;
        this.zzd = r13 + 1;
        r04[r13] = r52;
    }

    public final void zzi(int r22) {
        int r02 = this.zzc.length;
        if (r22 > r02) goto L5;
        return;
    L5:
        if (r02 == 0) goto L10;
    L6:
        if (r02 >= r22) goto L8;
        r02 = zzj(r02);
        goto L6
    L8:
        this.zzc = Arrays.copyOf(this.zzc, r02);
        return;
    L10:
        this.zzc = new int[Math.max(r22, 10)];
    }

    private zzne(int[] r12, int r22, boolean r32) {
        super(r32);
        this.zzc = r12;
        this.zzd = r22;
    }

    @Override // com.google.android.recaptcha.internal.zzkr, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object r12) {
        zzh(((Integer) r12).intValue());
        return true;
    }
}
