package D0;

import e0.AbstractC1005p;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.UnaryOperator;

/* loaded from: classes.dex */
public final class r implements List, C5.a {

    /* renamed from: a, reason: collision with root package name */
    public final int f1304a;

    /* renamed from: b, reason: collision with root package name */
    public final int f1305b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0136s f1306c;

    public r(C0136s r12, int r22, int r32) {
        this.f1306c = r12;
        this.f1304a = r22;
        this.f1305b = r32;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ void add(int r12, Object r22) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final boolean addAll(int r12, Collection r22) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object r32) {
        if ((r32 instanceof AbstractC1005p) == true) goto L6;
        return false;
    L6:
        if (indexOf((AbstractC1005p) r32) == (-1)) goto L9;
        return true;
    L9:
        return false;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection r22) {
        Iterator r23 = r22.iterator();
    L4:
        if (r23.hasNext() == false) goto L9;
        if (contains((AbstractC1005p) r23.next()) == true) goto L4;
        return false;
    L9:
        return true;
    }

    @Override // java.util.List
    public final Object get(int r32) {
        Object r33 = this.f1306c.f1308a[r32 + this.f1304a];
        kotlin.jvm.internal.l.e(r33, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
        return (AbstractC1005p) r33;
    }

    @Override // java.util.List
    public final int indexOf(Object r6) {
        if ((r6 instanceof AbstractC1005p) == true) goto L5;
        return -1;
    L5:
        AbstractC1005p r62 = (AbstractC1005p) r6;
        int r02 = this.f1304a;
        int r22 = this.f1305b;
        if (r02 > r22) goto L13;
        int r32 = r02;
    L9:
        if (kotlin.jvm.internal.l.c(this.f1306c.f1308a[r32], r62) == true) goto L16;
        if (r32 == r22) goto L17;
        r32 = r32 + 1;
        goto L9
    L17:
        return -1;
    L16:
        return r32 - r02;
    L13:
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        if (size() != 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        int r12 = this.f1304a;
        int r22 = this.f1305b;
        return new C0135q(this.f1306c, r12, r12, r22);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object r52) {
        if ((r52 instanceof AbstractC1005p) == true) goto L5;
        return -1;
    L5:
        AbstractC1005p r53 = (AbstractC1005p) r52;
        int r02 = this.f1305b;
        int r22 = this.f1304a;
        if (r22 <= r02) goto L8;
        return -1;
    L8:
        if (kotlin.jvm.internal.l.c(this.f1306c.f1308a[r02], r53) == true) goto L15;
        if (r02 == r22) goto L16;
        r02 = r02 - 1;
        goto L8
    L16:
        return -1;
    L15:
        return r02 - r22;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        int r12 = this.f1304a;
        int r22 = this.f1305b;
        return new C0135q(this.f1306c, r12, r12, r22);
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int r22) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection r22) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final void replaceAll(UnaryOperator r22) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection r22) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object set(int r12, Object r22) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f1305b - this.f1304a;
    }

    @Override // java.util.List
    public final void sort(Comparator r22) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final List subList(int r32, int r42) {
        int r12 = this.f1304a;
        int r33 = r32 + r12;
        int r13 = r12 + r42;
        return new r(this.f1306c, r33, r13);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return kotlin.jvm.internal.k.a(this);
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ /* synthetic */ boolean add(Object r22) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection r22) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final ListIterator listIterator(int r52) {
        int r12 = this.f1304a;
        int r22 = this.f1305b;
        C0136s r32 = this.f1306c;
        return new C0135q(r32, r52 + r12, r12, r22);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object r22) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] r12) {
        return kotlin.jvm.internal.k.b(this, r12);
    }
}
