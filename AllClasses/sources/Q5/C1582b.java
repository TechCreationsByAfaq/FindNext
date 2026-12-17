package q5;

import A.AbstractC0028w;
import D0.C0135q;
import a.AbstractC0552a;
import d4.AbstractC0984a;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import kotlin.jvm.internal.l;
import p5.AbstractC1540f;
import p5.AbstractC1544j;

/* renamed from: q5.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1582b extends AbstractC1540f implements RandomAccess, Serializable {

    /* renamed from: d, reason: collision with root package name */
    public static final C1582b f14978d = null;

    /* renamed from: a, reason: collision with root package name */
    public Object[] f14979a;

    /* renamed from: b, reason: collision with root package name */
    public int f14980b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f14981c;

    static {
        C1582b r02 = new C1582b(0);
        r02.f14981c = true;
        f14978d = r02;
    }

    public C1582b(int r22) {
        if (r22 < 0) goto L7;
        this.f14979a = new Object[r22];
        return;
    L7:
        throw new IllegalArgumentException("capacity must be non-negative.");
    }

    public static final /* synthetic */ int k(C1582b r02) {
        return ((AbstractList) r02).modCount;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object r42) {
        n();
        int r02 = this.f14980b;
        ((AbstractList) this).modCount++;
        o(r02, 1);
        this.f14979a[r02] = r42;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection r32) {
        l.g(r32, "elements");
        n();
        int r02 = r32.size();
        l(this.f14980b, r32, r02);
        if (r02 <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // p5.AbstractC1540f
    public final int c() {
        return this.f14980b;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        n();
        q(0, this.f14980b);
    }

    @Override // p5.AbstractC1540f
    public final Object e(int r52) {
        n();
        int r02 = this.f14980b;
        if (r52 < 0) goto L8;
        if (r52 >= r02) goto L8;
        return p(r52);
    L8:
        throw new IndexOutOfBoundsException(AbstractC0028w.n("index: ", r52, r02, ", size: "));
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object r42) {
        if (r42 != this) goto L4;
    L7:
        return true;
    L4:
        if ((r42 instanceof List) == false) goto L9;
        Object[] r02 = this.f14979a;
        int r22 = this.f14980b;
        if (AbstractC0552a.u(r02, 0, r22, (List) r42) == true) goto L7;
        return false;
    L9:
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int r52) {
        int r02 = this.f14980b;
        if (r52 < 0) goto L8;
        if (r52 >= r02) goto L8;
        return this.f14979a[r52];
    L8:
        throw new IndexOutOfBoundsException(AbstractC0028w.n("index: ", r52, r02, ", size: "));
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        Object[] r02 = this.f14979a;
        int r12 = this.f14980b;
        int r22 = 1;
        int r42 = 0;
    L3:
        if (r42 >= r12) goto L9;
        Object r52 = r02[r42];
        int r23 = r22 * 31;
        if (r52 == null) goto L7;
        int r53 = r52.hashCode();
    L8:
        r22 = r23 + r53;
        r42 = r42 + 1;
        goto L3
    L7:
        r53 = 0;
        goto L8
    L9:
        return r22;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object r32) {
        int r02 = 0;
    L4:
        if (r02 >= this.f14980b) goto L9;
        if (l.c(this.f14979a[r02], r32) == true) goto L7;
        r02 = r02 + 1;
        goto L4
    L7:
        return r02;
    L9:
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        if (this.f14980b != 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public final void l(int r52, Collection r6, int r7) {
        ((AbstractList) this).modCount++;
        o(r52, r7);
        Iterator r62 = r6.iterator();
        int r02 = 0;
    L3:
        if (r02 >= r7) goto L5;
        this.f14979a[r52 + r02] = r62.next();
        r02 = r02 + 1;
        goto L3
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object r32) {
        int r02 = this.f14980b - 1;
    L3:
        if (r02 < 0) goto L8;
        if (l.c(this.f14979a[r02], r32) == true) goto L6;
        r02 = r02 - 1;
        goto L3
    L6:
        return r02;
    L8:
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    public final void m(int r32, Object r42) {
        ((AbstractList) this).modCount++;
        o(r32, 1);
        this.f14979a[r32] = r42;
    }

    public final void n() {
        if (this.f14981c == true) goto L6;
        return;
    L6:
        throw new UnsupportedOperationException();
    }

    public final void o(int r6, int r7) {
        int r02 = this.f14980b + r7;
        if (r02 < 0) goto L18;
        Object[] r12 = this.f14979a;
        if (r02 <= r12.length) goto L15;
        int r22 = r12.length;
        int r23 = r22 + (r22 >> 1);
        if ((r23 - r02) >= 0) goto L10;
        r23 = r02;
    L10:
        if ((r23 - 2147483639) <= 0) goto L14;
        if (r02 <= 2147483639) goto L13;
        r23 = Integer.MAX_VALUE;
        goto L14
    L13:
        r23 = 2147483639;
    L14:
        Object[] r03 = Arrays.copyOf(r12, r23);
        l.f(r03, "copyOf(...)");
        this.f14979a = r03;
    L15:
        Object[] r04 = this.f14979a;
        AbstractC1544j.Y(r04, r6 + r7, r04, r6, this.f14980b);
        this.f14980b += r7;
        return;
    L18:
        throw new OutOfMemoryError();
    }

    public final Object p(int r52) {
        ((AbstractList) this).modCount++;
        Object[] r02 = this.f14979a;
        Object r12 = r02[r52];
        AbstractC1544j.Y(r02, r52, r02, r52 + 1, this.f14980b);
        Object[] r53 = this.f14979a;
        int r03 = this.f14980b - 1;
        l.g(r53, "<this>");
        r53[r03] = null;
        this.f14980b--;
        return r12;
    }

    public final void q(int r42, int r52) {
        if (r52 <= 0) goto L4;
        ((AbstractList) this).modCount++;
    L4:
        Object[] r02 = this.f14979a;
        AbstractC1544j.Y(r02, r42, r02, r42 + r52, this.f14980b);
        Object[] r43 = this.f14979a;
        int r03 = this.f14980b;
        int r12 = r03 - r52;
        l.g(r43, "<this>");
    L5:
        if (r12 >= r03) goto L7;
        r43[r12] = null;
        r12 = r12 + 1;
        goto L5
    L7:
        this.f14980b -= r52;
    }

    public final int r(int r6, int r7, Collection r8, boolean r9) {
        int r02 = 0;
        int r12 = 0;
    L3:
        if (r02 >= r7) goto L8;
        int r32 = r6 + r02;
        if (r8.contains(this.f14979a[r32]) == r9) goto L6;
        r02 = r02 + 1;
        goto L3
    L6:
        Object[] r22 = this.f14979a;
        r02 = r02 + 1;
        r22[r12 + r6] = r22[r32];
        r12 = r12 + 1;
        goto L3
    L8:
        int r82 = r7 - r12;
        Object[] r92 = this.f14979a;
        AbstractC1544j.Y(r92, r6 + r12, r92, r7 + r6, this.f14980b);
        Object[] r62 = this.f14979a;
        int r72 = this.f14980b;
        int r93 = r72 - r82;
        l.g(r62, "<this>");
    L9:
        if (r93 >= r72) goto L11;
        r62[r93] = null;
        r93 = r93 + 1;
        goto L9
    L11:
        if (r82 <= 0) goto L13;
        ((AbstractList) this).modCount++;
    L13:
        this.f14980b -= r82;
        return r82;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object r12) {
        n();
        int r13 = indexOf(r12);
        if (r13 < 0) goto L5;
        e(r13);
    L5:
        if (r13 < 0) goto L7;
        return true;
    L7:
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection r32) {
        l.g(r32, "elements");
        n();
        if (r(0, this.f14980b, r32, false) <= 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection r42) {
        l.g(r42, "elements");
        n();
        if (r(0, this.f14980b, r42, true) > 0) goto L5;
        return false;
    L5:
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int r42, Object r52) {
        n();
        int r02 = this.f14980b;
        if (r42 < 0) goto L8;
        if (r42 >= r02) goto L8;
        Object[] r03 = this.f14979a;
        Object r12 = r03[r42];
        r03[r42] = r52;
        return r12;
    L8:
        throw new IndexOutOfBoundsException(AbstractC0028w.n("index: ", r42, r02, ", size: "));
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int r8, int r9) {
        AbstractC0984a.m(r8, r9, this.f14980b);
        return new C1581a(this.f14979a, r8, r9 - r8, null, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] r42) {
        l.g(r42, "array");
        int r02 = r42.length;
        int r12 = this.f14980b;
        if (r02 >= r12) goto L6;
        Object[] r43 = Arrays.copyOfRange(this.f14979a, 0, r12, r42.getClass());
        l.f(r43, "copyOfRange(...)");
        return r43;
    L6:
        AbstractC1544j.Y(this.f14979a, 0, r42, 0, r12);
        int r03 = this.f14980b;
        if (r03 >= r42.length) goto L9;
        r42[r03] = null;
    L9:
        return r42;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return AbstractC0552a.v(this.f14979a, 0, this.f14980b, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int r52) {
        int r02 = this.f14980b;
        if (r52 < 0) goto L8;
        if (r52 > r02) goto L8;
        return new C0135q(this, r52);
    L8:
        throw new IndexOutOfBoundsException(AbstractC0028w.n("index: ", r52, r02, ", size: "));
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int r42, Collection r52) {
        l.g(r52, "elements");
        n();
        int r02 = this.f14980b;
        if (r42 < 0) goto L11;
        if (r42 > r02) goto L11;
        int r03 = r52.size();
        l(r42, r52, r03);
        if (r03 <= 0) goto L8;
        return true;
    L8:
        return false;
    L11:
        throw new IndexOutOfBoundsException(AbstractC0028w.n("index: ", r42, r02, ", size: "));
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int r42, Object r52) {
        n();
        int r02 = this.f14980b;
        if (r42 < 0) goto L8;
        if (r42 > r02) goto L8;
        ((AbstractList) this).modCount++;
        o(r42, 1);
        this.f14979a[r42] = r52;
        return;
    L8:
        throw new IndexOutOfBoundsException(AbstractC0028w.n("index: ", r42, r02, ", size: "));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return AbstractC1544j.b0(this.f14979a, 0, this.f14980b);
    }
}
