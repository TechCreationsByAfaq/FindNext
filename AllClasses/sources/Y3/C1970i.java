package y3;

import java.util.Iterator;
import m3.AbstractC1368c;
import m3.C1369d;
import m3.C1370e;

/* renamed from: y3.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1970i implements Iterable {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC1368c f17073a;

    /* renamed from: b, reason: collision with root package name */
    public final C1370e f17074b;

    public C1970i(AbstractC1368c r12, C1370e r22) {
        this.f17073a = r12;
        this.f17074b = r22;
    }

    public final C1970i a(C1969h r32) {
        AbstractC1368c r02 = this.f17073a;
        C1972k r12 = (C1972k) r02.c(r32);
        if (r12 != null) goto L6;
        return this;
    L6:
        return new C1970i(r02.m(r32), this.f17074b.d(r12));
    }

    public final boolean equals(Object r6) {
        if (this != r6) goto L6;
        return true;
    L6:
        if (r6 != null) goto L8;
    L20:
        return false;
    L8:
        if (C1970i.class != r6.getClass()) goto L20;
        C1970i r62 = (C1970i) r6;
        if (this.f17073a.size() == r62.f17073a.size()) goto L13;
        return false;
    L13:
        Iterator r22 = this.f17074b.iterator();
        Iterator r63 = r62.f17074b.iterator();
    L14:
        C1369d r32 = (C1369d) r22;
        if (((Iterator) r32.f13415b).hasNext() == false) goto L19;
        if (((C1972k) r32.next()).equals((C1972k) ((C1369d) r63).next()) == true) goto L14;
        return false;
    L19:
        return true;
    }

    public final int hashCode() {
        Iterator r02 = this.f17074b.iterator();
        int r12 = 0;
    L3:
        C1369d r22 = (C1369d) r02;
        if (((Iterator) r22.f13415b).hasNext() == false) goto L6;
        C1972k r23 = (C1972k) r22.next();
        int r32 = r23.f17077a.f17072a.hashCode();
        int r33 = (r32 + (r12 * 31)) * 31;
        r12 = r23.f17081e.hashCode() + r33;
        goto L3
    L6:
        return r12;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.f17074b.iterator();
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("[");
        Iterator r12 = this.f17074b.iterator();
        boolean r22 = true;
    L3:
        C1369d r32 = (C1369d) r12;
        if (((Iterator) r32.f13415b).hasNext() == false) goto L10;
        C1972k r33 = (C1972k) r32.next();
        if (r22 == false) goto L8;
        r22 = false;
    L9:
        r02.append(r33);
        goto L3
    L8:
        r02.append(", ");
        goto L9
    L10:
        r02.append("]");
        return r02.toString();
    }
}
