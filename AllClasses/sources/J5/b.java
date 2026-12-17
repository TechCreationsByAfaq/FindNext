package J5;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p5.AbstractC1538d;

/* loaded from: classes.dex */
public class b implements Iterator, C5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3129a;

    /* renamed from: b, reason: collision with root package name */
    public int f3130b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f3131c;

    public b(Object[] r22) {
        this.f3129a = 1;
        kotlin.jvm.internal.l.g(r22, "array");
        this.f3131c = r22;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch(this.f3129a) {
            case 0: goto L14;
            case 1: goto L10;
            default: goto L5;
        };
    L14:
        int r02 = this.f3130b;
        Iterator r12 = (Iterator) this.f3131c;
        if (r02 <= 0) goto L20;
        if (r12.hasNext() == false) goto L20;
        r12.next();
        this.f3130b--;
    L20:
        return r12.hasNext();
    L5:
        if (this.f3130b >= ((AbstractC1538d) this.f3131c).c()) goto L7;
        return true;
    L7:
        return false;
    L10:
        if (this.f3130b >= ((Object[]) this.f3131c).length) goto L12;
        return true;
    L12:
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch(this.f3129a) {
            case 0: goto L15;
            case 1: goto L22;
            default: goto L5;
        };
    L15:
        int r02 = this.f3130b;
        Iterator r12 = (Iterator) this.f3131c;
        if (r02 <= 0) goto L21;
        if (r12.hasNext() == false) goto L21;
        r12.next();
        this.f3130b--;
    L21:
        return r12.next();
    L22:
        Object[] r03 = (Object[]) this.f3131c;     // Catch: ArrayIndexOutOfBoundsException -> L12
        int r13 = this.f3130b;     // Catch: ArrayIndexOutOfBoundsException -> L12
        this.f3130b = r13 + 1;     // Catch: ArrayIndexOutOfBoundsException -> L12
        return r03[r13];
    L12:
        e = move-exception;
        this.f3130b--;
        throw new NoSuchElementException(e.getMessage());
    L5:
        if (hasNext() == false) goto L9;
        int r04 = this.f3130b;
        this.f3130b = r04 + 1;
        return ((AbstractC1538d) this.f3131c).get(r04);
    L9:
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch(this.f3129a) {
            case 0: goto L9;
            case 1: goto L7;
            default: goto L5;
        };
    L5:
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    L7:
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    L9:
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public b(AbstractC1538d r22) {
        this.f3129a = 2;
        this.f3131c = r22;
    }

    public b(c r22) {
        this.f3129a = 0;
        this.f3131c = r22.f3132a.iterator();
        this.f3130b = r22.f3133b;
    }
}
