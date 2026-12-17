package com.google.gson.internal;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Objects;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public class NonNullElementWrapperList<E> extends AbstractList<E> implements RandomAccess {
    private final ArrayList<E> delegate;

    public NonNullElementWrapperList(ArrayList<E> r12) {
        Objects.requireNonNull(r12);
        this.delegate = r12;
    }

    private E nonNull(E r22) {
        if (r22 == null) goto L5;
        return r22;
    L5:
        throw new NullPointerException("Element must be non-null");
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int r22, E r32) {
        this.delegate.add(r22, nonNull(r32));
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        this.delegate.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object r22) {
        return this.delegate.contains(r22);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object r22) {
        return this.delegate.equals(r22);
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int r22) {
        return this.delegate.get(r22);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        return this.delegate.hashCode();
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object r22) {
        return this.delegate.indexOf(r22);
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object r22) {
        return this.delegate.lastIndexOf(r22);
    }

    @Override // java.util.AbstractList, java.util.List
    public E remove(int r22) {
        return this.delegate.remove(r22);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection<?> r22) {
        return this.delegate.removeAll(r22);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection<?> r22) {
        return this.delegate.retainAll(r22);
    }

    @Override // java.util.AbstractList, java.util.List
    public E set(int r22, E r32) {
        return this.delegate.set(r22, nonNull(r32));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.delegate.size();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray() {
        return this.delegate.toArray();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object r22) {
        return this.delegate.remove(r22);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public <T> T[] toArray(T[] r22) {
        return (T[]) this.delegate.toArray(r22);
    }
}
