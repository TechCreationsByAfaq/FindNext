package H5;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class f implements Iterator, C5.a {

    /* renamed from: a, reason: collision with root package name */
    public final int f2834a;

    /* renamed from: b, reason: collision with root package name */
    public final int f2835b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f2836c;

    /* renamed from: d, reason: collision with root package name */
    public int f2837d;

    public f(int r32, int r42, int r52) {
        this.f2834a = r52;
        this.f2835b = r42;
        boolean r02 = false;
        if (r52 <= 0) goto L6;
        if (r32 > r42) goto L8;
    L5:
        r02 = true;
    L8:
        this.f2836c = r02;
        if (r02 == true) goto L12;
        r32 = r42;
    L12:
        this.f2837d = r32;
        return;
    L6:
        if (r32 < r42) goto L8;
        goto L8
    }

    public final int b() {
        int r02 = this.f2837d;
        if (r02 == this.f2835b) goto L5;
        this.f2837d = this.f2834a + r02;
    L10:
        return r02;
    L5:
        if (this.f2836c == false) goto L8;
        this.f2836c = false;
        goto L10
    L8:
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f2836c;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return Integer.valueOf(b());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
