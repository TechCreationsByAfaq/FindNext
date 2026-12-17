package Y2;

import java.util.ListIterator;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class c extends q implements ListIterator {

    /* renamed from: a, reason: collision with root package name */
    public final int f7451a;

    /* renamed from: b, reason: collision with root package name */
    public int f7452b;

    /* renamed from: c, reason: collision with root package name */
    public final e f7453c;

    public c(e r22, int r32) {
        int r02 = r22.size();
        v0.c.v(r32, r02);
        this.f7451a = r02;
        this.f7452b = r32;
        this.f7453c = r22;
    }

    public final Object a(int r22) {
        return this.f7453c.get(r22);
    }

    @Override // java.util.ListIterator
    public final void add(Object r12) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        if (this.f7452b >= this.f7451a) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        if (this.f7452b <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (hasNext() == false) goto L7;
        int r02 = this.f7452b;
        this.f7452b = r02 + 1;
        return a(r02);
    L7:
        throw new NoSuchElementException();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f7452b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (hasPrevious() == false) goto L7;
        int r02 = this.f7452b - 1;
        this.f7452b = r02;
        return a(r02);
    L7:
        throw new NoSuchElementException();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f7452b - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object r12) {
        throw new UnsupportedOperationException();
    }
}
