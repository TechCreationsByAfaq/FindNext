package W;

import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class g extends a {

    /* renamed from: c, reason: collision with root package name */
    public final Object[] f7157c;

    /* renamed from: d, reason: collision with root package name */
    public final j f7158d;

    public g(Object[] r12, int r22, Object[] r32, int r42, int r52) {
        super(r22, r42);
        this.f7157c = r32;
        int r33 = (r42 - 1) & (-32);
        if (r22 <= r33) goto L5;
        r22 = r33;
    L5:
        this.f7158d = new j(r12, r22, r33, r52);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (hasNext() == false) goto L11;
        j r02 = this.f7158d;
        if (r02.hasNext() == false) goto L8;
        this.f7139a++;
        return r02.next();
    L8:
        int r12 = this.f7139a;
        this.f7139a = r12 + 1;
        return this.f7157c[r12 - r02.f7140b];
    L11:
        throw new NoSuchElementException();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (hasPrevious() == false) goto L11;
        int r02 = this.f7139a;
        j r12 = this.f7158d;
        int r22 = r12.f7140b;
        if (r02 <= r22) goto L8;
        int r03 = r02 - 1;
        this.f7139a = r03;
        return this.f7157c[r03 - r22];
    L8:
        this.f7139a = r02 - 1;
        return r12.previous();
    L11:
        throw new NoSuchElementException();
    }
}
