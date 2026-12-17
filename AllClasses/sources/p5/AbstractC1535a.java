package p5;

import java.util.Collection;
import java.util.Iterator;

/* renamed from: p5.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1535a implements Collection, C5.a {
    @Override // java.util.Collection
    public final boolean add(Object r22) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection r22) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public abstract int c();

    @Override // java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection, java.util.List
    public boolean contains(Object r42) {
        if (isEmpty() == true) goto L15;
        Iterator<E> r02 = iterator();
    L7:
        if (r02.hasNext() == false) goto L16;
        if (kotlin.jvm.internal.l.c(r02.next(), r42) == false) goto L7;
        return true;
    L16:
        return false;
    L15:
        return false;
    }

    @Override // java.util.Collection, java.util.List
    public boolean containsAll(Collection r32) {
        kotlin.jvm.internal.l.g(r32, "elements");
        Collection r33 = r32;
        if (r33.isEmpty() == true) goto L15;
        Iterator r34 = r33.iterator();
    L7:
        if (r34.hasNext() == false) goto L16;
        if (contains(r34.next()) == true) goto L7;
        return false;
    L16:
        return true;
    L15:
        return true;
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        if (c() != 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.util.Collection
    public final boolean remove(Object r22) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection r22) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection r22) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final /* bridge */ int size() {
        return c();
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        return kotlin.jvm.internal.k.a(this);
    }

    public final String toString() {
        return AbstractC1545k.z0(this, ", ", "[", "]", new D3.k(this, 3), 24);
    }

    @Override // java.util.Collection
    public Object[] toArray(Object[] r22) {
        kotlin.jvm.internal.l.g(r22, "array");
        return kotlin.jvm.internal.k.b(this, r22);
    }
}
