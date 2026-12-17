package J5;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class f implements Iterator, C5.a {

    /* renamed from: a, reason: collision with root package name */
    public final Iterator f3135a;

    /* renamed from: b, reason: collision with root package name */
    public int f3136b;

    /* renamed from: c, reason: collision with root package name */
    public Object f3137c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f3138d;

    public f(g r22) {
        this.f3138d = r22;
        this.f3135a = new q((g) r22.f3140b);
        this.f3136b = -1;
    }

    public final void b() {
    L2:
        Iterator r02 = this.f3135a;
        if (r02.hasNext() == false) goto L8;
        Object r03 = r02.next();
        if (((Boolean) ((o) this.f3138d.f3141c).invoke(r03)).booleanValue() == true) goto L2;
        this.f3137c = r03;
        this.f3136b = 1;
        return;
    L8:
        this.f3136b = 0;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f3136b != (-1)) goto L6;
        b();
    L6:
        if (this.f3136b == 1) goto L10;
        return false;
    L10:
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f3136b != (-1)) goto L6;
        b();
    L6:
        if (this.f3136b == 0) goto L10;
        Object r02 = this.f3137c;
        this.f3137c = null;
        this.f3136b = -1;
        return r02;
    L10:
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
