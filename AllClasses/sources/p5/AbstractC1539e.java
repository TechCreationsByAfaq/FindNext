package p5;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: p5.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1539e implements Map, C5.a {
    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public boolean containsValue(Object r42) {
        Set r02 = entrySet();
        if (r02.isEmpty() == true) goto L15;
        Iterator r03 = r02.iterator();
    L7:
        if (r03.hasNext() == false) goto L16;
        if (kotlin.jvm.internal.l.c(((Map.Entry) r03.next()).getValue(), r42) == false) goto L7;
        return true;
    L16:
        return false;
    L15:
        return false;
    }

    @Override // java.util.Map
    public final Set entrySet() {
        return new X.k((X.c) this, 0);
    }

    @Override // java.util.Map
    public final boolean equals(Object r6) {
        if (r6 != this) goto L6;
        return true;
    L6:
        if ((r6 instanceof Map) == true) goto L8;
        return false;
    L8:
        Map r62 = (Map) r6;
        int r32 = r62.size();
        if (((X.c) this).f7224b == r32) goto L11;
        return false;
    L11:
        Set r63 = r62.entrySet();
        if ((r63 instanceof Collection) == true) goto L14;
    L16:
        Iterator r64 = r63.iterator();
    L18:
        if (r64.hasNext() == false) goto L39;
        Map.Entry r12 = (Map.Entry) r64.next();
        if (r12 == null) goto L29;
        Object r33 = r12.getKey();
        Object r13 = r12.getValue();
        Object r42 = get(r33);
        if (kotlin.jvm.internal.l.c(r13, r42) == false) goto L29;
        if (r42 != null) goto L18;
        if (containsKey(r33) == true) goto L18;
    L29:
        return false;
    L39:
        return true;
    L14:
        if (r63.isEmpty() == false) goto L16;
        return true;
    }

    @Override // java.util.Map
    public final int hashCode() {
        return entrySet().hashCode();
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        if (((X.c) this).f7224b != 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.util.Map
    public final Set keySet() {
        return new X.k((X.c) this, 1);
    }

    @Override // java.util.Map
    public final Object put(Object r12, Object r22) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final void putAll(Map r22) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object remove(Object r22) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final int size() {
        return ((X.c) this).f7224b;
    }

    public final String toString() {
        return AbstractC1545k.z0(entrySet(), ", ", "{", "}", new D3.k(this, 4), 24);
    }

    @Override // java.util.Map
    public final Collection values() {
        return new X.m((X.c) this);
    }
}
