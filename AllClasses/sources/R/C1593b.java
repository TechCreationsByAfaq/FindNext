package r;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* renamed from: r.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1593b implements Set {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1596e f15016a;

    public C1593b(C1596e r12) {
        this.f15016a = r12;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object r12) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection r12) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        this.f15016a.clear();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object r22) {
        return this.f15016a.containsKey(r22);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection r22) {
        return this.f15016a.l(r22);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean equals(Object r6) {
        if (this != r6) goto L6;
        return true;
    L6:
        if ((r6 instanceof Set) == false) goto L14;
        Set r62 = (Set) r6;
        C1596e r12 = this.f15016a;
        if (r12.f15007c != r62.size()) goto L14;
        if (r12.l(r62) == false) goto L14;
        return true;
    L14:
        return false;
    }

    @Override // java.util.Set, java.util.Collection
    public final int hashCode() {
        C1596e r02 = this.f15016a;
        int r12 = r02.f15007c - 1;
        int r32 = 0;
    L3:
        if (r12 < 0) goto L9;
        Object r42 = r02.g(r12);
        if (r42 != null) goto L7;
        int r43 = 0;
    L8:
        r32 = r32 + r43;
        r12 = r12 - 1;
        goto L3
    L7:
        r43 = r42.hashCode();
        goto L8
    L9:
        return r32;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.f15016a.isEmpty();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new C1592a(this.f15016a, 0);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object r22) {
        C1596e r02 = this.f15016a;
        int r23 = r02.e(r22);
        if (r23 < 0) goto L6;
        r02.h(r23);
        return true;
    L6:
        return false;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection r22) {
        return this.f15016a.m(r22);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection r52) {
        C1596e r02 = this.f15016a;
        int r12 = r02.f15007c;
        int r22 = r12 - 1;
    L3:
        if (r22 < 0) goto L9;
        if (r52.contains(r02.g(r22)) == true) goto L7;
        r02.h(r22);
    L7:
        r22 = r22 - 1;
        goto L3
    L9:
        if (r12 == r02.f15007c) goto L11;
        return true;
    L11:
        return false;
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.f15016a.f15007c;
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        C1596e r02 = this.f15016a;
        int r12 = r02.f15007c;
        Object[] r22 = new Object[r12];
        int r32 = 0;
    L3:
        if (r32 >= r12) goto L5;
        r22[r32] = r02.g(r32);
        r32 = r32 + 1;
        goto L3
    L5:
        return r22;
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] r52) {
        C1596e r02 = this.f15016a;
        int r12 = r02.f15007c;
        if (r52.length >= r12) goto L5;
        r52 = (Object[]) Array.newInstance(r52.getClass().getComponentType(), r12);
    L5:
        int r22 = 0;
    L6:
        if (r22 >= r12) goto L9;
        r52[r22] = r02.g(r22);
        r22 = r22 + 1;
        goto L6
    L9:
        if (r52.length <= r12) goto L11;
        r52[r12] = null;
    L11:
        return r52;
    }
}
