package c0;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public final class x implements Iterator, C5.a {

    /* renamed from: a, reason: collision with root package name */
    public final t f9732a;

    /* renamed from: b, reason: collision with root package name */
    public final Iterator f9733b;

    /* renamed from: c, reason: collision with root package name */
    public int f9734c;

    /* renamed from: d, reason: collision with root package name */
    public Map.Entry f9735d;

    /* renamed from: e, reason: collision with root package name */
    public Map.Entry f9736e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f9737f;

    public x(t r12, Iterator r22, int r32) {
        this.f9737f = r32;
        this.f9732a = r12;
        this.f9733b = r22;
        this.f9734c = r12.b().f9706d;
        b();
    }

    public final void b() {
        this.f9735d = this.f9736e;
        Iterator r02 = this.f9733b;
        if (r02.hasNext() == false) goto L5;
        Map.Entry r03 = (Map.Entry) r02.next();
    L6:
        this.f9736e = r03;
        return;
    L5:
        r03 = null;
        goto L6
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f9736e == null) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch(this.f9737f) {
            case 0: goto L16;
            case 1: goto L10;
            default: goto L4;
        };
    L4:
        Map.Entry r02 = this.f9736e;
        if (r02 == null) goto L9;
        b();
        return r02.getValue();
    L9:
        throw new IllegalStateException();
    L10:
        Map.Entry r03 = this.f9736e;
        if (r03 == null) goto L15;
        b();
        return r03.getKey();
    L15:
        throw new IllegalStateException();
    L16:
        b();
        if (this.f9735d == null) goto L21;
        return new w(this);
    L21:
        throw new IllegalStateException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        t r02 = this.f9732a;
        if (r02.b().f9706d != this.f9734c) goto L11;
        Map.Entry r12 = this.f9735d;
        if (r12 == null) goto L9;
        r02.remove(r12.getKey());
        this.f9735d = null;
        this.f9734c = r02.b().f9706d;
        return;
    L9:
        throw new IllegalStateException();
    L11:
        throw new ConcurrentModificationException();
    }
}
