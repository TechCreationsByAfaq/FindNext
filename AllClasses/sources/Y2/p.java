package Y2;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class p extends g {

    /* renamed from: d, reason: collision with root package name */
    public final transient Object f7491d;

    public p(Object r12) {
        this.f7491d = r12;
    }

    @Override // Y2.g, Y2.a
    public final e a() {
        int r02 = 0;
        Object[] r32 = {this.f7491d};
        c r22 = e.f7457b;
    L3:
        if (r02 >= 1) goto L10;
        if (r32[r02] == null) goto L8;
        r02 = r02 + 1;
        goto L3
    L8:
        throw new NullPointerException(f5.f.q(r02, "at index "));
    L10:
        return e.l(1, r32);
    }

    @Override // Y2.a
    public final int c(int r22, Object[] r32) {
        r32[r22] = this.f7491d;
        return r22 + 1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object r22) {
        return this.f7491d.equals(r22);
    }

    @Override // Y2.g, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f7491d.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new h(this.f7491d);
    }

    @Override // Y2.a
    public final boolean k() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return "[" + this.f7491d.toString() + ']';
    }
}
