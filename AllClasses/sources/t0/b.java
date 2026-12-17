package T0;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import p5.C1553s;

/* loaded from: classes.dex */
public final class b implements Collection, C5.a {

    /* renamed from: c, reason: collision with root package name */
    public static final b f6861c = null;

    /* renamed from: a, reason: collision with root package name */
    public final List f6862a;

    /* renamed from: b, reason: collision with root package name */
    public final int f6863b;

    static {
        f6861c = new b(C1553s.f14914a);
    }

    public b(List r12) {
        this.f6862a = r12;
        this.f6863b = r12.size();
    }

    @Override // java.util.Collection
    public final /* bridge */ /* synthetic */ boolean add(Object r22) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection r22) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final a c() {
        return (a) this.f6862a.get(0);
    }

    @Override // java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean contains(Object r22) {
        if ((r22 instanceof a) == true) goto L6;
        return false;
    L6:
        List r02 = this.f6862a;
        return r02.contains((a) r22);
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection r22) {
        return this.f6862a.containsAll(r22);
    }

    @Override // java.util.Collection
    public final boolean equals(Object r42) {
        if (this != r42) goto L6;
        return true;
    L6:
        if ((r42 instanceof b) == true) goto L8;
        return false;
    L8:
        List r43 = ((b) r42).f6862a;
        if (l.c(this.f6862a, r43) == true) goto L11;
        return false;
    L11:
        return true;
    }

    @Override // java.util.Collection
    public final int hashCode() {
        return this.f6862a.hashCode();
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.f6862a.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return this.f6862a.iterator();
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
    public final boolean removeIf(Predicate r22) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection r22) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final int size() {
        return this.f6863b;
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        return k.a(this);
    }

    public final String toString() {
        return "LocaleList(localeList=" + this.f6862a + ')';
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] r12) {
        return k.b(this, r12);
    }
}
