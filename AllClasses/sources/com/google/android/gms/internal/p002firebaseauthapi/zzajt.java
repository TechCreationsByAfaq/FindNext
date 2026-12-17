package com.google.android.gms.internal.p002firebaseauthapi;

import A.AbstractC0028w;
import com.google.android.gms.common.api.f;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* loaded from: classes.dex */
final class zzajt extends zzajp<Boolean> implements zzalm<Boolean>, RandomAccess {
    private static final boolean[] zza = null;
    private boolean[] zzb;
    private int zzc;

    static {
        boolean[] r12 = new boolean[0];
        zza = r12;
        new zzajt(r12, 0, false);
    }

    public zzajt() {
        this(zza, 0, true);
    }

    private static int zzc(int r12) {
        return Math.max(((r12 * 3) / 2) + 1, 10);
    }

    private final String zzd(int r42) {
        return AbstractC0028w.n("Index:", r42, this.zzc, ", Size:");
    }

    private final void zze(int r22) {
        if (r22 < 0) goto L7;
        if (r22 >= this.zzc) goto L7;
        return;
    L7:
        throw new IndexOutOfBoundsException(zzd(r22));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajp, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int r52, Object r6) {
        boolean r62 = ((Boolean) r6).booleanValue();
        zza();
        if (r52 < 0) goto L13;
        int r02 = this.zzc;
        if (r52 > r02) goto L13;
        boolean[] r12 = this.zzb;
        if (r02 >= r12.length) goto L9;
        System.arraycopy(r12, r52, r12, r52 + 1, r02 - r52);
    L10:
        this.zzb[r52] = r62;
        this.zzc++;
        ((AbstractList) this).modCount++;
        return;
    L9:
        boolean[] r03 = new boolean[zzc(r12.length)];
        System.arraycopy(this.zzb, 0, r03, 0, r52);
        System.arraycopy(this.zzb, r52, r03, r52 + 1, this.zzc - r52);
        this.zzb = r03;
    L13:
        throw new IndexOutOfBoundsException(zzd(r52));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajp, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Boolean> r6) {
        zza();
        zzalh.zza(r6);
        if ((r6 instanceof zzajt) == false) goto L5;
        zzajt r62 = (zzajt) r6;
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

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajp, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object r6) {
        if (this != r6) goto L6;
        return true;
    L6:
        if ((r6 instanceof zzajt) == false) goto L8;
        zzajt r62 = (zzajt) r6;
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
    public final /* synthetic */ Object get(int r12) {
        return Boolean.valueOf(zzb(r12));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajp, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int r02 = 1;
        int r12 = 0;
    L4:
        if (r12 >= this.zzc) goto L6;
        r02 = (r02 * 31) + zzalh.zza(this.zzb[r12]);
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
        int r02 = size();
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

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajp, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int r52) {
        zza();
        zze(r52);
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

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajp, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int r32, Object r42) {
        boolean r43 = ((Boolean) r42).booleanValue();
        zza();
        zze(r32);
        boolean[] r02 = this.zzb;
        boolean r12 = r02[r32];
        r02[r32] = r43;
        return Boolean.valueOf(r12);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalm
    public final /* synthetic */ zzalm<Boolean> zza(int r42) {
        if (r42 < this.zzc) goto L10;
        if (r42 != 0) goto L6;
        boolean[] r43 = zza;
    L8:
        return new zzajt(r43, this.zzc, true);
    L6:
        r43 = Arrays.copyOf(this.zzb, r42);
        goto L8
    L10:
        throw new IllegalArgumentException();
    }

    public final boolean zzb(int r22) {
        zze(r22);
        return this.zzb[r22];
    }

    private zzajt(boolean[] r12, int r22, boolean r32) {
        super(r32);
        this.zzb = r12;
        this.zzc = r22;
    }

    public final void zza(boolean r52) {
        zza();
        int r02 = this.zzc;
        boolean[] r12 = this.zzb;
        if (r02 != r12.length) goto L5;
        boolean[] r03 = new boolean[zzc(r12.length)];
        System.arraycopy(this.zzb, 0, r03, 0, this.zzc);
        this.zzb = r03;
    L5:
        boolean[] r04 = this.zzb;
        int r13 = this.zzc;
        this.zzc = r13 + 1;
        r04[r13] = r52;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajp, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* synthetic */ boolean add(Object r12) {
        zza(((Boolean) r12).booleanValue());
        return true;
    }
}
