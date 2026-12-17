package Y2;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import s5.AbstractC1693g;

/* loaded from: classes.dex */
public abstract class e extends a implements List, RandomAccess {

    /* renamed from: b, reason: collision with root package name */
    public static final c f7457b = null;

    static {
        f7457b = new c(i.f7465e, 0);
    }

    public static i l(int r12, Object[] r22) {
        if (r12 != 0) goto L6;
        return i.f7465e;
    L6:
        return new i(r22, r12);
    }

    @Override // java.util.List
    public final void add(int r12, Object r22) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final boolean addAll(int r12, Collection r22) {
        throw new UnsupportedOperationException();
    }

    @Override // Y2.a
    public int c(int r52, Object[] r6) {
        int r02 = size();
        int r12 = 0;
    L3:
        if (r12 >= r02) goto L6;
        r6[r52 + r12] = get(r12);
        r12 = r12 + 1;
        goto L3
    L6:
        return r52 + r02;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object r12) {
        if (indexOf(r12) < 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object r7) {
        if (r7 != this) goto L6;
        return true;
    L6:
        if ((r7 instanceof List) == false) goto L36;
        List r72 = (List) r7;
        int r12 = size();
        if (r12 != r72.size()) goto L36;
        if ((r72 instanceof RandomAccess) == false) goto L19;
        int r32 = 0;
    L14:
        if (r32 >= r12) goto L38;
        if (AbstractC1693g.x(get(r32), r72.get(r32)) == false) goto L36;
        r32 = r32 + 1;
        goto L14
    L38:
        return true;
    L19:
        Iterator r13 = iterator();
        Iterator r73 = r72.iterator();
    L21:
        if (r13.hasNext() == false) goto L29;
        if (r73.hasNext() == false) goto L36;
        if (AbstractC1693g.x(r13.next(), r73.next()) == true) goto L21;
    L29:
        return !r73.hasNext();
    L36:
        return false;
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        int r02 = size();
        int r12 = 1;
        int r22 = 0;
    L3:
        if (r22 >= r02) goto L5;
        int r32 = get(r22).hashCode();
        r12 = ~(~(r32 + (r12 * 31)));
        r22 = r22 + 1;
        goto L3
    L5:
        return r12;
    }

    @Override // java.util.List
    public final int indexOf(Object r52) {
        if (r52 == null) goto L14;
        int r12 = size();
        int r22 = 0;
    L6:
        if (r22 >= r12) goto L15;
        if (r52.equals(get(r22)) == true) goto L11;
        r22 = r22 + 1;
        goto L6
    L11:
        return r22;
    L15:
        return -1;
    L14:
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return m(0);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object r42) {
        if (r42 == null) goto L14;
        int r12 = size() - 1;
    L6:
        if (r12 < 0) goto L15;
        if (r42.equals(get(r12)) == true) goto L11;
        r12 = r12 - 1;
        goto L6
    L11:
        return r12;
    L15:
        return -1;
    L14:
        return -1;
    }

    public /* bridge */ /* synthetic */ ListIterator listIterator(int r12) {
        return m(r12);
    }

    public final c m(int r22) {
        v0.c.v(r22, size());
        if (isEmpty() == false) goto L7;
        return f7457b;
    L7:
        return new c(this, r22);
    }

    public e n(int r22, int r32) {
        v0.c.w(r22, r32, size());
        int r33 = r32 - r22;
        if (r33 != size()) goto L5;
        return this;
    L5:
        if (r33 != 0) goto L9;
        return i.f7465e;
    L9:
        return new d(this, r22, r33);
    }

    @Override // java.util.List
    public final Object remove(int r12) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final Object set(int r12, Object r22) {
        throw new UnsupportedOperationException();
    }

    public /* bridge */ /* synthetic */ List subList(int r12, int r22) {
        return n(r12, r22);
    }

    public ListIterator listIterator() {
        return m(0);
    }

    @Override // Y2.a
    public final e a() {
        return this;
    }
}
