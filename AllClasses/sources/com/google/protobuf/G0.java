package com.google.protobuf;

import java.util.AbstractList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class G0 extends AbstractList implements Q, RandomAccess {

    /* renamed from: a, reason: collision with root package name */
    public final P f10721a;

    public G0(P r12) {
        this.f10721a = r12;
    }

    @Override // com.google.protobuf.Q
    public final List b() {
        return Collections.unmodifiableList(this.f10721a.f10758b);
    }

    @Override // com.google.protobuf.Q
    public final void g(AbstractC0911k r12) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int r22) {
        return (String) this.f10721a.get(r22);
    }

    @Override // com.google.protobuf.Q
    public final Q h() {
        return this;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        F0 r02 = new F0();
        r02.f10717a = this.f10721a.iterator();
        return r02;
    }

    @Override // com.google.protobuf.Q
    public final Object j(int r22) {
        return this.f10721a.f10758b.get(r22);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int r32) {
        E0 r02 = new E0();
        r02.f10716a = this.f10721a.listIterator(r32);
        return r02;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f10721a.f10758b.size();
    }
}
