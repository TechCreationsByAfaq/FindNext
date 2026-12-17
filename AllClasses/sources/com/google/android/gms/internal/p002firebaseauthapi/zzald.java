package com.google.android.gms.internal.p002firebaseauthapi;

import A.AbstractC0028w;
import com.google.android.gms.common.api.f;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* loaded from: classes.dex */
final class zzald extends zzajp<Float> implements zzalm<Float>, RandomAccess {
    private static final float[] zza = null;
    private float[] zzb;
    private int zzc;

    static {
        float[] r12 = new float[0];
        zza = r12;
        new zzald(r12, 0, false);
    }

    public zzald() {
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
    public final /* synthetic */ void add(int r52, Object r6) {
        float r62 = ((Float) r6).floatValue();
        zza();
        if (r52 < 0) goto L13;
        int r02 = this.zzc;
        if (r52 > r02) goto L13;
        float[] r12 = this.zzb;
        if (r02 >= r12.length) goto L9;
        System.arraycopy(r12, r52, r12, r52 + 1, r02 - r52);
    L10:
        this.zzb[r52] = r62;
        this.zzc++;
        ((AbstractList) this).modCount++;
        return;
    L9:
        float[] r03 = new float[zzd(r12.length)];
        System.arraycopy(this.zzb, 0, r03, 0, r52);
        System.arraycopy(this.zzb, r52, r03, r52 + 1, this.zzc - r52);
        this.zzb = r03;
    L13:
        throw new IndexOutOfBoundsException(zze(r52));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajp, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Float> r6) {
        zza();
        zzalh.zza(r6);
        if ((r6 instanceof zzald) == false) goto L5;
        zzald r62 = (zzald) r6;
        int r02 = r62.zzc;
        if (r02 != 0) goto L9;
        return false;
    L9:
        int r22 = this.zzc;
        if ((f.API_PRIORITY_OTHER - r22) < r02) goto L17;
        int r23 = r22 + r02;
        float[] r03 = this.zzb;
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
        if ((r6 instanceof zzald) == false) goto L8;
        zzald r62 = (zzald) r6;
        if (this.zzc == r62.zzc) goto L12;
        return false;
    L12:
        float[] r63 = r62.zzb;
        int r12 = 0;
    L14:
        if (r12 >= this.zzc) goto L19;
        if (Float.floatToIntBits(this.zzb[r12]) != Float.floatToIntBits(r63[r12])) goto L17;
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
        return Float.valueOf(zzb(r12));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajp, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int r02 = 1;
        int r12 = 0;
    L4:
        if (r12 >= this.zzc) goto L6;
        r02 = (r02 * 31) + Float.floatToIntBits(this.zzb[r12]);
        r12 = r12 + 1;
        goto L4
    L6:
        return r02;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object r52) {
        if ((r52 instanceof Float) == true) goto L5;
        return -1;
    L5:
        float r53 = ((Float) r52).floatValue();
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
        zzf(r52);
        float[] r02 = this.zzb;
        float r12 = r02[r52];
        if (r52 >= (this.zzc - 1)) goto L5;
        System.arraycopy(r02, r52 + 1, r02, r52, (r2 - r52) - 1);
    L5:
        this.zzc--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(r12);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int r32, int r42) {
        zza();
        if (r42 < r32) goto L7;
        float[] r02 = this.zzb;
        System.arraycopy(r02, r42, r02, r32, this.zzc - r42);
        this.zzc -= r42 - r32;
        ((AbstractList) this).modCount++;
        return;
    L7:
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajp, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int r32, Object r42) {
        float r43 = ((Float) r42).floatValue();
        zza();
        zzf(r32);
        float[] r02 = this.zzb;
        float r12 = r02[r32];
        r02[r32] = r43;
        return Float.valueOf(r12);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalm
    public final /* synthetic */ zzalm<Float> zza(int r42) {
        if (r42 < this.zzc) goto L10;
        if (r42 != 0) goto L6;
        float[] r43 = zza;
    L8:
        return new zzald(r43, this.zzc, true);
    L6:
        r43 = Arrays.copyOf(this.zzb, r42);
        goto L8
    L10:
        throw new IllegalArgumentException();
    }

    public final float zzb(int r22) {
        zzf(r22);
        return this.zzb[r22];
    }

    public final void zzc(int r32) {
        float[] r02 = this.zzb;
        if (r32 > r02.length) goto L6;
        return;
    L6:
        if (r02.length != 0) goto L9;
        this.zzb = new float[Math.max(r32, 10)];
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

    private zzald(float[] r12, int r22, boolean r32) {
        super(r32);
        this.zzb = r12;
        this.zzc = r22;
    }

    public final void zza(float r52) {
        zza();
        int r02 = this.zzc;
        float[] r12 = this.zzb;
        if (r02 != r12.length) goto L5;
        float[] r03 = new float[zzd(r12.length)];
        System.arraycopy(this.zzb, 0, r03, 0, this.zzc);
        this.zzb = r03;
    L5:
        float[] r04 = this.zzb;
        int r13 = this.zzc;
        this.zzc = r13 + 1;
        r04[r13] = r52;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajp, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* synthetic */ boolean add(Object r12) {
        zza(((Float) r12).floatValue());
        return true;
    }
}
