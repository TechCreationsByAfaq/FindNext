package W;

import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class d extends a {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f7143c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f7144d;

    public d(Object[] r22, int r32, int r42) {
        this.f7143c = 0;
        super(r32, r42);
        this.f7144d = r22;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        switch(this.f7143c) {
            case 0: goto L11;
            default: goto L5;
        };
    L5:
        if (hasNext() == false) goto L9;
        this.f7139a++;
        return this.f7144d;
    L9:
        throw new NoSuchElementException();
    L11:
        if (hasNext() == false) goto L15;
        int r02 = this.f7139a;
        this.f7139a = r02 + 1;
        return ((Object[]) this.f7144d)[r02];
    L15:
        throw new NoSuchElementException();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        switch(this.f7143c) {
            case 0: goto L11;
            default: goto L5;
        };
    L5:
        if (hasPrevious() == false) goto L9;
        this.f7139a--;
        return this.f7144d;
    L9:
        throw new NoSuchElementException();
    L11:
        if (hasPrevious() == false) goto L15;
        int r02 = this.f7139a - 1;
        this.f7139a = r02;
        return ((Object[]) this.f7144d)[r02];
    L15:
        throw new NoSuchElementException();
    }

    public d(Object r22, int r32) {
        this.f7143c = 1;
        super(r32, 1);
        this.f7144d = r22;
    }
}
