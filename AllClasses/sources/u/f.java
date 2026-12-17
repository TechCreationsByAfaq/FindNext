package U;

import K2.h;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.k;
import r.C1585C;

/* loaded from: classes.dex */
public final class f implements Set, C5.a {

    /* renamed from: a, reason: collision with root package name */
    public final C1585C f6967a;

    public f(C1585C r12) {
        this.f6967a = r12;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object r22) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection r22) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object r22) {
        return this.f6967a.c(r22);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection r42) {
        Collection r43 = r42;
        if ((r43 instanceof Collection) == true) goto L5;
    L7:
        Iterator r44 = r43.iterator();
    L9:
        if (r44.hasNext() == false) goto L18;
        Object r02 = r44.next();
        if (this.f6967a.c(r02) == true) goto L9;
        return false;
    L18:
        return true;
    L5:
        if (r43.isEmpty() == false) goto L7;
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.f6967a.g();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return h.H(new e(this, null));
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object r22) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection r22) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection r22) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.f6967a.f14999d;
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        return k.a(this);
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] r12) {
        return k.b(this, r12);
    }
}
