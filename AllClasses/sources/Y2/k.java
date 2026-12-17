package Y2;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public final class k extends g {

    /* renamed from: d, reason: collision with root package name */
    public final transient n f7469d;

    /* renamed from: e, reason: collision with root package name */
    public final transient Object[] f7470e;

    /* renamed from: f, reason: collision with root package name */
    public final transient int f7471f;

    public k(n r12, Object[] r22, int r32) {
        this.f7469d = r12;
        this.f7470e = r22;
        this.f7471f = r32;
    }

    @Override // Y2.a
    public final int c(int r22, Object[] r32) {
        return a().c(r22, r32);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object r42) {
        if ((r42 instanceof Map.Entry) == false) goto L10;
        Map.Entry r43 = (Map.Entry) r42;
        Object r02 = r43.getKey();
        Object r44 = r43.getValue();
        if (r44 != null) goto L7;
        return false;
    L7:
        if (r44.equals(this.f7469d.get(r02)) == false) goto L12;
        return true;
    L12:
        return false;
    L10:
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return a().m(0);
    }

    @Override // Y2.a
    public final boolean k() {
        return true;
    }

    @Override // Y2.g
    public final e n() {
        return new j(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f7471f;
    }
}
