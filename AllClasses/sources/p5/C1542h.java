package p5;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: p5.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1542h implements Collection, C5.a {

    /* renamed from: a, reason: collision with root package name */
    public final Object[] f14907a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f14908b;

    public C1542h(Object[] r22, boolean r32) {
        kotlin.jvm.internal.l.g(r22, "values");
        this.f14907a = r22;
        this.f14908b = r32;
    }

    @Override // java.util.Collection
    public final boolean add(Object r22) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection r22) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean contains(Object r32) {
        Object[] r12 = this.f14907a;
        kotlin.jvm.internal.l.g(r12, "<this>");
        if (AbstractC1544j.g0(r12, r32) < 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection r52) {
        kotlin.jvm.internal.l.g(r52, "elements");
        Collection r53 = r52;
        if (r53.isEmpty() == true) goto L16;
        Iterator r54 = r53.iterator();
    L7:
        if (r54.hasNext() == false) goto L17;
        Object r02 = r54.next();
        Object[] r32 = this.f14907a;
        kotlin.jvm.internal.l.g(r32, "<this>");
        if (AbstractC1544j.g0(r32, r02) >= 0) goto L7;
        return false;
    L17:
        return true;
    L16:
        return true;
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        if (this.f14907a.length != 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return kotlin.jvm.internal.l.i(this.f14907a);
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
    public final int size() {
        return this.f14907a.length;
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        Object[] r02 = this.f14907a;
        kotlin.jvm.internal.l.g(r02, "<this>");
        if (this.f14908b == true) goto L5;
    L7:
        Object[] r03 = Arrays.copyOf(r02, r02.length, Object[].class);
        kotlin.jvm.internal.l.f(r03, "copyOf(...)");
        return r03;
    L5:
        if (r02.getClass().equals(Object[].class) == false) goto L7;
        return r02;
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] r22) {
        kotlin.jvm.internal.l.g(r22, "array");
        return kotlin.jvm.internal.k.b(this, r22);
    }
}
