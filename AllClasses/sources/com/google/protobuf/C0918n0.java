package com.google.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* renamed from: com.google.protobuf.n0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0918n0 extends AbstractC0893b implements RandomAccess {

    /* renamed from: d, reason: collision with root package name */
    public static final C0918n0 f10849d = null;

    /* renamed from: b, reason: collision with root package name */
    public Object[] f10850b;

    /* renamed from: c, reason: collision with root package name */
    public int f10851c;

    static {
        f10849d = new C0918n0(new Object[0], 0, false);
    }

    public C0918n0(Object[] r12, int r22, boolean r32) {
        super(r32);
        this.f10850b = r12;
        this.f10851c = r22;
    }

    @Override // com.google.protobuf.AbstractC0893b, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object r52) {
        a();
        int r02 = this.f10851c;
        Object[] r12 = this.f10850b;
        if (r02 != r12.length) goto L5;
        this.f10850b = Arrays.copyOf(r12, ((r02 * 3) / 2) + 1);
    L5:
        Object[] r03 = this.f10850b;
        int r13 = this.f10851c;
        this.f10851c = r13 + 1;
        r03[r13] = r52;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final void d(int r42) {
        if (r42 >= 0) goto L4;
    L6:
        StringBuilder r43 = f5.f.u("Index:", r42, ", Size:");
        r43.append(this.f10851c);
        throw new IndexOutOfBoundsException(r43.toString());
    L4:
        if (r42 >= this.f10851c) goto L6;
    }

    @Override // com.google.protobuf.J
    public final J f(int r42) {
        if (r42 < this.f10851c) goto L7;
        return new C0918n0(Arrays.copyOf(this.f10850b, r42), this.f10851c, true);
    L7:
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int r22) {
        d(r22);
        return this.f10850b[r22];
    }

    @Override // com.google.protobuf.AbstractC0893b, java.util.AbstractList, java.util.List
    public final Object remove(int r52) {
        a();
        d(r52);
        Object[] r02 = this.f10850b;
        Object r12 = r02[r52];
        if (r52 >= (this.f10851c - 1)) goto L5;
        System.arraycopy(r02, r52 + 1, r02, r52, (r2 - r52) - 1);
    L5:
        this.f10851c--;
        ((AbstractList) this).modCount++;
        return r12;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int r32, Object r42) {
        a();
        d(r32);
        Object[] r02 = this.f10850b;
        Object r12 = r02[r32];
        r02[r32] = r42;
        ((AbstractList) this).modCount++;
        return r12;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f10851c;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int r6, Object r7) {
        a();
        if (r6 < 0) goto L12;
        int r02 = this.f10851c;
        if (r6 > r02) goto L12;
        Object[] r12 = this.f10850b;
        if (r02 >= r12.length) goto L9;
        System.arraycopy(r12, r6, r12, r6 + 1, r02 - r6);
    L10:
        this.f10850b[r6] = r7;
        this.f10851c++;
        ((AbstractList) this).modCount++;
        return;
    L9:
        Object[] r03 = new Object[S0.r.k(r02, 3, 2, 1)];
        System.arraycopy(r12, 0, r03, 0, r6);
        System.arraycopy(this.f10850b, r6, r03, r6 + 1, this.f10851c - r6);
        this.f10850b = r03;
    L12:
        StringBuilder r62 = f5.f.u("Index:", r6, ", Size:");
        r62.append(this.f10851c);
        throw new IndexOutOfBoundsException(r62.toString());
    }
}
