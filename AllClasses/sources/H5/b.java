package H5;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class b implements Iterator, C5.a {

    /* renamed from: a, reason: collision with root package name */
    public final int f2825a;

    /* renamed from: b, reason: collision with root package name */
    public final int f2826b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f2827c;

    /* renamed from: d, reason: collision with root package name */
    public int f2828d;

    public b(char r32, char r42, int r52) {
        this.f2825a = r52;
        this.f2826b = r42;
        boolean r02 = false;
        if (r52 <= 0) goto L8;
        if (l.h(r32, r42) > 0) goto L10;
    L6:
        r02 = true;
    L10:
        this.f2827c = r02;
        if (r02 == true) goto L14;
        r32 = r42;
    L14:
        this.f2828d = r32;
        return;
    L8:
        if (l.h(r32, r42) < 0) goto L10;
        goto L10
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f2827c;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int r02 = this.f2828d;
        if (r02 == this.f2826b) goto L5;
        this.f2828d = this.f2825a + r02;
    L11:
        return Character.valueOf((char) r02);
    L5:
        if (this.f2827c == false) goto L8;
        this.f2827c = false;
        goto L11
    L8:
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
