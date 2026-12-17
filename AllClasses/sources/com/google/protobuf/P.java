package com.google.protobuf;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class P extends AbstractC0893b implements Q, RandomAccess {

    /* renamed from: b, reason: collision with root package name */
    public final List f10758b;

    static {
        new P();
    }

    public P(ArrayList r22) {
        super(true);
        this.f10758b = r22;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int r22, Object r32) {
        a();
        this.f10758b.add(r22, (String) r32);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.AbstractC0893b, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection r22) {
        return addAll(this.f10758b.size(), r22);
    }

    @Override // com.google.protobuf.Q
    public final List b() {
        return Collections.unmodifiableList(this.f10758b);
    }

    @Override // com.google.protobuf.AbstractC0893b, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        a();
        this.f10758b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.J
    public final J f(int r32) {
        List r02 = this.f10758b;
        if (r32 < r02.size()) goto L7;
        ArrayList r12 = new ArrayList(r32);
        r12.addAll(r02);
        return new P(r12);
    L7:
        throw new IllegalArgumentException();
    }

    @Override // com.google.protobuf.Q
    public final void g(AbstractC0911k r22) {
        a();
        this.f10758b.add(r22);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int r7) {
        List r02 = this.f10758b;
        Object r12 = r02.get(r7);
        if ((r12 instanceof String) == false) goto L6;
        return (String) r12;
    L6:
        if ((r12 instanceof AbstractC0911k) == false) goto L15;
        AbstractC0911k r13 = (AbstractC0911k) r12;
        r13.getClass();
        Charset r22 = K.f10723a;
        if (r13.size() != 0) goto L10;
        String r23 = "";
    L12:
        if (r13.p() == false) goto L19;
        r02.set(r7, r23);
    L19:
        return r23;
    L10:
        r23 = r13.v(r22);
        goto L12
    L15:
        byte[] r14 = (byte[]) r12;
        r23 = new String(r14, K.f10723a);
        x0 r32 = O0.f10757a;
        int r33 = r14.length;
        if (O0.f10757a.U(0, r14, 0, r33) != 0) goto L19;
        r02.set(r7, r23);
        goto L19
    }

    @Override // com.google.protobuf.Q
    public final Q h() {
        if (this.f10789a == true) goto L5;
        return this;
    L5:
        return new G0(this);
    }

    @Override // com.google.protobuf.Q
    public final Object j(int r22) {
        return this.f10758b.get(r22);
    }

    @Override // com.google.protobuf.AbstractC0893b, java.util.AbstractList, java.util.List
    public final Object remove(int r32) {
        a();
        Object r33 = this.f10758b.remove(r32);
        ((AbstractList) this).modCount++;
        if ((r33 instanceof String) == false) goto L6;
        return (String) r33;
    L6:
        if ((r33 instanceof AbstractC0911k) == false) goto L12;
        AbstractC0911k r34 = (AbstractC0911k) r33;
        r34.getClass();
        Charset r02 = K.f10723a;
        if (r34.size() != 0) goto L15;
        return "";
    L15:
        return r34.v(r02);
    L12:
        return new String((byte[]) r33, K.f10723a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int r22, Object r32) {
        a();
        List r02 = this.f10758b;
        Object r23 = r02.set(r22, (String) r32);
        if ((r23 instanceof String) == false) goto L6;
        return (String) r23;
    L6:
        if ((r23 instanceof AbstractC0911k) == false) goto L12;
        AbstractC0911k r24 = (AbstractC0911k) r23;
        r24.getClass();
        Charset r33 = K.f10723a;
        if (r24.size() != 0) goto L15;
        return "";
    L15:
        return r24.v(r33);
    L12:
        return new String((byte[]) r23, K.f10723a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f10758b.size();
    }

    public P() {
        super(false);
        this.f10758b = Collections.emptyList();
    }

    @Override // com.google.protobuf.AbstractC0893b, java.util.AbstractList, java.util.List
    public final boolean addAll(int r22, Collection r32) {
        a();
        if ((r32 instanceof Q) == false) goto L5;
        r32 = ((Q) r32).b();
    L5:
        boolean r23 = this.f10758b.addAll(r22, r32);
        ((AbstractList) this).modCount++;
        return r23;
    }

    public P(int r22) {
        this(new ArrayList(r22));
    }
}
