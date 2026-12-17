package p5;

import java.util.Iterator;
import java.util.Set;

/* renamed from: p5.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1541g extends AbstractC1535a implements Set {
    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object r42) {
        if (r42 != this) goto L6;
        return true;
    L6:
        if ((r42 instanceof Set) == true) goto L8;
        return false;
    L8:
        Set r43 = (Set) r42;
        kotlin.jvm.internal.l.g(r43, "other");
        if (size() == r43.size()) goto L12;
        return false;
    L12:
        return containsAll(r43);
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        Iterator<E> r02 = iterator();
        int r22 = 0;
    L4:
        if (r02.hasNext() == false) goto L10;
        Object r32 = r02.next();
        if (r32 == null) goto L8;
        int r33 = r32.hashCode();
    L9:
        r22 = r22 + r33;
        goto L4
    L8:
        r33 = 0;
        goto L9
    L10:
        return r22;
    }
}
