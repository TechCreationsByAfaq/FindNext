package com.google.android.recaptcha.internal;

import A.AbstractC0028w;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* loaded from: classes.dex */
final class zzot extends zzkr implements RandomAccess {
    private static final Object[] zza = null;
    private static final zzot zzb = null;
    private Object[] zzc;
    private int zzd;

    static {
        Object[] r12 = new Object[0];
        zza = r12;
        zzb = new zzot(r12, 0, false);
    }

    public zzot() {
        this(zza, 0, true);
    }

    public static zzot zze() {
        return zzb;
    }

    private static int zzg(int r12) {
        return Math.max(((r12 * 3) / 2) + 1, 10);
    }

    private final String zzh(int r42) {
        return AbstractC0028w.n("Index:", r42, this.zzd, ", Size:");
    }

    private final void zzi(int r22) {
        if (r22 < 0) goto L7;
        if (r22 >= this.zzd) goto L7;
        return;
    L7:
        throw new IndexOutOfBoundsException(zzh(r22));
    }

    @Override // com.google.android.recaptcha.internal.zzkr, java.util.AbstractList, java.util.List
    public final void add(int r52, Object r6) {
        zza();
        if (r52 < 0) goto L13;
        int r02 = this.zzd;
        if (r52 > r02) goto L13;
        int r12 = r52 + 1;
        Object[] r22 = this.zzc;
        int r32 = r22.length;
        if (r02 >= r32) goto L9;
        System.arraycopy(r22, r52, r22, r12, r02 - r52);
    L10:
        this.zzc[r52] = r6;
        this.zzd++;
        ((AbstractList) this).modCount++;
        return;
    L9:
        Object[] r03 = new Object[zzg(r32)];
        System.arraycopy(this.zzc, 0, r03, 0, r52);
        System.arraycopy(this.zzc, r52, r03, r12, this.zzd - r52);
        this.zzc = r03;
    L13:
        throw new IndexOutOfBoundsException(zzh(r52));
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int r22) {
        zzi(r22);
        return this.zzc[r22];
    }

    @Override // com.google.android.recaptcha.internal.zzkr, java.util.AbstractList, java.util.List
    public final Object remove(int r52) {
        zza();
        zzi(r52);
        Object[] r02 = this.zzc;
        Object r12 = r02[r52];
        if (r52 >= (this.zzd - 1)) goto L5;
        System.arraycopy(r02, r52 + 1, r02, r52, (r2 - r52) - 1);
    L5:
        this.zzd--;
        ((AbstractList) this).modCount++;
        return r12;
    }

    @Override // com.google.android.recaptcha.internal.zzkr, java.util.AbstractList, java.util.List
    public final Object set(int r32, Object r42) {
        zza();
        zzi(r32);
        Object[] r02 = this.zzc;
        Object r12 = r02[r32];
        r02[r32] = r42;
        ((AbstractList) this).modCount++;
        return r12;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzd;
    }

    @Override // com.google.android.recaptcha.internal.zznk
    public final /* bridge */ /* synthetic */ zznk zzd(int r42) {
        if (r42 < this.zzd) goto L10;
        if (r42 != 0) goto L6;
        Object[] r43 = zza;
    L8:
        return new zzot(r43, this.zzd, true);
    L6:
        r43 = Arrays.copyOf(this.zzc, r42);
        goto L8
    L10:
        throw new IllegalArgumentException();
    }

    public final void zzf(int r22) {
        int r02 = this.zzc.length;
        if (r22 > r02) goto L5;
        return;
    L5:
        if (r02 == 0) goto L10;
    L6:
        if (r02 >= r22) goto L8;
        r02 = zzg(r02);
        goto L6
    L8:
        this.zzc = Arrays.copyOf(this.zzc, r02);
        return;
    L10:
        this.zzc = new Object[Math.max(r22, 10)];
    }

    private zzot(Object[] r12, int r22, boolean r32) {
        super(r32);
        this.zzc = r12;
        this.zzd = r22;
    }

    @Override // com.google.android.recaptcha.internal.zzkr, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object r42) {
        zza();
        int r02 = this.zzd;
        int r12 = this.zzc.length;
        if (r02 != r12) goto L5;
        this.zzc = Arrays.copyOf(this.zzc, zzg(r12));
    L5:
        Object[] r03 = this.zzc;
        int r13 = this.zzd;
        this.zzd = r13 + 1;
        r03[r13] = r42;
        ((AbstractList) this).modCount++;
        return true;
    }
}
