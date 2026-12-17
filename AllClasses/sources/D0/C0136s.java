package D0;

import e0.AbstractC1005p;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.UnaryOperator;
import p5.AbstractC1546l;

/* renamed from: D0.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0136s implements List, C5.a {

    /* renamed from: a, reason: collision with root package name */
    public Object[] f1308a;

    /* renamed from: b, reason: collision with root package name */
    public long[] f1309b;

    /* renamed from: c, reason: collision with root package name */
    public int f1310c;

    /* renamed from: d, reason: collision with root package name */
    public int f1311d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f1312e;

    public C0136s() {
        this.f1308a = new Object[16];
        this.f1309b = new long[16];
        this.f1310c = -1;
        this.f1312e = true;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ void add(int r12, Object r22) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final boolean addAll(int r12, Collection r22) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final long c() {
        long r02 = AbstractC0124f.a(Float.POSITIVE_INFINITY, false);
        int r22 = this.f1310c + 1;
        int r32 = AbstractC1546l.d0(this);
        if (r22 > r32) goto L14;
    L4:
        long r52 = this.f1309b[r22];
        if (AbstractC0124f.h(r52, r02) >= 0) goto L8;
        r02 = r52;
    L8:
        if (Float.intBitsToFloat((int) (r02 >> 32)) < 0.0f) goto L10;
    L12:
        if (r22 == r32) goto L14;
        r22 = r22 + 1;
        goto L4
    L10:
        if (((int) (4294967295L & r02)) == 0) goto L12;
        return r02;
    L14:
        return r02;
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        this.f1310c = -1;
        k();
        this.f1312e = true;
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

    public final void e(AbstractC1005p r52, float r6, boolean r7, B5.a r8) {
        int r02 = this.f1310c;
        int r12 = r02 + 1;
        this.f1310c = r12;
        Object[] r22 = this.f1308a;
        if (r12 < r22.length) goto L5;
        int r13 = r22.length + 16;
        Object[] r23 = Arrays.copyOf(r22, r13);
        kotlin.jvm.internal.l.f(r23, "copyOf(this, newSize)");
        this.f1308a = r23;
        long[] r14 = Arrays.copyOf(this.f1309b, r13);
        kotlin.jvm.internal.l.f(r14, "copyOf(this, newSize)");
        this.f1309b = r14;
    L5:
        Object[] r15 = this.f1308a;
        int r24 = this.f1310c;
        r15[r24] = r52;
        this.f1309b[r24] = AbstractC0124f.a(r6, r7);
        k();
        r8.invoke();
        this.f1310c = r02;
    }

    @Override // java.util.List
    public final Object get(int r22) {
        Object r23 = this.f1308a[r22];
        kotlin.jvm.internal.l.e(r23, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
        return (AbstractC1005p) r23;
    }

    @Override // java.util.List
    public final int indexOf(Object r52) {
        if ((r52 instanceof AbstractC1005p) == true) goto L5;
        return -1;
    L5:
        AbstractC1005p r53 = (AbstractC1005p) r52;
        int r02 = AbstractC1546l.d0(this);
        if (r02 < 0) goto L13;
        int r22 = 0;
    L9:
        if (kotlin.jvm.internal.l.c(this.f1308a[r22], r53) == true) goto L16;
        if (r22 == r02) goto L17;
        r22 = r22 + 1;
        goto L9
    L17:
        return -1;
    L16:
        return r22;
    L13:
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        if (this.f1311d != 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new C0135q(this, 0, 7);
    }

    public final void k() {
        int r02 = this.f1310c + 1;
        int r12 = AbstractC1546l.d0(this);
        if (r02 > r12) goto L7;
    L4:
        this.f1308a[r02] = null;
        if (r02 == r12) goto L7;
        r02 = r02 + 1;
    L7:
        this.f1311d = this.f1310c + 1;
    }

    @Override // java.util.List
    public final int lastIndexOf(Object r42) {
        if ((r42 instanceof AbstractC1005p) == true) goto L5;
        return -1;
    L5:
        AbstractC1005p r43 = (AbstractC1005p) r42;
        int r02 = AbstractC1546l.d0(this);
    L6:
        if ((-1) >= r02) goto L14;
        if (kotlin.jvm.internal.l.c(this.f1308a[r02], r43) == true) goto L11;
        r02 = r02 - 1;
        goto L6
    L11:
        return r02;
    L14:
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new C0135q(this, 0, 7);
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
        return this.f1311d;
    }

    @Override // java.util.List
    public final void sort(Comparator r22) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final List subList(int r22, int r32) {
        return new r(this, r22, r32);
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
    public final ListIterator listIterator(int r32) {
        return new C0135q(this, r32, 6);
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
