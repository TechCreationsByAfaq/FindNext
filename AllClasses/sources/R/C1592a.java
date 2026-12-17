package r;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: r.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1592a implements Iterator, C5.a {

    /* renamed from: a, reason: collision with root package name */
    public int f15011a;

    /* renamed from: b, reason: collision with root package name */
    public int f15012b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f15013c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f15014d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f15015e;

    public C1592a(int r12) {
        this.f15011a = r12;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f15012b >= this.f15011a) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (hasNext() == false) goto L12;
        int r02 = this.f15012b;
        switch(this.f15014d) {
            case 0: goto L8;
            case 1: goto L7;
            default: goto L6;
        };
    L6:
        Object r03 = ((C1597f) this.f15015e).f15026b[r02];
    L9:
        this.f15012b++;
        this.f15013c = true;
        return r03;
    L7:
        r03 = ((C1596e) this.f15015e).k(r02);
        goto L9
    L8:
        r03 = ((C1596e) this.f15015e).g(r02);
        goto L9
    L12:
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (this.f15013c == false) goto L12;
        int r02 = this.f15012b - 1;
        this.f15012b = r02;
        switch(this.f15014d) {
            case 0: goto L8;
            case 1: goto L7;
            default: goto L6;
        };
    L6:
        ((C1597f) this.f15015e).c(r02);
    L9:
        this.f15011a--;
        this.f15013c = false;
        return;
    L7:
        ((C1596e) this.f15015e).h(r02);
        goto L9
    L8:
        ((C1596e) this.f15015e).h(r02);
        goto L9
    L12:
        throw new IllegalStateException("Call next() before removing an element.");
    }

    public C1592a(C1597f r22) {
        this.f15014d = 2;
        this.f15015e = r22;
        this(r22.f15027c);
    }

    public C1592a(C1596e r12, int r22) {
        this.f15014d = r22;
        switch(r22) {
            case 1: goto L6;
            default: goto L4;
        };
    L4:
        this.f15015e = r12;
        this(r12.f15007c);
        return;
    L6:
        this.f15015e = r12;
        this(r12.f15007c);
    }
}
