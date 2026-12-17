package p5;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* renamed from: p5.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1538d extends AbstractC1535a implements List {
    public AbstractC1538d() {
    }

    @Override // java.util.List
    public final void add(int r12, Object r22) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final boolean addAll(int r12, Collection r22) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object r6) {
        if (r6 != this) goto L6;
        return true;
    L6:
        if ((r6 instanceof List) == true) goto L8;
        return false;
    L8:
        Collection r62 = (Collection) r6;
        kotlin.jvm.internal.l.g(r62, "other");
        if (size() != r62.size()) goto L17;
        Iterator r63 = r62.iterator();
        Iterator<E> r12 = iterator();
    L13:
        if (r12.hasNext() == false) goto L21;
        if (kotlin.jvm.internal.l.c(r12.next(), r63.next()) == true) goto L13;
    L21:
        return true;
    L17:
        return false;
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        Iterator<E> r02 = iterator();
        int r12 = 1;
    L4:
        if (r02.hasNext() == false) goto L10;
        Object r22 = r02.next();
        int r13 = r12 * 31;
        if (r22 == null) goto L8;
        int r23 = r22.hashCode();
    L9:
        r12 = r13 + r23;
        goto L4
    L8:
        r23 = 0;
        goto L9
    L10:
        return r12;
    }

    public int indexOf(Object r42) {
        Iterator r02 = iterator();
        int r12 = 0;
    L4:
        if (r02.hasNext() == false) goto L9;
        if (kotlin.jvm.internal.l.c(r02.next(), r42) == true) goto L13;
        r12 = r12 + 1;
        goto L4
    L13:
        return r12;
    L9:
        return -1;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return new J5.b(this);
    }

    public int lastIndexOf(Object r32) {
        ListIterator r02 = listIterator(size());
    L4:
        if (r02.hasPrevious() == false) goto L8;
        if (kotlin.jvm.internal.l.c(r02.previous(), r32) == false) goto L4;
        return r02.nextIndex();
    L8:
        return -1;
    }

    public ListIterator listIterator() {
        return new C1536b(this, 0);
    }

    @Override // java.util.List
    public final Object remove(int r22) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final Object set(int r12, Object r22) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public List subList(int r22, int r32) {
        return new C1537c(this, r22, r32);
    }

    public ListIterator listIterator(int r22) {
        return new C1536b(this, r22);
    }
}
