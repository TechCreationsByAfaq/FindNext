package m3;

import java.util.Comparator;
import java.util.Iterator;
import y3.C1969h;

/* loaded from: classes.dex */
public final class l extends AbstractC1368c {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC1373h f13425a;

    /* renamed from: b, reason: collision with root package name */
    public final Comparator f13426b;

    public l(InterfaceC1373h r12, Comparator r22) {
        this.f13425a = r12;
        this.f13426b = r22;
    }

    @Override // m3.AbstractC1368c
    public final boolean a(Object r12) {
        if (n(r12) == null) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // m3.AbstractC1368c
    public final Object c(C1969h r12) {
        InterfaceC1373h r13 = n(r12);
        if (r13 != null) goto L7;
        return null;
    L7:
        return r13.getValue();
    }

    @Override // m3.AbstractC1368c
    public final Comparator d() {
        return this.f13426b;
    }

    @Override // m3.AbstractC1368c
    public final Object e() {
        return this.f13425a.g().getKey();
    }

    @Override // m3.AbstractC1368c
    public final Object i() {
        return this.f13425a.d().getKey();
    }

    @Override // m3.AbstractC1368c
    public final boolean isEmpty() {
        return this.f13425a.isEmpty();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        Comparator r12 = this.f13426b;
        return new C1369d(this.f13425a, null, r12);
    }

    @Override // m3.AbstractC1368c
    public final AbstractC1368c k(Object r32, Object r42) {
        InterfaceC1373h r02 = this.f13425a;
        Comparator r12 = this.f13426b;
        return new l(((AbstractC1375j) r02.a(r32, r42, r12)).i(2, null, null), r12);
    }

    @Override // m3.AbstractC1368c
    public final Iterator l(Object r42) {
        Comparator r12 = this.f13426b;
        return new C1369d(this.f13425a, r42, r12);
    }

    @Override // m3.AbstractC1368c
    public final AbstractC1368c m(Object r42) {
        if (a(r42) == true) goto L5;
        return this;
    L5:
        InterfaceC1373h r02 = this.f13425a;
        Comparator r12 = this.f13426b;
        return new l(r02.c(r42, r12).f(2, null, null), r12);
    }

    public final InterfaceC1373h n(Object r42) {
        InterfaceC1373h r02 = this.f13425a;
    L4:
        if (r02.isEmpty() == true) goto L11;
        int r12 = this.f13426b.compare(r42, r02.getKey());
        if (r12 < 0) goto L7;
        if (r12 == 0) goto L9;
        r02 = r02.n();
        goto L4
    L9:
        return r02;
    L7:
        r02 = r02.e();
        goto L4
    L11:
        return null;
    }

    @Override // m3.AbstractC1368c
    public final int size() {
        return this.f13425a.size();
    }
}
