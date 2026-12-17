package W;

import java.util.ListIterator;

/* loaded from: classes.dex */
public abstract class a implements ListIterator, C5.a {

    /* renamed from: a, reason: collision with root package name */
    public int f7139a;

    /* renamed from: b, reason: collision with root package name */
    public int f7140b;

    public a(int r12, int r22) {
        this.f7139a = r12;
        this.f7140b = r22;
    }

    @Override // java.util.ListIterator
    public void add(Object r22) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        if (this.f7139a >= this.f7140b) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        if (this.f7139a <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f7139a;
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f7139a - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public void set(Object r22) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
