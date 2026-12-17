package J5;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import r.C1583A;
import r.C1585C;

/* loaded from: classes.dex */
public final class h implements Iterator, C5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3142a;

    /* renamed from: b, reason: collision with root package name */
    public Object f3143b;

    /* renamed from: c, reason: collision with root package name */
    public int f3144c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f3145d;

    public h(Object r22, Map r32) {
        this.f3142a = 1;
        this.f3143b = r22;
        this.f3145d = r32;
    }

    public void b() {
        int r02 = this.f3144c;
        g r22 = (g) this.f3145d;
        if (r02 != (-2)) goto L5;
        Object r03 = ((B5.a) r22.f3140b).invoke();
    L6:
        this.f3143b = r03;
        if (r03 != null) goto L9;
        int r04 = 0;
    L10:
        this.f3144c = r04;
        return;
    L9:
        r04 = 1;
        goto L10
    L5:
        B5.c r05 = (B5.c) r22.f3141c;
        Object r12 = this.f3143b;
        kotlin.jvm.internal.l.d(r12);
        r03 = r05.invoke(r12);
        goto L6
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch(this.f3142a) {
            case 0: goto L12;
            case 1: goto L7;
            default: goto L5;
        };
    L5:
        return ((j) this.f3143b).hasNext();
    L7:
        if (this.f3144c >= ((Map) this.f3145d).size()) goto L9;
        return true;
    L9:
        return false;
    L12:
        if (this.f3144c >= 0) goto L15;
        b();
    L15:
        if (this.f3144c == 1) goto L20;
        return false;
    L20:
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch(this.f3142a) {
            case 0: goto L17;
            case 1: goto L7;
            default: goto L5;
        };
    L5:
        return ((j) this.f3143b).next();
    L7:
        if (hasNext() == false) goto L15;
        Object r02 = this.f3143b;
        this.f3144c++;
        Object r12 = ((Map) this.f3145d).get(r02);
        if (r12 == null) goto L13;
        this.f3143b = ((Y.a) r12).f7339b;
        return r02;
    L13:
        throw new ConcurrentModificationException("Hash code of an element (" + r02 + ") has changed after it was added to the persistent set.");
    L15:
        throw new NoSuchElementException();
    L17:
        if (this.f3144c >= 0) goto L20;
        b();
    L20:
        if (this.f3144c == 0) goto L24;
        Object r03 = this.f3143b;
        kotlin.jvm.internal.l.e(r03, "null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence");
        this.f3144c = -1;
        return r03;
    L24:
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch(this.f3142a) {
            case 0: goto L11;
            case 1: goto L9;
            default: goto L4;
        };
    L4:
        int r02 = this.f3144c;
        if (r02 == (-1)) goto L12;
        ((C1585C) this.f3145d).k(r02);
        this.f3144c = -1;
        return;
    L12:
        return;
    L9:
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    L11:
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public h(g r22) {
        this.f3142a = 0;
        this.f3145d = r22;
        this.f3144c = -2;
    }

    public h(C1585C r32) {
        this.f3142a = 2;
        this.f3145d = r32;
        this.f3144c = -1;
        this.f3143b = K2.h.H(new C1583A(r32, this, null));
    }
}
