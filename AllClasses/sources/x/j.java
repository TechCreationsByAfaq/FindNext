package X;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class j extends AbstractCollection implements Collection, C5.b {

    /* renamed from: a, reason: collision with root package name */
    public final e f7242a;

    public j(e r12) {
        this.f7242a = r12;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object r12) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.f7242a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object r22) {
        return this.f7242a.containsValue(r22);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        o[] r22 = new o[8];
        int r32 = 0;
    L3:
        if (r32 >= 8) goto L6;
        r22[r32] = new p(2);
        r32 = r32 + 1;
        goto L3
    L6:
        return new i(this.f7242a, r22);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        e r02 = this.f7242a;
        r02.getClass();
        return r02.f7233f;
    }
}
