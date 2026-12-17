package p5;

import A.AbstractC0028w;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* renamed from: p5.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1553s implements List, Serializable, RandomAccess, C5.a {

    /* renamed from: a, reason: collision with root package name */
    public static final C1553s f14914a = null;

    static {
        f14914a = new C1553s();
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
    public final boolean contains(Object r32) {
        if ((r32 instanceof Void) == true) goto L5;
        return false;
    L5:
        kotlin.jvm.internal.l.g((Void) r32, "element");
        return false;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection r22) {
        kotlin.jvm.internal.l.g(r22, "elements");
        return r22.isEmpty();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean equals(Object r22) {
        if ((r22 instanceof List) == true) goto L5;
    L7:
        return false;
    L5:
        if (((List) r22).isEmpty() == false) goto L7;
        return true;
    }

    @Override // java.util.List
    public final Object get(int r42) {
        throw new IndexOutOfBoundsException("Empty list doesn't contain element at index " + r42 + '.');
    }

    @Override // java.util.List, java.util.Collection
    public final int hashCode() {
        return 1;
    }

    @Override // java.util.List
    public final int indexOf(Object r32) {
        if ((r32 instanceof Void) == true) goto L5;
        return -1;
    L5:
        kotlin.jvm.internal.l.g((Void) r32, "element");
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return true;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return C1552r.f14913a;
    }

    @Override // java.util.List
    public final int lastIndexOf(Object r32) {
        if ((r32 instanceof Void) == true) goto L5;
        return -1;
    L5:
        kotlin.jvm.internal.l.g((Void) r32, "element");
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return C1552r.f14913a;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int r22) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection r22) {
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
    public final /* bridge */ int size() {
        return 0;
    }

    @Override // java.util.List
    public final List subList(int r42, int r52) {
        if (r42 != 0) goto L6;
        if (r52 != 0) goto L6;
        return this;
    L6:
        throw new IndexOutOfBoundsException(AbstractC0028w.n("fromIndex: ", r42, r52, ", toIndex: "));
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return kotlin.jvm.internal.k.a(this);
    }

    public final String toString() {
        return "[]";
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
        if (r32 != 0) goto L6;
        return C1552r.f14913a;
    L6:
        throw new IndexOutOfBoundsException(f5.f.q(r32, "Index: "));
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object r22) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] r22) {
        kotlin.jvm.internal.l.g(r22, "array");
        return kotlin.jvm.internal.k.b(this, r22);
    }
}
