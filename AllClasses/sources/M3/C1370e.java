package m3;

import B3.C0092q;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import x3.C1940a;

/* renamed from: m3.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1370e implements Iterable {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC1368c f13416a;

    public C1370e(List r6, Comparator r7) {
        Map r02 = Collections.emptyMap();
        if (r6.size() >= 25) goto L9;
        Collections.sort(r6, r7);
        int r12 = r6.size();
        Object[] r22 = new Object[r12];
        Object[] r13 = new Object[r12];
        Iterator r62 = r6.iterator();
        int r32 = 0;
    L6:
        if (r62.hasNext() == false) goto L8;
        Object r42 = r62.next();
        r22[r32] = r42;
        r13[r32] = r02.get(r42);
        r32 = r32 + 1;
        goto L6
    L8:
        AbstractC1368c r63 = new C1367b(r7, r22, r13);
    L10:
        this.f13416a = r63;
        return;
    L9:
        r63 = C0092q.w(r6, r02, r7);
        goto L10
    }

    public final C1370e a(Object r42) {
        return new C1370e(this.f13416a.k(r42, null));
    }

    public final C1369d c(C1940a r32) {
        return new C1369d(this.f13416a.l(r32));
    }

    public final C1370e d(Object r22) {
        AbstractC1368c r02 = this.f13416a;
        AbstractC1368c r23 = r02.m(r22);
        if (r23 != r02) goto L6;
        return this;
    L6:
        return new C1370e(r23);
    }

    public final boolean equals(Object r22) {
        if (this != r22) goto L6;
        return true;
    L6:
        if ((r22 instanceof C1370e) == true) goto L10;
        return false;
    L10:
        return this.f13416a.equals(((C1370e) r22).f13416a);
    }

    public final int hashCode() {
        return this.f13416a.hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C1369d(this.f13416a.iterator());
    }

    public C1370e(AbstractC1368c r12) {
        this.f13416a = r12;
    }
}
