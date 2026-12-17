package r;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: r.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1595d implements Collection {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1596e f15021a;

    public C1595d(C1596e r12) {
        this.f15021a = r12;
    }

    @Override // java.util.Collection
    public final boolean add(Object r12) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection r12) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final void clear() {
        this.f15021a.clear();
    }

    @Override // java.util.Collection
    public final boolean contains(Object r22) {
        if (this.f15021a.b(r22) < 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection r22) {
        Iterator r23 = r22.iterator();
    L4:
        if (r23.hasNext() == false) goto L9;
        if (contains(r23.next()) == true) goto L4;
        return false;
    L9:
        return true;
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.f15021a.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new C1592a(this.f15021a, 1);
    }

    @Override // java.util.Collection
    public final boolean remove(Object r22) {
        C1596e r02 = this.f15021a;
        int r23 = r02.b(r22);
        if (r23 < 0) goto L6;
        r02.h(r23);
        return true;
    L6:
        return false;
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection r7) {
        C1596e r02 = this.f15021a;
        int r12 = r02.f15007c;
        int r22 = 0;
        boolean r32 = false;
    L3:
        if (r22 >= r12) goto L8;
        if (r7.contains(r02.k(r22)) == false) goto L7;
        r02.h(r22);
        r22 = r22 - 1;
        r12 = r12 - 1;
        r32 = true;
    L7:
        r22 = r22 + 1;
        goto L3
    L8:
        return r32;
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection r7) {
        C1596e r02 = this.f15021a;
        int r12 = r02.f15007c;
        int r22 = 0;
        boolean r32 = false;
    L3:
        if (r22 >= r12) goto L8;
        if (r7.contains(r02.k(r22)) == true) goto L7;
        r02.h(r22);
        r22 = r22 - 1;
        r12 = r12 - 1;
        r32 = true;
    L7:
        r22 = r22 + 1;
        goto L3
    L8:
        return r32;
    }

    @Override // java.util.Collection
    public final int size() {
        return this.f15021a.f15007c;
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        C1596e r02 = this.f15021a;
        int r12 = r02.f15007c;
        Object[] r22 = new Object[r12];
        int r32 = 0;
    L3:
        if (r32 >= r12) goto L5;
        r22[r32] = r02.k(r32);
        r32 = r32 + 1;
        goto L3
    L5:
        return r22;
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] r52) {
        C1596e r02 = this.f15021a;
        int r12 = r02.f15007c;
        if (r52.length >= r12) goto L5;
        r52 = (Object[]) Array.newInstance(r52.getClass().getComponentType(), r12);
    L5:
        int r22 = 0;
    L6:
        if (r22 >= r12) goto L9;
        r52[r22] = r02.k(r22);
        r22 = r22 + 1;
        goto L6
    L9:
        if (r52.length <= r12) goto L11;
        r52[r12] = null;
    L11:
        return r52;
    }
}
