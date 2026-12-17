package W;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import p5.AbstractC1538d;

/* loaded from: classes.dex */
public abstract class c extends AbstractC1538d implements List, Collection, C5.a {
    @Override // p5.AbstractC1535a, java.util.Collection, java.util.List
    public final boolean contains(Object r22) {
        if (indexOf(r22) == (-1)) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // p5.AbstractC1535a, java.util.Collection, java.util.List
    public final boolean containsAll(Collection r32) {
        Collection r33 = r32;
        if ((r33 instanceof Collection) == true) goto L5;
    L7:
        Iterator r34 = r33.iterator();
    L9:
        if (r34.hasNext() == false) goto L18;
        if (contains(r34.next()) == true) goto L9;
        return false;
    L18:
        return true;
    L5:
        if (r33.isEmpty() == false) goto L7;
        return true;
    }

    public abstract c e(int r12, Object r22);

    @Override // p5.AbstractC1538d, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public abstract c k(Object r12);

    public c l(Collection r22) {
        f r02 = m();
        r02.addAll(r22);
        return r02.k();
    }

    @Override // p5.AbstractC1538d, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    public abstract f m();

    public abstract c n(b r12);

    public abstract c o(int r12);

    public abstract c p(int r12, Object r22);

    @Override // p5.AbstractC1538d, java.util.List
    public final List subList(int r22, int r32) {
        return new V.a(this, r22, r32);
    }
}
