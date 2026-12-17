package Y2;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class l extends g {

    /* renamed from: d, reason: collision with root package name */
    public final transient n f7472d;

    /* renamed from: e, reason: collision with root package name */
    public final transient m f7473e;

    public l(n r12, m r22) {
        this.f7472d = r12;
        this.f7473e = r22;
    }

    @Override // Y2.g, Y2.a
    public final e a() {
        return this.f7473e;
    }

    @Override // Y2.a
    public final int c(int r22, Object[] r32) {
        return this.f7473e.c(r22, r32);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object r22) {
        if (this.f7472d.get(r22) == null) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return this.f7473e.m(0);
    }

    @Override // Y2.a
    public final boolean k() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f7472d.f7483f;
    }
}
