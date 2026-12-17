package com.google.protobuf;

import java.util.ListIterator;

/* loaded from: classes.dex */
public final class E0 implements ListIterator {

    /* renamed from: a, reason: collision with root package name */
    public ListIterator f10716a;

    @Override // java.util.ListIterator
    public final void add(Object r12) {
        String r13 = (String) r12;
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f10716a.hasNext();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f10716a.hasPrevious();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        return (String) this.f10716a.next();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f10716a.nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return (String) this.f10716a.previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f10716a.previousIndex();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final void set(Object r12) {
        String r13 = (String) r12;
        throw new UnsupportedOperationException();
    }
}
