package X;

import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class o implements Iterator, C5.a {

    /* renamed from: a, reason: collision with root package name */
    public Object[] f7251a;

    /* renamed from: b, reason: collision with root package name */
    public int f7252b;

    /* renamed from: c, reason: collision with root package name */
    public int f7253c;

    public o() {
        this.f7251a = n.f7246e.f7250d;
    }

    public final void b(Object[] r12, int r22, int r32) {
        this.f7251a = r12;
        this.f7252b = r22;
        this.f7253c = r32;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f7253c >= this.f7252b) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
