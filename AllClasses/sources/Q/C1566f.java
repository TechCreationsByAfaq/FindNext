package q;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* renamed from: q.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1566f implements Iterable {

    /* renamed from: a, reason: collision with root package name */
    public C1563c f14934a;

    /* renamed from: b, reason: collision with root package name */
    public C1563c f14935b;

    /* renamed from: c, reason: collision with root package name */
    public final WeakHashMap f14936c;

    /* renamed from: d, reason: collision with root package name */
    public int f14937d;

    public C1566f() {
        this.f14936c = new WeakHashMap();
        this.f14937d = 0;
    }

    public C1563c a(Object r32) {
        C1563c r02 = this.f14934a;
    L3:
        if (r02 == null) goto L8;
        if (r02.f14927a.equals(r32) == true) goto L8;
        r02 = r02.f14929c;
    L8:
        return r02;
    }

    public Object c(Object r42) {
        C1563c r43 = a(r42);
        if (r43 != null) goto L5;
        return null;
    L5:
        this.f14937d--;
        WeakHashMap r12 = this.f14936c;
        if (r12.isEmpty() == true) goto L11;
        Iterator r13 = r12.keySet().iterator();
    L9:
        if (r13.hasNext() == false) goto L11;
        ((AbstractC1565e) r13.next()).a(r43);
    L11:
        C1563c r14 = r43.f14930d;
        if (r14 == null) goto L14;
        r14.f14929c = r43.f14929c;
    L15:
        C1563c r22 = r43.f14929c;
        if (r22 == null) goto L18;
        r22.f14930d = r14;
    L19:
        r43.f14929c = null;
        r43.f14930d = null;
        return r43.f14928b;
    L18:
        this.f14935b = r14;
        goto L19
    L14:
        this.f14934a = r43.f14929c;
        goto L15
    }

    public final boolean equals(Object r7) {
        if (r7 != this) goto L6;
        return true;
    L6:
        if ((r7 instanceof C1566f) == true) goto L8;
        return false;
    L8:
        C1566f r72 = (C1566f) r7;
        if (this.f14937d == r72.f14937d) goto L11;
        return false;
    L11:
        Iterator r12 = iterator();
        Iterator r73 = r72.iterator();
    L12:
        C1562b r32 = (C1562b) r12;
        if (r32.hasNext() == false) goto L24;
        C1562b r42 = (C1562b) r73;
        if (r42.hasNext() == false) goto L24;
        Map.Entry r33 = (Map.Entry) r32.next();
        Object r43 = r42.next();
        if (r33 != null) goto L19;
        if (r43 == null) goto L19;
    L22:
        return false;
    L19:
        if (r33 == null) goto L12;
        if (r33.equals(r43) == true) goto L12;
    L24:
        if (r32.hasNext() == true) goto L29;
        if (((C1562b) r73).hasNext() == true) goto L29;
        return true;
    L29:
        return false;
    }

    public final int hashCode() {
        Iterator r02 = iterator();
        int r12 = 0;
    L3:
        C1562b r22 = (C1562b) r02;
        if (r22.hasNext() == false) goto L6;
        r12 = r12 + ((Map.Entry) r22.next()).hashCode();
        goto L3
    L6:
        return r12;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        C1562b r02 = new C1562b(this.f14934a, this.f14935b, 0);
        this.f14936c.put(r02, Boolean.FALSE);
        return r02;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("[");
        Iterator r12 = iterator();
    L3:
        C1562b r22 = (C1562b) r12;
        if (r22.hasNext() == false) goto L8;
        r02.append(((Map.Entry) r22.next()).toString());
        if (r22.hasNext() == false) goto L3;
        r02.append(", ");
        goto L3
    L8:
        r02.append("]");
        return r02.toString();
    }
}
