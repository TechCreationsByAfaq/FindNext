package com.google.android.gms.internal.p002firebaseauthapi;

import A.AbstractC0028w;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* loaded from: classes.dex */
final class zzana<E> extends zzajp<E> implements RandomAccess {
    private static final Object[] zza = null;
    private static final zzana<Object> zzb = null;
    private E[] zzc;
    private int zzd;

    static {
        Object[] r12 = new Object[0];
        zza = r12;
        zzb = new zzana(r12, 0, false);
    }

    public zzana() {
        this(zza, 0, true);
    }

    private static int zzb(int r12) {
        return Math.max(((r12 * 3) / 2) + 1, 10);
    }

    private final String zzc(int r42) {
        return AbstractC0028w.n("Index:", r42, this.zzd, ", Size:");
    }

    public static <E> zzana<E> zzd() {
        return (zzana<E>) zzb;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajp, java.util.AbstractList, java.util.List
    public final void add(int r52, E r6) {
        zza();
        if (r52 < 0) goto L13;
        int r02 = this.zzd;
        if (r52 > r02) goto L13;
        E[] r12 = this.zzc;
        if (r02 >= r12.length) goto L9;
        System.arraycopy(r12, r52, r12, r52 + 1, r02 - r52);
    L10:
        this.zzc[r52] = r6;
        this.zzd++;
        ((AbstractList) this).modCount++;
        return;
    L9:
        E[] r03 = (E[]) new Object[zzb(r12.length)];
        System.arraycopy(this.zzc, 0, r03, 0, r52);
        System.arraycopy(this.zzc, r52, r03, r52 + 1, this.zzd - r52);
        this.zzc = r03;
    L13:
        throw new IndexOutOfBoundsException(zzc(r52));
    }

    @Override // java.util.AbstractList, java.util.List
    public final E get(int r22) {
        zzd(r22);
        return this.zzc[r22];
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajp, java.util.AbstractList, java.util.List
    public final E remove(int r52) {
        zza();
        zzd(r52);
        E[] r02 = this.zzc;
        E r12 = r02[r52];
        if (r52 >= (this.zzd - 1)) goto L5;
        System.arraycopy(r02, r52 + 1, r02, r52, (r2 - r52) - 1);
    L5:
        this.zzd--;
        ((AbstractList) this).modCount++;
        return r12;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajp, java.util.AbstractList, java.util.List
    public final E set(int r32, E r42) {
        zza();
        zzd(r32);
        E[] r02 = this.zzc;
        E r12 = r02[r32];
        r02[r32] = r42;
        ((AbstractList) this).modCount++;
        return r12;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalm
    public final /* synthetic */ zzalm zza(int r42) {
        if (r42 < this.zzd) goto L10;
        if (r42 != 0) goto L6;
        Object[] r43 = zza;
    L8:
        return new zzana(r43, this.zzd, true);
    L6:
        r43 = Arrays.copyOf(this.zzc, r42);
        goto L8
    L10:
        throw new IllegalArgumentException();
    }

    private zzana(E[] r12, int r22, boolean r32) {
        super(r32);
        this.zzc = r12;
        this.zzd = r22;
    }

    private final void zzd(int r22) {
        if (r22 < 0) goto L7;
        if (r22 >= this.zzd) goto L7;
        return;
    L7:
        throw new IndexOutOfBoundsException(zzc(r22));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajp, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(E r42) {
        zza();
        int r02 = this.zzd;
        E[] r12 = this.zzc;
        if (r02 != r12.length) goto L5;
        this.zzc = (E[]) Arrays.copyOf(this.zzc, zzb(r12.length));
    L5:
        E[] r03 = this.zzc;
        int r13 = this.zzd;
        this.zzd = r13 + 1;
        r03[r13] = r42;
        ((AbstractList) this).modCount++;
        return true;
    }
}
