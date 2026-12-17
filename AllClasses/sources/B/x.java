package B;

import D0.C0135q;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.UnaryOperator;

/* loaded from: classes.dex */
public final class x implements List, C5.a {

    /* renamed from: a, reason: collision with root package name */
    public final c0.q f391a;

    public x() {
        this.f391a = new c0.q();
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ void add(int r12, Object r22) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final boolean addAll(int r12, Collection r22) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object r22) {
        if ((r22 instanceof w) == true) goto L6;
        return false;
    L6:
        c0.q r02 = this.f391a;
        return r02.contains((w) r22);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection r22) {
        return this.f391a.containsAll(r22);
    }

    @Override // java.util.List
    public final Object get(int r22) {
        return (w) this.f391a.get(r22);
    }

    @Override // java.util.List
    public final int indexOf(Object r22) {
        if ((r22 instanceof w) == true) goto L6;
        return -1;
    L6:
        c0.q r02 = this.f391a;
        return r02.indexOf((w) r22);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.f391a.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return this.f391a.listIterator();
    }

    @Override // java.util.List
    public final int lastIndexOf(Object r22) {
        if ((r22 instanceof w) == true) goto L6;
        return -1;
    L6:
        c0.q r02 = this.f391a;
        return r02.lastIndexOf((w) r22);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return this.f391a.listIterator();
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int r22) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection r22) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final void replaceAll(UnaryOperator r22) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection r22) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object set(int r12, Object r22) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f391a.size();
    }

    @Override // java.util.List
    public final void sort(Comparator r22) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final List subList(int r22, int r32) {
        return this.f391a.subList(r22, r32);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return kotlin.jvm.internal.k.a(this);
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ /* synthetic */ boolean add(Object r22) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection r22) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final ListIterator listIterator(int r32) {
        c0.q r02 = this.f391a;
        r02.getClass();
        return new C0135q(r02, r32);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object r22) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] r12) {
        return kotlin.jvm.internal.k.b(this, r12);
    }
}
