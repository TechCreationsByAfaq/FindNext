package S;

import java.util.ConcurrentModificationException;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class I implements Iterator, C5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6340a;

    /* renamed from: b, reason: collision with root package name */
    public final y0 f6341b;

    /* renamed from: c, reason: collision with root package name */
    public final int f6342c;

    /* renamed from: d, reason: collision with root package name */
    public int f6343d;

    /* renamed from: e, reason: collision with root package name */
    public int f6344e;

    public I(y0 r22, int r32, int r42) {
        this.f6340a = 0;
        this.f6341b = r22;
        this.f6342c = r42;
        this.f6343d = r32;
        this.f6344e = r22.f6616l;
        if (r22.f6615f == true) goto L6;
        return;
    L6:
        throw new ConcurrentModificationException();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch(this.f6340a) {
            case 0: goto L7;
            default: goto L5;
        };
    L5:
        throw null;
    L7:
        if (this.f6343d >= this.f6342c) goto L9;
        return true;
    L9:
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch(this.f6340a) {
            case 0: goto L6;
            default: goto L5;
        };
    L6:
        y0 r02 = this.f6341b;
        int r12 = r02.f6616l;
        int r22 = this.f6344e;
        if (r12 != r22) goto L11;
        int r13 = this.f6343d;
        this.f6343d = C0464d.l(r02.f6610a, r13) + r13;
        return new z0(r02, r13, r22);
    L11:
        throw new ConcurrentModificationException();
    L5:
        throw null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch(this.f6340a) {
            case 0: goto L7;
            default: goto L5;
        };
    L5:
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    L7:
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public I(y0 r12, int r22, J r32, C0464d r42) {
        this.f6340a = 1;
        this.f6341b = r12;
        this.f6342c = r22;
        this.f6343d = r12.f6616l;
    }
}
