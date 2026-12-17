package J5;

import java.util.Iterator;
import java.util.NoSuchElementException;
import o5.C1514n;
import s5.C1697k;
import s5.InterfaceC1690d;
import s5.InterfaceC1696j;
import t5.EnumC1740a;
import u5.AbstractC1788h;

/* loaded from: classes.dex */
public final class j implements Iterator, InterfaceC1690d, C5.a {

    /* renamed from: a, reason: collision with root package name */
    public int f3146a;

    /* renamed from: b, reason: collision with root package name */
    public Object f3147b;

    /* renamed from: c, reason: collision with root package name */
    public InterfaceC1690d f3148c;

    public final RuntimeException b() {
        int r02 = this.f3146a;
        if (r02 == 4) goto L9;
        if (r02 == 5) goto L11;
        return new IllegalStateException("Unexpected state of the iterator: " + this.f3146a);
    L11:
        return new IllegalStateException("Iterator has failed.");
    L9:
        return new NoSuchElementException();
    }

    public final void c(Object r12, AbstractC1788h r22) {
        this.f3147b = r12;
        this.f3146a = 3;
        this.f3148c = r22;
        EnumC1740a r13 = EnumC1740a.f15587a;
    }

    @Override // s5.InterfaceC1690d
    public final InterfaceC1696j getContext() {
        return C1697k.f15469a;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
    L2:
        int r02 = this.f3146a;
        if (r02 != 0) goto L5;
        this.f3146a = 5;
        InterfaceC1690d r03 = this.f3148c;
        kotlin.jvm.internal.l.d(r03);
        this.f3148c = null;
        r03.resumeWith(C1514n.f14137a);
        goto L2
    L5:
        if (r02 != 1) goto L7;
        kotlin.jvm.internal.l.d(null);
        throw null;
    L7:
        if (r02 != 2) goto L9;
    L16:
        return true;
    L9:
        if (r02 == 3) goto L16;
        if (r02 != 4) goto L15;
        return false;
    L15:
        throw b();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int r02 = this.f3146a;
        if (r02 == 0) goto L17;
        if (r02 == 1) goto L17;
        if (r02 != 2) goto L9;
        this.f3146a = 1;
        kotlin.jvm.internal.l.d(null);
        throw null;
    L9:
        if (r02 != 3) goto L13;
        this.f3146a = 0;
        Object r03 = this.f3147b;
        this.f3147b = null;
        return r03;
    L13:
        throw b();
    L17:
        if (hasNext() == false) goto L21;
        return next();
    L21:
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // s5.InterfaceC1690d
    public final void resumeWith(Object r12) {
        K2.h.R(r12);
        this.f3146a = 4;
    }
}
