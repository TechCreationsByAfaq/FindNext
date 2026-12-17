package p5;

import A.AbstractC0028w;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/* renamed from: p5.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1536b extends J5.b implements ListIterator {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AbstractC1538d f14903d;

    public C1536b(AbstractC1538d r42, int r52) {
        this.f14903d = r42;
        super(r42);
        int r43 = r42.c();
        if (r52 < 0) goto L8;
        if (r52 > r43) goto L8;
        this.f3130b = r52;
        return;
    L8:
        throw new IndexOutOfBoundsException(AbstractC0028w.n("index: ", r52, r43, ", size: "));
    }

    @Override // java.util.ListIterator
    public final void add(Object r22) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        if (this.f3130b <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f3130b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (hasPrevious() == false) goto L7;
        int r02 = this.f3130b - 1;
        this.f3130b = r02;
        return this.f14903d.get(r02);
    L7:
        throw new NoSuchElementException();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f3130b - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object r22) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
