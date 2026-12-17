package com.google.protobuf;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class G extends AbstractC0893b implements I, RandomAccess, InterfaceC0914l0 {

    /* renamed from: d, reason: collision with root package name */
    public static final G f10718d = null;

    /* renamed from: b, reason: collision with root package name */
    public int[] f10719b;

    /* renamed from: c, reason: collision with root package name */
    public int f10720c;

    static {
        f10718d = new G(new int[0], 0, false);
    }

    public G(int[] r12, int r22, boolean r32) {
        super(r32);
        this.f10719b = r12;
        this.f10720c = r22;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int r6, Object r7) {
        int r72 = ((Integer) r7).intValue();
        a();
        if (r6 < 0) goto L12;
        int r02 = this.f10720c;
        if (r6 > r02) goto L12;
        int[] r12 = this.f10719b;
        if (r02 >= r12.length) goto L9;
        System.arraycopy(r12, r6, r12, r6 + 1, r02 - r6);
    L10:
        this.f10719b[r6] = r72;
        this.f10720c++;
        ((AbstractList) this).modCount++;
        return;
    L9:
        int[] r03 = new int[S0.r.k(r02, 3, 2, 1)];
        System.arraycopy(r12, 0, r03, 0, r6);
        System.arraycopy(this.f10719b, r6, r03, r6 + 1, this.f10720c - r6);
        this.f10719b = r03;
    L12:
        StringBuilder r62 = f5.f.u("Index:", r6, ", Size:");
        r62.append(this.f10720c);
        throw new IndexOutOfBoundsException(r62.toString());
    }

    @Override // com.google.protobuf.AbstractC0893b, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection r6) {
        a();
        Charset r02 = K.f10723a;
        r6.getClass();
        if ((r6 instanceof G) == false) goto L5;
        G r62 = (G) r6;
        int r03 = r62.f10720c;
        if (r03 != 0) goto L9;
        return false;
    L9:
        int r22 = this.f10720c;
        if ((com.google.android.gms.common.api.f.API_PRIORITY_OTHER - r22) < r03) goto L17;
        int r23 = r22 + r03;
        int[] r04 = this.f10719b;
        if (r23 <= r04.length) goto L14;
        this.f10719b = Arrays.copyOf(r04, r23);
    L14:
        System.arraycopy(r62.f10719b, 0, this.f10719b, this.f10720c, r62.f10720c);
        this.f10720c = r23;
        ((AbstractList) this).modCount++;
        return true;
    L17:
        throw new OutOfMemoryError();
    L5:
        return super.addAll(r6);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object r22) {
        if (indexOf(r22) == (-1)) goto L5;
        return true;
    L5:
        return false;
    }

    public final void d(int r6) {
        a();
        int r02 = this.f10720c;
        int[] r12 = this.f10719b;
        if (r02 != r12.length) goto L5;
        int[] r22 = new int[S0.r.k(r02, 3, 2, 1)];
        System.arraycopy(r12, 0, r22, 0, r02);
        this.f10719b = r22;
    L5:
        int[] r03 = this.f10719b;
        int r13 = this.f10720c;
        this.f10720c = r13 + 1;
        r03[r13] = r6;
    }

    public final void e(int r42) {
        if (r42 >= 0) goto L4;
    L6:
        StringBuilder r43 = f5.f.u("Index:", r42, ", Size:");
        r43.append(this.f10720c);
        throw new IndexOutOfBoundsException(r43.toString());
    L4:
        if (r42 >= this.f10720c) goto L6;
    }

    @Override // com.google.protobuf.AbstractC0893b, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object r6) {
        if (this != r6) goto L6;
        return true;
    L6:
        if ((r6 instanceof G) == false) goto L8;
        G r62 = (G) r6;
        if (this.f10720c == r62.f10720c) goto L12;
        return false;
    L12:
        int[] r63 = r62.f10719b;
        int r12 = 0;
    L14:
        if (r12 >= this.f10720c) goto L19;
        if (this.f10719b[r12] != r63[r12]) goto L17;
        r12 = r12 + 1;
        goto L14
    L17:
        return false;
    L19:
        return true;
    L8:
        return super.equals(r6);
    }

    @Override // com.google.protobuf.J
    public final J f(int r42) {
        if (r42 < this.f10720c) goto L7;
        return new G(Arrays.copyOf(this.f10719b, r42), this.f10720c, true);
    L7:
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int r22) {
        e(r22);
        return Integer.valueOf(this.f10719b[r22]);
    }

    @Override // com.google.protobuf.AbstractC0893b, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int r02 = 1;
        int r12 = 0;
    L4:
        if (r12 >= this.f10720c) goto L6;
        r02 = (r02 * 31) + this.f10719b[r12];
        r12 = r12 + 1;
        goto L4
    L6:
        return r02;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object r52) {
        if ((r52 instanceof Integer) == true) goto L5;
        return -1;
    L5:
        int r53 = ((Integer) r52).intValue();
        int r02 = this.f10720c;
        int r22 = 0;
    L6:
        if (r22 >= r02) goto L11;
        if (this.f10719b[r22] == r53) goto L9;
        r22 = r22 + 1;
        goto L6
    L9:
        return r22;
    L11:
        return -1;
    }

    @Override // com.google.protobuf.AbstractC0893b, java.util.AbstractList, java.util.List
    public final Object remove(int r52) {
        a();
        e(r52);
        int[] r02 = this.f10719b;
        int r12 = r02[r52];
        if (r52 >= (this.f10720c - 1)) goto L5;
        System.arraycopy(r02, r52 + 1, r02, r52, (r2 - r52) - 1);
    L5:
        this.f10720c--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(r12);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int r32, int r42) {
        a();
        if (r42 < r32) goto L7;
        int[] r02 = this.f10719b;
        System.arraycopy(r02, r42, r02, r32, this.f10720c - r42);
        this.f10720c -= r42 - r32;
        ((AbstractList) this).modCount++;
        return;
    L7:
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int r32, Object r42) {
        int r43 = ((Integer) r42).intValue();
        a();
        e(r32);
        int[] r02 = this.f10719b;
        int r12 = r02[r32];
        r02[r32] = r43;
        return Integer.valueOf(r12);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f10720c;
    }

    @Override // com.google.protobuf.AbstractC0893b, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object r12) {
        d(((Integer) r12).intValue());
        return true;
    }
}
