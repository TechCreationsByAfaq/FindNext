package X;

import java.util.Iterator;
import java.util.Map;
import r0.AbstractC1620H;
import r0.C1618F;

/* loaded from: classes.dex */
public final class h implements Iterator, C5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7240a;

    /* renamed from: b, reason: collision with root package name */
    public final Iterator f7241b;

    public h(e r52) {
        this.f7240a = 0;
        o[] r12 = new o[8];
        int r22 = 0;
    L3:
        if (r22 >= 8) goto L5;
        r12[r22] = new q(this);
        r22 = r22 + 1;
        goto L3
    L5:
        this.f7241b = new f(r52, r12);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch(this.f7240a) {
            case 0: goto L7;
            default: goto L5;
        };
    L5:
        return this.f7241b.hasNext();
    L7:
        return ((f) this.f7241b).f7227c;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch(this.f7240a) {
            case 0: goto L7;
            default: goto L5;
        };
    L5:
        return (AbstractC1620H) this.f7241b.next();
    L7:
        return (Map.Entry) ((f) this.f7241b).next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch(this.f7240a) {
            case 0: goto L6;
            default: goto L5;
        };
    L6:
        ((f) this.f7241b).remove();
        return;
    L5:
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public h(C1618F r22) {
        this.f7240a = 1;
        this.f7241b = r22.f15120o.iterator();
    }
}
