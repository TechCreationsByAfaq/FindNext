package X;

import java.util.Iterator;
import p5.AbstractC1535a;

/* loaded from: classes.dex */
public final class m extends AbstractC1535a {

    /* renamed from: a, reason: collision with root package name */
    public final c f7245a;

    public m(c r12) {
        this.f7245a = r12;
    }

    @Override // p5.AbstractC1535a
    public final int c() {
        c r02 = this.f7245a;
        r02.getClass();
        return r02.f7224b;
    }

    @Override // p5.AbstractC1535a, java.util.Collection, java.util.List
    public final boolean contains(Object r22) {
        return this.f7245a.containsValue(r22);
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        c r12 = this.f7245a;
        o[] r32 = new o[8];
        int r42 = 0;
    L3:
        if (r42 >= 8) goto L6;
        r32[r42] = new p(2);
        r42 = r42 + 1;
        goto L3
    L6:
        return new l(r12.f7223a, r32);
    }
}
