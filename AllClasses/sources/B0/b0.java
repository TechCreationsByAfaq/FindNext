package B0;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.function.Predicate;

/* loaded from: classes.dex */
public final class b0 implements Collection, C5.a {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashSet f452a;

    public b0() {
        this.f452a = new LinkedHashSet();
    }

    @Override // java.util.Collection
    public final boolean add(Object r22) {
        return this.f452a.add(r22);
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection r22) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final void clear() {
        this.f452a.clear();
    }

    @Override // java.util.Collection
    public final boolean contains(Object r22) {
        return this.f452a.contains(r22);
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection r22) {
        return this.f452a.containsAll(r22);
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.f452a.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return this.f452a.iterator();
    }

    @Override // java.util.Collection
    public final boolean remove(Object r22) {
        return this.f452a.remove(r22);
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection r22) {
        return this.f452a.remove(r22);
    }

    @Override // java.util.Collection
    public final boolean removeIf(Predicate r22) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection r22) {
        return this.f452a.retainAll(r22);
    }

    @Override // java.util.Collection
    public final int size() {
        return this.f452a.size();
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        return kotlin.jvm.internal.k.a(this);
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] r12) {
        return kotlin.jvm.internal.k.b(this, r12);
    }
}
