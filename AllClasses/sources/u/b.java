package U;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class b implements List, C5.c {

    /* renamed from: a, reason: collision with root package name */
    public final Object f6949a;

    /* renamed from: b, reason: collision with root package name */
    public final int f6950b;

    /* renamed from: c, reason: collision with root package name */
    public int f6951c;

    public b(List r12, int r22, int r32) {
        this.f6949a = r12;
        this.f6950b = r22;
        this.f6951c = r32;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List, java.util.Collection
    public final boolean add(Object r32) {
        int r02 = this.f6951c;
        this.f6951c = r02 + 1;
        this.f6949a.add(r02, r32);
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List
    public final boolean addAll(int r22, Collection r32) {
        int r23 = r22 + this.f6950b;
        this.f6949a.addAll(r23, r32);
        int r24 = this.f6951c;
        this.f6951c = r32.size() + r24;
        if (r32.size() <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List, java.util.Collection
    public final void clear() {
        int r02 = this.f6951c - 1;
        int r12 = this.f6950b;
        if (r12 > r02) goto L7;
    L4:
        this.f6949a.remove(r02);
        if (r02 == r12) goto L7;
        r02 = r02 - 1;
    L7:
        this.f6951c = r12;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object r42) {
        int r02 = this.f6951c;
        int r12 = this.f6950b;
    L3:
        if (r12 >= r02) goto L9;
        if (l.c(this.f6949a.get(r12), r42) == true) goto L6;
        r12 = r12 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection r22) {
        Iterator r23 = r22.iterator();
    L4:
        if (r23.hasNext() == false) goto L9;
        if (contains(r23.next()) == true) goto L4;
        return false;
    L9:
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List
    public final Object get(int r22) {
        v0.c.e(r22, this);
        int r23 = r22 + this.f6950b;
        return this.f6949a.get(r23);
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List
    public final int indexOf(Object r52) {
        int r02 = this.f6951c;
        int r12 = this.f6950b;
        int r22 = r12;
    L3:
        if (r22 >= r02) goto L9;
        if (l.c(this.f6949a.get(r22), r52) == true) goto L7;
        r22 = r22 + 1;
        goto L3
    L7:
        return r22 - r12;
    L9:
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        if (this.f6951c != this.f6950b) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new c(0, this);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List
    public final int lastIndexOf(Object r42) {
        int r02 = this.f6951c - 1;
        int r12 = this.f6950b;
        if (r12 <= r02) goto L5;
        return -1;
    L5:
        if (l.c(this.f6949a.get(r02), r42) == true) goto L7;
        if (r02 == r12) goto L14;
        r02 = r02 - 1;
        goto L5
    L14:
        return -1;
    L7:
        return r02 - r12;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new c(0, this);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object r52) {
        int r02 = this.f6951c;
        int r12 = this.f6950b;
    L3:
        if (r12 >= r02) goto L9;
        ?? r22 = this.f6949a;
        if (l.c(r22.get(r12), r52) == true) goto L6;
        r12 = r12 + 1;
        goto L3
    L6:
        r22.remove(r12);
        this.f6951c--;
        return true;
    L9:
        return false;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection r32) {
        int r02 = this.f6951c;
        Iterator r33 = r32.iterator();
    L4:
        if (r33.hasNext() == false) goto L7;
        remove(r33.next());
        goto L4
    L7:
        if (r02 == this.f6951c) goto L9;
        return true;
    L9:
        return false;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection r6) {
        int r02 = this.f6951c;
        int r12 = r02 - 1;
        int r22 = this.f6950b;
        if (r22 > r12) goto L10;
    L4:
        ?? r32 = this.f6949a;
        if (r6.contains(r32.get(r12)) == true) goto L7;
        r32.remove(r12);
        this.f6951c--;
    L7:
        if (r12 == r22) goto L10;
        r12 = r12 - 1;
    L10:
        if (r02 == this.f6951c) goto L12;
        return true;
    L12:
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List
    public final Object set(int r22, Object r32) {
        v0.c.e(r22, this);
        int r23 = r22 + this.f6950b;
        return this.f6949a.set(r23, r32);
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f6951c - this.f6950b;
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

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List
    public final void add(int r22, Object r32) {
        this.f6949a.add(r22 + this.f6950b, r32);
        this.f6951c++;
    }

    @Override // java.util.List
    public final ListIterator listIterator(int r22) {
        return new c(r22, this);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] r12) {
        return k.b(this, r12);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection r32) {
        this.f6949a.addAll(this.f6951c, r32);
        int r02 = this.f6951c;
        this.f6951c = r32.size() + r02;
        if (r32.size() <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List
    public final Object remove(int r22) {
        v0.c.e(r22, this);
        this.f6951c--;
        return this.f6949a.remove(r22 + this.f6950b);
    }
}
