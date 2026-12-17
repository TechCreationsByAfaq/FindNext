package q5;

import A.AbstractC0028w;
import D0.C0135q;
import a.AbstractC0552a;
import d4.AbstractC0984a;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import kotlin.jvm.internal.l;
import p5.AbstractC1540f;
import p5.AbstractC1544j;

/* renamed from: q5.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1581a extends AbstractC1540f implements RandomAccess, Serializable {

    /* renamed from: a, reason: collision with root package name */
    public Object[] f14973a;

    /* renamed from: b, reason: collision with root package name */
    public final int f14974b;

    /* renamed from: c, reason: collision with root package name */
    public int f14975c;

    /* renamed from: d, reason: collision with root package name */
    public final C1581a f14976d;

    /* renamed from: e, reason: collision with root package name */
    public final C1582b f14977e;

    public C1581a(Object[] r22, int r32, int r42, C1581a r52, C1582b r6) {
        l.g(r22, "backing");
        l.g(r6, "root");
        this.f14973a = r22;
        this.f14974b = r32;
        this.f14975c = r42;
        this.f14976d = r52;
        this.f14977e = r6;
        ((AbstractList) this).modCount = C1582b.k(r6);
    }

    public static final /* synthetic */ int k(C1581a r02) {
        return ((AbstractList) r02).modCount;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object r32) {
        o();
        n();
        m(this.f14974b + this.f14975c, r32);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection r42) {
        l.g(r42, "elements");
        o();
        n();
        int r02 = r42.size();
        l(this.f14974b + this.f14975c, r42, r02);
        if (r02 <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // p5.AbstractC1540f
    public final int c() {
        n();
        return this.f14975c;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        o();
        n();
        q(this.f14974b, this.f14975c);
    }

    @Override // p5.AbstractC1540f
    public final Object e(int r52) {
        o();
        n();
        int r02 = this.f14975c;
        if (r52 < 0) goto L8;
        if (r52 >= r02) goto L8;
        return p(this.f14974b + r52);
    L8:
        throw new IndexOutOfBoundsException(AbstractC0028w.n("index: ", r52, r02, ", size: "));
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object r42) {
        n();
        if (r42 != this) goto L5;
    L10:
        return true;
    L5:
        if ((r42 instanceof List) == false) goto L9;
        Object[] r02 = this.f14973a;
        int r12 = this.f14974b;
        int r22 = this.f14975c;
        if (AbstractC0552a.u(r02, r12, r22, (List) r42) == true) goto L10;
    L9:
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int r52) {
        n();
        int r02 = this.f14975c;
        if (r52 < 0) goto L8;
        if (r52 >= r02) goto L8;
        return this.f14973a[this.f14974b + r52];
    L8:
        throw new IndexOutOfBoundsException(AbstractC0028w.n("index: ", r52, r02, ", size: "));
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        n();
        Object[] r02 = this.f14973a;
        int r12 = this.f14975c;
        int r22 = 1;
        int r42 = 0;
    L3:
        if (r42 >= r12) goto L9;
        Object r52 = r02[this.f14974b + r42];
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
    public final int indexOf(Object r42) {
        n();
        int r02 = 0;
    L4:
        if (r02 >= this.f14975c) goto L9;
        if (l.c(this.f14973a[this.f14974b + r02], r42) == true) goto L7;
        r02 = r02 + 1;
        goto L4
    L7:
        return r02;
    L9:
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        n();
        if (this.f14975c != 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public final void l(int r32, Collection r42, int r52) {
        ((AbstractList) this).modCount++;
        C1582b r02 = this.f14977e;
        C1581a r12 = this.f14976d;
        if (r12 == null) goto L5;
        r12.l(r32, r42, r52);
    L6:
        this.f14973a = r02.f14979a;
        this.f14975c += r52;
        return;
    L5:
        C1582b r13 = C1582b.f14978d;
        r02.l(r32, r42, r52);
        goto L6
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object r42) {
        n();
        int r02 = this.f14975c - 1;
    L3:
        if (r02 < 0) goto L8;
        if (l.c(this.f14973a[this.f14974b + r02], r42) == true) goto L6;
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
        C1582b r02 = this.f14977e;
        C1581a r12 = this.f14976d;
        if (r12 == null) goto L5;
        r12.m(r32, r42);
    L6:
        this.f14973a = r02.f14979a;
        this.f14975c++;
        return;
    L5:
        C1582b r13 = C1582b.f14978d;
        r02.m(r32, r42);
        goto L6
    }

    public final void n() {
        if (C1582b.k(this.f14977e) != ((AbstractList) this).modCount) goto L6;
        return;
    L6:
        throw new ConcurrentModificationException();
    }

    public final void o() {
        if (this.f14977e.f14981c == true) goto L6;
        return;
    L6:
        throw new UnsupportedOperationException();
    }

    public final Object p(int r22) {
        ((AbstractList) this).modCount++;
        C1581a r02 = this.f14976d;
        if (r02 == null) goto L5;
        Object r23 = r02.p(r22);
    L6:
        this.f14975c--;
        return r23;
    L5:
        C1582b r03 = C1582b.f14978d;
        r23 = this.f14977e.p(r22);
        goto L6
    }

    public final void q(int r22, int r32) {
        if (r32 <= 0) goto L4;
        ((AbstractList) this).modCount++;
    L4:
        C1581a r02 = this.f14976d;
        if (r02 == null) goto L7;
        r02.q(r22, r32);
    L8:
        this.f14975c -= r32;
        return;
    L7:
        C1582b r03 = C1582b.f14978d;
        this.f14977e.q(r22, r32);
        goto L8
    }

    public final int r(int r22, int r32, Collection r42, boolean r52) {
        C1581a r02 = this.f14976d;
        if (r02 == null) goto L5;
        int r23 = r02.r(r22, r32, r42, r52);
    L6:
        if (r23 <= 0) goto L8;
        ((AbstractList) this).modCount++;
    L8:
        this.f14975c -= r23;
        return r23;
    L5:
        C1582b r03 = C1582b.f14978d;
        r23 = this.f14977e.r(r22, r32, r42, r52);
        goto L6
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object r12) {
        o();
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
    public final boolean removeAll(Collection r42) {
        l.g(r42, "elements");
        o();
        n();
        int r02 = this.f14975c;
        if (r(this.f14974b, r02, r42, false) <= 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection r42) {
        l.g(r42, "elements");
        o();
        n();
        int r02 = this.f14975c;
        if (r(this.f14974b, r02, r42, true) > 0) goto L7;
        return false;
    L7:
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int r42, Object r52) {
        o();
        n();
        int r02 = this.f14975c;
        if (r42 < 0) goto L8;
        if (r42 >= r02) goto L8;
        Object[] r03 = this.f14973a;
        int r12 = this.f14974b;
        Object r22 = r03[r12 + r42];
        r03[r12 + r42] = r52;
        return r22;
    L8:
        throw new IndexOutOfBoundsException(AbstractC0028w.n("index: ", r42, r02, ", size: "));
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int r8, int r9) {
        AbstractC0984a.m(r8, r9, this.f14975c);
        return new C1581a(this.f14973a, this.f14974b + r8, r9 - r8, this, this.f14977e);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] r52) {
        l.g(r52, "array");
        n();
        int r02 = r52.length;
        int r12 = this.f14975c;
        int r22 = this.f14974b;
        if (r02 >= r12) goto L6;
        Object[] r53 = Arrays.copyOfRange(this.f14973a, r22, r12 + r22, r52.getClass());
        l.f(r53, "copyOfRange(...)");
        return r53;
    L6:
        AbstractC1544j.Y(this.f14973a, 0, r52, r22, r12 + r22);
        int r03 = this.f14975c;
        if (r03 >= r52.length) goto L9;
        r52[r03] = null;
    L9:
        return r52;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        n();
        return AbstractC0552a.v(this.f14973a, this.f14974b, this.f14975c, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int r52) {
        n();
        int r02 = this.f14975c;
        if (r52 < 0) goto L8;
        if (r52 > r02) goto L8;
        return new C0135q(this, r52);
    L8:
        throw new IndexOutOfBoundsException(AbstractC0028w.n("index: ", r52, r02, ", size: "));
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int r42, Object r52) {
        o();
        n();
        int r02 = this.f14975c;
        if (r42 < 0) goto L8;
        if (r42 > r02) goto L8;
        m(this.f14974b + r42, r52);
        return;
    L8:
        throw new IndexOutOfBoundsException(AbstractC0028w.n("index: ", r42, r02, ", size: "));
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int r42, Collection r52) {
        l.g(r52, "elements");
        o();
        n();
        int r02 = this.f14975c;
        if (r42 < 0) goto L11;
        if (r42 > r02) goto L11;
        int r03 = r52.size();
        l(this.f14974b + r42, r52, r03);
        if (r03 <= 0) goto L8;
        return true;
    L8:
        return false;
    L11:
        throw new IndexOutOfBoundsException(AbstractC0028w.n("index: ", r42, r02, ", size: "));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        n();
        Object[] r02 = this.f14973a;
        int r12 = this.f14975c;
        int r22 = this.f14974b;
        return AbstractC1544j.b0(r02, r22, r12 + r22);
    }
}
