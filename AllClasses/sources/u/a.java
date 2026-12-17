package U;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class a implements List, C5.c {

    /* renamed from: a, reason: collision with root package name */
    public final d f6948a;

    public a(d r12) {
        this.f6948a = r12;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object r22) {
        this.f6948a.b(r22);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection r32) {
        d r02 = this.f6948a;
        return r02.e(r02.f6956c, r32);
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        this.f6948a.h();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object r22) {
        return this.f6948a.i(r22);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection r32) {
        d r02 = this.f6948a;
        r02.getClass();
        Iterator r33 = r32.iterator();
    L4:
        if (r33.hasNext() == false) goto L8;
        if (r02.i(r33.next()) == true) goto L4;
        return false;
    L8:
        return true;
    }

    @Override // java.util.List
    public final Object get(int r22) {
        v0.c.e(r22, this);
        return this.f6948a.f6954a[r22];
    }

    @Override // java.util.List
    public final int indexOf(Object r22) {
        return this.f6948a.k(r22);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.f6948a.l();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new c(0, this);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object r42) {
        d r02 = this.f6948a;
        int r12 = r02.f6956c;
        if (r12 <= 0) goto L10;
        int r13 = r12 - 1;
        Object[] r03 = r02.f6954a;
    L6:
        if (l.c(r42, r03[r13]) == true) goto L15;
        r13 = r13 - 1;
        if (r13 >= 0) goto L6;
    L15:
        return r13;
    L10:
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new c(0, this);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object r22) {
        return this.f6948a.n(r22);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection r52) {
        d r02 = this.f6948a;
        r02.getClass();
        if (r52.isEmpty() == true) goto L15;
        int r12 = r02.f6956c;
        Iterator r53 = r52.iterator();
    L7:
        if (r53.hasNext() == false) goto L10;
        r02.n(r53.next());
        goto L7
    L10:
        if (r12 == r02.f6956c) goto L14;
        return true;
    L14:
        return false;
    L15:
        return false;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection r52) {
        d r02 = this.f6948a;
        int r12 = r02.f6956c;
        int r22 = r12 - 1;
    L4:
        if ((-1) >= r22) goto L10;
        if (r52.contains(r02.f6954a[r22]) == true) goto L8;
        r02.o(r22);
    L8:
        r22 = r22 - 1;
        goto L4
    L10:
        if (r12 == r02.f6956c) goto L12;
        return true;
    L12:
        return false;
    }

    @Override // java.util.List
    public final Object set(int r32, Object r42) {
        v0.c.e(r32, this);
        Object[] r02 = this.f6948a.f6954a;
        Object r12 = r02[r32];
        r02[r32] = r42;
        return r12;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f6948a.f6956c;
    }

    @Override // java.util.List
    public final List subList(int r22, int r32) {
        v0.c.f(this, r22, r32);
        return new b(this, r22, r32);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return k.a(this);
    }

    @Override // java.util.List
    public final void add(int r22, Object r32) {
        this.f6948a.a(r22, r32);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int r22) {
        return new c(r22, this);
    }

    @Override // java.util.List
    public final Object remove(int r22) {
        v0.c.e(r22, this);
        return this.f6948a.o(r22);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] r12) {
        return k.b(this, r12);
    }

    @Override // java.util.List
    public final boolean addAll(int r22, Collection r32) {
        return this.f6948a.e(r22, r32);
    }
}
